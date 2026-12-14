package com.uju.kebutuhaniman

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.os.Build
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import java.util.Locale
import kotlin.math.abs

@Composable
fun GpsStatusHeader(
    schedule: DailySchedule,
    isGpsActive: Boolean,
    isLoading: Boolean,
    onRefreshGps: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)
    ) {
        Row(
            modifier = Modifier.padding(14.dp).fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = if (isGpsActive) "Lokasi GPS Terkunci" else "Koordinat Default (Jakarta)",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = String.format(Locale.US, "Lat: %.4f, Lon: %.4f", schedule.latitude, schedule.longitude),
                    style = MaterialTheme.typography.bodySmall
                )
            }
            FilledTonalButton(onClick = onRefreshGps, enabled = !isLoading) {
                Icon(Icons.Default.MyLocation, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(6.dp))
                Text(if (isLoading) "Mencari..." else "Perbarui GPS")
            }
        }
    }
}

@Composable
fun rememberScheduleState(): Triple<DailySchedule, Boolean, () -> Unit> {
    val context = LocalContext.current
    var coords by remember { mutableStateOf(PrayerTimeHelper.getSavedCoordinates(context)) }
    var hasGps by remember { mutableStateOf(PrayerTimeHelper.hasSavedGps(context)) }
    var isLoading by remember { mutableStateOf(false) }

    val refreshAction: () -> Unit = {
        isLoading = true
        PrayerTimeHelper.fetchCurrentLocation(context) { lat, lon, success ->
            coords = Pair(lat, lon)
            hasGps = success || PrayerTimeHelper.hasSavedGps(context)
            isLoading = false
            AlarmScheduler.rescheduleAll(context)
            if (!success) {
                Toast.makeText(context, "Pastikan GPS HP aktif", Toast.LENGTH_SHORT).show()
            }
        }
    }

    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { perms ->
        val granted = perms[Manifest.permission.ACCESS_FINE_LOCATION] == true ||
                perms[Manifest.permission.ACCESS_COARSE_LOCATION] == true
        if (granted) {
            refreshAction()
        }
    }

    LaunchedEffect(Unit) {
        val needed = mutableListOf(
            Manifest.permission.ACCESS_FINE_LOCATION,
            Manifest.permission.ACCESS_COARSE_LOCATION
        )
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            needed.add(Manifest.permission.POST_NOTIFICATIONS)
        }
        val missing = needed.filter {
            ContextCompat.checkSelfPermission(context, it) != PackageManager.PERMISSION_GRANTED
        }
        if (missing.isNotEmpty()) {
            permissionLauncher.launch(missing.toTypedArray())
        } else {
            refreshAction()
        }
    }

    val schedule = remember(coords) {
        PrayerTimeHelper.calculateSchedule(coords.first, coords.second)
    }

    return Triple(schedule, isLoading, refreshAction)
}

@Composable
fun QiblaScreen() {
    val context = LocalContext.current
    val (schedule, isLoading, refreshGps) = rememberScheduleState()
    var azimuth by remember { mutableFloatStateOf(0f) }
    var hasSensor by remember { mutableStateOf(true) }

    DisposableEffect(Unit) {
        val sensorManager = context.getSystemService(Context.SENSOR_SERVICE) as SensorManager
        val accel = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER)
        val magnet = sensorManager.getDefaultSensor(Sensor.TYPE_MAGNETIC_FIELD)

        if (accel == null || magnet == null) {
            hasSensor = false
            onDispose {}
        } else {
            val gravity = FloatArray(3)
            val geomagnetic = FloatArray(3)
            val listener = object : SensorEventListener {
                override fun onSensorChanged(event: SensorEvent) {
                    val alpha = 0.85f
                    if (event.sensor.type == Sensor.TYPE_ACCELEROMETER) {
                        for (i in 0..2) gravity[i] = alpha * gravity[i] + (1 - alpha) * event.values[i]
                    } else if (event.sensor.type == Sensor.TYPE_MAGNETIC_FIELD) {
                        for (i in 0..2) geomagnetic[i] = alpha * geomagnetic[i] + (1 - alpha) * event.values[i]
                    }
                    val r = FloatArray(9)
                    val iMat = FloatArray(9)
                    if (SensorManager.getRotationMatrix(r, iMat, gravity, geomagnetic)) {
                        val orientation = FloatArray(3)
                        SensorManager.getOrientation(r, orientation)
                        val deg = Math.toDegrees(orientation[0].toDouble()).toFloat()
                        azimuth = (deg + 360f) % 360f
                    }
                }
                override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {}
            }
            sensorManager.registerListener(listener, accel, SensorManager.SENSOR_DELAY_UI)
            sensorManager.registerListener(listener, magnet, SensorManager.SENSOR_DELAY_UI)
            onDispose { sensorManager.unregisterListener(listener) }
        }
    }

    val qiblaDeg = schedule.qiblaDirection.toFloat()
    val relativeAngle = (qiblaDeg - azimuth + 360f) % 360f
    val diffFromCenter = if (relativeAngle > 180f) 360f - relativeAngle else relativeAngle
    val isAligned = diffFromCenter <= 5f

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        GpsStatusHeader(schedule, PrayerTimeHelper.hasSavedGps(context), isLoading, refreshGps)

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = if (isAligned) Color(0xFF1B4332) else MaterialTheme.colorScheme.surfaceVariant
            )
        ) {
            Column(
                modifier = Modifier.padding(16.dp).fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = String.format(Locale.US, "Sudut Kiblat: %.1f° dari Utara", qiblaDeg),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = if (isAligned) "Posisi HP Sudah Menghadap Kiblat!" else "Putar HP hingga jarum hijau mengarah lurus ke atas",
                    style = MaterialTheme.typography.bodySmall,
                    color = if (isAligned) Color(0xFF95D5B2) else MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        if (!hasSensor) {
            Text("Sensor kompas magnetik tidak tersedia di perangkat ini.")
        } else {
            Box(modifier = Modifier.size(280.dp), contentAlignment = Alignment.Center) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val center = Offset(size.width / 2f, size.height / 2f)
                    val radius = size.minDimension / 2.2f

                    drawCircle(color = Color.Gray.copy(alpha = 0.25f), radius = radius, center = center)

                    // Huruf arah mata angin (U, T, S, B) berputar sesuai orientasi kompas
                    val directions = listOf(
                        Triple("U", 0f, android.graphics.Color.parseColor("#FF6B6B")),
                        Triple("T", 90f, android.graphics.Color.WHITE),
                        Triple("S", 180f, android.graphics.Color.WHITE),
                        Triple("B", 270f, android.graphics.Color.WHITE)
                    )
                    val labelRadius = radius - 34f
                    val textPaint = android.graphics.Paint().apply {
                        textSize = 38f
                        textAlign = android.graphics.Paint.Align.CENTER
                        isFakeBoldText = true
                        isAntiAlias = true
                    }
                    directions.forEach { (label, deg, textColor) ->
                        val angleRad = Math.toRadians((deg - azimuth - 90f).toDouble())
                        val tx = center.x + (labelRadius * kotlin.math.cos(angleRad)).toFloat()
                        val ty = center.y + (labelRadius * kotlin.math.sin(angleRad)).toFloat() + 13f
                        textPaint.color = textColor
                        drawContext.canvas.nativeCanvas.drawText(label, tx, ty, textPaint)
                    }

                    // Garis patokan atas HP
                    drawLine(
                        color = Color.White,
                        start = Offset(center.x, center.y - radius - 14f),
                        end = Offset(center.x, center.y - radius + 14f),
                        strokeWidth = 6f,
                        cap = StrokeCap.Round
                    )

                    // Jarum penunjuk Ka'bah
                    rotate(degrees = relativeAngle, pivot = center) {
                        drawLine(
                            color = if (isAligned) Color(0xFF52B788) else Color(0xFFFFB703),
                            start = center,
                            end = Offset(center.x, center.y - radius + 20f),
                            strokeWidth = 14f,
                            cap = StrokeCap.Round
                        )
                        drawCircle(
                            color = Color(0xFF2D6A4F),
                            radius = 18f,
                            center = Offset(center.x, center.y - radius + 20f)
                        )
                    }
                    drawCircle(color = Color.White, radius = 12f, center = center)
                }
            }
        }
    }
}

@Composable
fun AdzanScheduleScreen() {
    val context = LocalContext.current
    val (schedule, isLoading, refreshGps) = rememberScheduleState()
    var refreshTick by remember { mutableIntStateOf(0) }

    data class PrayerRow(val key: String, val name: String, val time: String, val soundType: String, val hasAlarm: Boolean)

    val rows = remember(schedule, refreshTick) {
        listOf(
            PrayerRow("subuh", "Subuh", PrayerTimeHelper.formatTime(schedule.subuh), "Audio Adzan Subuh", true),
            PrayerRow("terbit", "Terbit (Syuruq)", PrayerTimeHelper.formatTime(schedule.terbit), "Info Waktu", false),
            PrayerRow("dzuhur", "Dzuhur", PrayerTimeHelper.formatTime(schedule.dzuhur), "Audio Adzan", true),
            PrayerRow("ashar", "Ashar", PrayerTimeHelper.formatTime(schedule.ashar), "Audio Adzan", true),
            PrayerRow("maghrib", "Maghrib", PrayerTimeHelper.formatTime(schedule.maghrib), "Audio Adzan", true),
            PrayerRow("isya", "Isya", PrayerTimeHelper.formatTime(schedule.isya), "Audio Adzan", true)
        )
    }

    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        item {
            GpsStatusHeader(schedule, PrayerTimeHelper.hasSavedGps(context), isLoading, refreshGps)
        }
        items(rows.size) { idx ->
            val row = rows[idx]
            val enabled = remember(refreshTick) { AlarmScheduler.isToggleEnabled(context, row.key, true) }

            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
            ) {
                Row(
                    modifier = Modifier.padding(16.dp).fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(row.name, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Text(row.soundType, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        Text(row.time, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                        if (row.hasAlarm) {
                            Switch(
                                checked = enabled,
                                onCheckedChange = {
                                    AlarmScheduler.setToggleEnabled(context, row.key, it)
                                    refreshTick++
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ImsakScreen() {
    val context = LocalContext.current
    val (schedule, isLoading, refreshGps) = rememberScheduleState()
    var enabled by remember { mutableStateOf(AlarmScheduler.isToggleEnabled(context, "imsak", true)) }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        GpsStatusHeader(schedule, PrayerTimeHelper.hasSavedGps(context), isLoading, refreshGps)

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
        ) {
            Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text("Waktu Imsak Hari Ini", style = MaterialTheme.typography.titleMedium)
                Text(
                    text = PrayerTimeHelper.formatTime(schedule.imsak),
                    style = MaterialTheme.typography.displayMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = "Otomatis dihitung 10 menit sebelum Subuh (${PrayerTimeHelper.formatTime(schedule.subuh)}).",
                    style = MaterialTheme.typography.bodyMedium
                )
                HorizontalDivider()
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Notifikasi Suara Imsak", fontWeight = FontWeight.SemiBold)
                        Text("Menggunakan audio slot Notifikasi Imsak", style = MaterialTheme.typography.bodySmall)
                    }
                    Switch(
                        checked = enabled,
                        onCheckedChange = {
                            enabled = it
                            AlarmScheduler.setToggleEnabled(context, "imsak", it)
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun TahajudScreen() {
    val context = LocalContext.current
    val (schedule, isLoading, refreshGps) = rememberScheduleState()
    var enabled by remember { mutableStateOf(AlarmScheduler.isToggleEnabled(context, "tahajud", false)) }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        GpsStatusHeader(schedule, PrayerTimeHelper.hasSavedGps(context), isLoading, refreshGps)

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
        ) {
            Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text("Awal Sepertiga Malam Terakhir", style = MaterialTheme.typography.titleMedium)
                Text(
                    text = PrayerTimeHelper.formatTime(schedule.sepertigaMalam),
                    style = MaterialTheme.typography.displayMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = "Dihitung otomatis dari durasi malam antara Maghrib (${PrayerTimeHelper.formatTime(schedule.maghrib)}) hingga Subuh.",
                    style = MaterialTheme.typography.bodyMedium
                )
                HorizontalDivider()
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Alarm Tahajud Otomatis", fontWeight = FontWeight.SemiBold)
                        Text(if (enabled) "Aktif — Berbunyi saat sepertiga malam" else "Nonaktif", style = MaterialTheme.typography.bodySmall)
                    }
                    Switch(
                        checked = enabled,
                        onCheckedChange = {
                            enabled = it
                            AlarmScheduler.setToggleEnabled(context, "tahajud", it)
                            Toast.makeText(
                                context,
                                if (it) "Alarm Tahajud diaktifkan (${PrayerTimeHelper.formatTime(schedule.sepertigaMalam)})" else "Alarm Tahajud dimatikan",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    )
                }
            }
        }
    }
}
