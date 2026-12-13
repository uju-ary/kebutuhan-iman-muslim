package com.uju.kebutuhaniman

import android.icu.util.IslamicCalendar
import android.icu.util.ULocale
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import java.text.SimpleDateFormat
import java.util.*

data class SunnahFastingDay(
    val dateLabel: String,
    val hijriLabel: String,
    val fastingTypes: List<String>
)

@Composable
fun HijriCalendarScreen() {
    var dayOffset by remember { mutableIntStateOf(0) }

    val hijriMonths = listOf(
        "Muharram", "Safar", "Rabiul Awal", "Rabiul Akhir",
        "Jumadil Awal", "Jumadil Akhir", "Rajab", "Sya'ban",
        "Ramadhan", "Syawal", "Dzulqa'dah", "Dzulhijjah"
    )

    val selectedCal = remember(dayOffset) {
        Calendar.getInstance().apply { add(Calendar.DAY_OF_YEAR, dayOffset) }
    }

    val hijriInfo = remember(dayOffset) {
        val islamic = IslamicCalendar(ULocale("@calendar=islamic-umalqura"))
        islamic.time = selectedCal.time
        val hDay = islamic.get(IslamicCalendar.DATE)
        val hMonthIdx = islamic.get(IslamicCalendar.MONTH)
        val hYear = islamic.get(IslamicCalendar.YEAR)
        val hMonthName = hijriMonths.getOrElse(hMonthIdx) { "Hijriyah" }
        Triple(hDay, hMonthIdx to hMonthName, hYear)
    }

    val gregorianStr = remember(dayOffset) {
        SimpleDateFormat("EEEE, dd MMMM yyyy", Locale("id", "ID")).format(selectedCal.time)
    }

    val todayFasting = remember(dayOffset) {
        detectSunnahFasting(selectedCal, hijriInfo.first, hijriInfo.second.first)
    }

    val upcomingFasting = remember {
        val list = mutableListOf<SunnahFastingDay>()
        val probe = Calendar.getInstance()
        val islamic = IslamicCalendar(ULocale("@calendar=islamic-umalqura"))
        val fmt = SimpleDateFormat("EEE, dd MMM yyyy", Locale("id", "ID"))

        for (i in 0 until 30) {
            islamic.time = probe.time
            val hD = islamic.get(IslamicCalendar.DATE)
            val hM = islamic.get(IslamicCalendar.MONTH)
            val hY = islamic.get(IslamicCalendar.YEAR)
            val types = detectSunnahFasting(probe, hD, hM)
            if (types.isNotEmpty()) {
                val mName = hijriMonths.getOrElse(hM) { "" }
                list.add(
                    SunnahFastingDay(
                        dateLabel = fmt.format(probe.time),
                        hijriLabel = "$hD $mName $hY H",
                        fastingTypes = types
                    )
                )
            }
            probe.add(Calendar.DAY_OF_YEAR, 1)
        }
        list
    }

    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
            ) {
                Column(
                    modifier = Modifier.padding(20.dp).fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "${hijriInfo.first} ${hijriInfo.second.second} ${hijriInfo.third} H",
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Text(text = gregorianStr, style = MaterialTheme.typography.bodyMedium)

                    if (todayFasting.isNotEmpty()) {
                        AssistChip(
                            onClick = {},
                            label = { Text("Jadwal: ${todayFasting.joinToString(" & ")}") },
                            leadingIcon = { Icon(Icons.Default.Star, contentDescription = null) }
                        )
                    } else {
                        Text(
                            text = "Tidak ada jadwal puasa sunnah khusus pada tanggal ini",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.8f)
                        )
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        OutlinedButton(onClick = { dayOffset-- }) {
                            Icon(Icons.Default.ChevronLeft, contentDescription = null)
                            Text("Kemarin")
                        }
                        FilledTonalButton(onClick = { dayOffset = 0 }, enabled = dayOffset != 0) {
                            Text("Hari Ini")
                        }
                        OutlinedButton(onClick = { dayOffset++ }) {
                            Text("Besok")
                            Icon(Icons.Default.ChevronRight, contentDescription = null)
                        }
                    }
                }
            }
        }

        item {
            Text(
                text = "Jadwal Puasa Sunnah & Wajib (30 Hari Ke Depan)",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
        }

        items(upcomingFasting) { item ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
            ) {
                Row(
                    modifier = Modifier.padding(14.dp).fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(item.fastingTypes.joinToString(" + "), fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                        Text(item.hijriLabel, style = MaterialTheme.typography.bodySmall)
                    }
                    Text(item.dateLabel, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold)
                }
            }
        }
    }
}

private fun detectSunnahFasting(cal: Calendar, hijriDay: Int, hijriMonthIdx: Int): List<String> {
    val result = mutableListOf<String>()
    val dow = cal.get(Calendar.DAY_OF_WEEK)

    if (hijriMonthIdx == 8) {
        result.add("Puasa Wajib Ramadhan")
        return result
    }

    if ((hijriMonthIdx == 9 && hijriDay == 1) ||
        (hijriMonthIdx == 11 && hijriDay in listOf(10, 11, 12, 13))
    ) {
        return emptyList()
    }

    if (dow == Calendar.MONDAY) result.add("Puasa Senin")
    if (dow == Calendar.THURSDAY) result.add("Puasa Kamis")
    if (hijriDay in listOf(13, 14, 15)) result.add("Ayyamul Bidh")
    if (hijriMonthIdx == 0 && hijriDay == 9) result.add("Puasa Tasu'a")
    if (hijriMonthIdx == 0 && hijriDay == 10) result.add("Puasa Asyura")
    if (hijriMonthIdx == 11 && hijriDay == 9) result.add("Puasa Arafah")
    if (hijriMonthIdx == 9 && hijriDay in 2..7) result.add("Puasa Syawal")

    return result
}
