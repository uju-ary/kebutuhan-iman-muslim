package com.uju.kebutuhaniman

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

data class MenuItem(
    val title: String,
    val subtitle: String,
    val icon: ImageVector,
    val isDonation: Boolean = false
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        AlarmScheduler.rescheduleAll(this)
        setContent {
            MaterialTheme(colorScheme = darkColorScheme()) {
                Surface(modifier = Modifier.fillMaxSize()) {
                    HomeScreen()
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen() {
    val context = LocalContext.current
    var activeMenu by remember { mutableStateOf<String?>(null) }
    val saweriaUrl = "https://saweria.co/ujuary"

    var showDonationDialog by remember { mutableStateOf(false) }

    BackHandler(enabled = activeMenu != null) {
        activeMenu = null
    }

    val menus = listOf(
        MenuItem("Arah Kiblat", "Kompas GPS Akurat", Icons.Default.Explore),
        MenuItem("Jadwal Adzan", "Suara Adzan & Subuh", Icons.Default.NotificationsActive),
        MenuItem("Waktu Imsak", "Notifikasi Otomatis", Icons.Default.Bedtime),
        MenuItem("Sepertiga Malam", "Alarm Tahajud On/Off", Icons.Default.Alarm),
        MenuItem("83 Doa Harian", "Doa & Pilihan Al-Qur'an", Icons.Default.MenuBook),
        MenuItem("Kalender Hijriyah", "Tanggal & Puasa Sunnah", Icons.Default.CalendarMonth),
        MenuItem("Kalkulator Zakat", "Cek Nisab & Maal", Icons.Default.Calculate),
        MenuItem("Kalkulator Warisan", "Faraid Lengkap", Icons.Default.AccountBalance),
        MenuItem("Pengaturan Suara", "Custom & Default Audio", Icons.Default.AudioFile),
        MenuItem("Donasi Saweria", "Dukung Pengembangan App", Icons.Default.Favorite, isDonation = true)
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(activeMenu ?: "Kebutuhan Iman Muslim", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    if (activeMenu != null) {
                        IconButton(onClick = { activeMenu = null }) {
                            Icon(Icons.Default.ArrowBack, contentDescription = "Kembali")
                        }
                    }
                }
            )
        }
    ) { padding ->
        Box(modifier = Modifier.fillMaxSize().padding(padding)) {
            when (activeMenu) {
                null -> {
                    LazyVerticalGrid(
                        columns = GridCells.Fixed(2),
                        contentPadding = PaddingValues(16.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(menus) { item ->
                            val cardColor = if (item.isDonation) {
                                MaterialTheme.colorScheme.tertiaryContainer
                            } else {
                                MaterialTheme.colorScheme.surfaceVariant
                            }
                            val iconTint = if (item.isDonation) Color(0xFFFF6B6B) else MaterialTheme.colorScheme.primary

                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(125.dp)
                                    .clickable {
                                        if (item.isDonation) {
                                            showDonationDialog = true
                                        } else {
                                            activeMenu = item.title
                                        }
                                    },
                                colors = CardDefaults.cardColors(containerColor = cardColor)
                            ) {
                                Column(
                                    modifier = Modifier.fillMaxSize().padding(14.dp),
                                    verticalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Icon(item.icon, contentDescription = null, tint = iconTint, modifier = Modifier.size(30.dp))
                                    Column {
                                        Text(item.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                                        Text(item.subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    }
                                }
                            }
                        }
                    }
                }
                "Arah Kiblat" -> QiblaScreen()
                "Jadwal Adzan" -> AdzanScheduleScreen()
                "Waktu Imsak" -> ImsakScreen()
                "Sepertiga Malam" -> TahajudScreen()
                "83 Doa Harian" -> DailyPrayersScreen()
                "Kalender Hijriyah" -> HijriCalendarScreen()
                "Kalkulator Zakat" -> ZakatCalculatorScreen()
                "Kalkulator Warisan" -> FaraidCalculatorScreen()
                "Pengaturan Suara" -> AudioSettingsScreen()
            }
        }
    }

    if (showDonationDialog) {
        AlertDialog(
            onDismissRequest = { showDonationDialog = false },
            icon = {
                Icon(
                    imageVector = Icons.Default.Favorite,
                    contentDescription = null,
                    tint = Color(0xFFFF6B6B)
                )
            },
            title = {
                Text(
                    text = "Dukung Pengembangan & Rilis Resmi",
                    fontWeight = FontWeight.Bold
                )
            },
            text = {
                Text(
                    text = "Donasi Anda sangat membantu biaya pengembangan aplikasi Kebutuhan Iman Muslim serta pendaftaran akun pengembang resmi agar aplikasi ini dapat hadir di toko aplikasi:\n\n" +
                        "• Google Play Store: US$25 sekali bayar (± Rp460.500)\n" +
                        "• Apple App Store: US$99 per tahun (± Rp1.823.580/tahun)\n" +
                        "• Total kebutuhan kedua toko: ± Rp2.284.080 (estimasi kurs Rp18.420/USD, belum termasuk pajak PPN digital).\n\n" +
                        "Jazakumullahu khairan katsiran atas setiap dukungan dan doa Anda."
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        showDonationDialog = false
                        try {
                            context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(saweriaUrl)))
                        } catch (e: Exception) {
                            Toast.makeText(context, "Tidak dapat membuka browser", Toast.LENGTH_SHORT).show()
                        }
                    }
                ) {
                    Text("Lanjut ke Saweria")
                }
            },
            dismissButton = {
                TextButton(onClick = { showDonationDialog = false }) {
                    Text("Tutup")
                }
            }
        )
    }
}
