package com.uju.kebutuhaniman

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import java.text.NumberFormat
import java.util.Locale

data class FaraidShareResult(
    val heirName: String,
    val portionLabel: String,
    val amount: Double,
    val note: String
)

@Composable
fun FaraidCalculatorScreen() {
    var totalEstateStr by remember { mutableStateOf("120000000") }
    var funeralDebtStr by remember { mutableStateOf("0") }
    var wasiatStr by remember { mutableStateOf("0") }

    var isDeceasedMale by remember { mutableStateOf(true) }
    var hasSpouse by remember { mutableStateOf(true) }
    var wifeCount by remember { mutableIntStateOf(1) }
    var hasFather by remember { mutableStateOf(true) }
    var hasMother by remember { mutableStateOf(true) }
    var sonCount by remember { mutableIntStateOf(1) }
    var daughterCount by remember { mutableIntStateOf(1) }

    val rupiah = remember { NumberFormat.getCurrencyInstance(Locale("id", "ID")).apply { maximumFractionDigits = 0 } }

    val totalEstate = totalEstateStr.toDoubleOrNull() ?: 0.0
    val funeralDebt = funeralDebtStr.toDoubleOrNull() ?: 0.0
    val rawWasiat = wasiatStr.toDoubleOrNull() ?: 0.0
    val afterDebt = (totalEstate - funeralDebt).coerceAtLeast(0.0)
    val maxWasiat = afterDebt / 3.0
    val validWasiat = rawWasiat.coerceAtMost(maxWasiat)
    val netInheritance = (afterDebt - validWasiat).coerceAtLeast(0.0)

    val results = remember(
        netInheritance, isDeceasedMale, hasSpouse, wifeCount,
        hasFather, hasMother, sonCount, daughterCount
    ) {
        calculateFaraid(
            net = netInheritance,
            isDeceasedMale = isDeceasedMale,
            hasSpouse = hasSpouse,
            wifeCount = wifeCount,
            hasFather = hasFather,
            hasMother = hasMother,
            sons = sonCount,
            daughters = daughterCount
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("1. Data Harta Tirkah", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)

        OutlinedTextField(
            value = totalEstateStr,
            onValueChange = { totalEstateStr = it.filter(Char::isDigit) },
            label = { Text("Total Harta Peninggalan (Rp)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = funeralDebtStr,
            onValueChange = { funeralDebtStr = it.filter(Char::isDigit) },
            label = { Text("Biaya Tajhiz Jenazah & Hutang (Rp)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = wasiatStr,
            onValueChange = { wasiatStr = it.filter(Char::isDigit) },
            label = { Text("Wasiat (Maksimal 1/3 Harta Bersih) (Rp)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        Text("2. Data Pewaris & Ahli Waris", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            FilterChip(
                selected = isDeceasedMale,
                onClick = { isDeceasedMale = true },
                label = { Text("Pewaris Laki-laki (Suami)") }
            )
            FilterChip(
                selected = !isDeceasedMale,
                onClick = { isDeceasedMale = false },
                label = { Text("Pewaris Perempuan (Istri)") }
            )
        }

        Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)) {
            Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(if (isDeceasedMale) "Istri Masih Hidup" else "Suami Masih Hidup")
                    Switch(checked = hasSpouse, onCheckedChange = { hasSpouse = it })
                }
                if (isDeceasedMale && hasSpouse) {
                    CounterRow("Jumlah Istri (1-4)", wifeCount) { wifeCount = it.coerceIn(1, 4) }
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Ayah Masih Hidup")
                    Switch(checked = hasFather, onCheckedChange = { hasFather = it })
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Ibu Masih Hidup")
                    Switch(checked = hasMother, onCheckedChange = { hasMother = it })
                }
                CounterRow("Jumlah Anak Laki-laki", sonCount) { sonCount = it.coerceAtLeast(0) }
                CounterRow("Jumlah Anak Perempuan", daughterCount) { daughterCount = it.coerceAtLeast(0) }
            }
        }

        Text("3. Hasil Pembagian Faraid", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
        ) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text("Harta Siap Dibagi: ${rupiah.format(netInheritance)}", fontWeight = FontWeight.Bold)
                HorizontalDivider()
                results.forEach { item ->
                    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.Top
                        ) {
                            Text(
                                text = "${item.heirName} (${item.portionLabel})",
                                fontWeight = FontWeight.SemiBold,
                                modifier = Modifier.weight(1f).padding(end = 12.dp)
                            )
                            Text(
                                text = rupiah.format(item.amount),
                                fontWeight = FontWeight.Bold,
                                maxLines = 1,
                                softWrap = false
                            )
                        }
                        Text(item.note, style = MaterialTheme.typography.bodySmall)
                    }
                    HorizontalDivider(color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.15f))
                }
            }
        }
    }
}

@Composable
private fun CounterRow(label: String, count: Int, onChange: (Int) -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(label)
        Row(verticalAlignment = Alignment.CenterVertically) {
            OutlinedButton(onClick = { onChange(count - 1) }, contentPadding = PaddingValues(0.dp), modifier = Modifier.size(34.dp)) {
                Text("-")
            }
            Text("$count", modifier = Modifier.padding(horizontal = 14.dp), fontWeight = FontWeight.Bold)
            OutlinedButton(onClick = { onChange(count + 1) }, contentPadding = PaddingValues(0.dp), modifier = Modifier.size(34.dp)) {
                Text("+")
            }
        }
    }
}

private fun calculateFaraid(
    net: Double,
    isDeceasedMale: Boolean,
    hasSpouse: Boolean,
    wifeCount: Int,
    hasFather: Boolean,
    hasMother: Boolean,
    sons: Int,
    daughters: Int
): List<FaraidShareResult> {
    if (net <= 0.0) return emptyList()
    val hasChildren = (sons + daughters) > 0

    var spouseFrac = 0.0
    var spouseLabel = ""
    if (hasSpouse) {
        if (isDeceasedMale) {
            spouseFrac = if (hasChildren) 1.0 / 8.0 else 1.0 / 4.0
            spouseLabel = if (hasChildren) "1/8" else "1/4"
        } else {
            spouseFrac = if (hasChildren) 1.0 / 4.0 else 1.0 / 2.0
            spouseLabel = if (hasChildren) "1/4" else "1/2"
        }
    }

    var motherFrac = 0.0
    var motherLabel = ""
    if (hasMother) {
        if (hasChildren) {
            motherFrac = 1.0 / 6.0
            motherLabel = "1/6"
        } else if (hasSpouse && hasFather) {
            motherFrac = (1.0 - spouseFrac) / 3.0
            motherLabel = "1/3 Sisa (Gharawain)"
        } else {
            motherFrac = 1.0 / 3.0
            motherLabel = "1/3"
        }
    }

    var fatherFixedFrac = 0.0
    var fatherGetsAsabah = false
    if (hasFather) {
        if (sons > 0) {
            fatherFixedFrac = 1.0 / 6.0
        } else if (daughters > 0) {
            fatherFixedFrac = 1.0 / 6.0
            fatherGetsAsabah = true
        } else {
            fatherGetsAsabah = true
        }
    }

    var daughtersFixedFrac = 0.0
    if (sons == 0 && daughters > 0) {
        daughtersFixedFrac = if (daughters == 1) 1.0 / 2.0 else 2.0 / 3.0
    }

    // Penyesuaian 'Aul jika total fardh > 1
    val totalFardh = spouseFrac + motherFrac + fatherFixedFrac + daughtersFixedFrac
    val scale = if (totalFardh > 1.0) 1.0 / totalFardh else 1.0

    val spouseVal = net * spouseFrac * scale
    val motherVal = net * motherFrac * scale
    val fatherFixedVal = net * fatherFixedFrac * scale
    val daughtersFixedVal = net * daughtersFixedFrac * scale

    val remainder = (net - (spouseVal + motherVal + fatherFixedVal + daughtersFixedVal)).coerceAtLeast(0.0)

    var sonsVal = 0.0
    var daughtersAsabahVal = 0.0
    var fatherAsabahVal = 0.0

    if (sons > 0) {
        val totalParts = (sons * 2) + daughters
        val onePart = remainder / totalParts
        sonsVal = onePart * 2 * sons
        daughtersAsabahVal = onePart * daughters
    } else if (fatherGetsAsabah) {
        fatherAsabahVal = remainder
    }

    val out = mutableListOf<FaraidShareResult>()
    if (hasSpouse) {
        if (isDeceasedMale) {
            val perWife = spouseVal / wifeCount
            out.add(FaraidShareResult("Istri ($wifeCount orang)", spouseLabel, spouseVal, "Masing-masing istri: ${String.format(Locale("id", "ID"), "Rp%,.0f", perWife)}"))
        } else {
            out.add(FaraidShareResult("Suami", spouseLabel, spouseVal, if (hasChildren) "1/4 karena ada keturunan" else "1/2 karena tidak ada keturunan"))
        }
    }
    if (hasMother) {
        out.add(FaraidShareResult("Ibu", motherLabel, motherVal, if (hasChildren) "1/6 karena pewaris memiliki anak" else "Bagian fardh ibu"))
    }
    if (hasFather) {
        val totalFather = fatherFixedVal + fatherAsabahVal
        val label = when {
            sons > 0 -> "1/6"
            daughters > 0 -> "1/6 + Ashabah"
            else -> "Ashabah"
        }
        out.add(FaraidShareResult("Ayah", label, totalFather, "Bagian ayah sesuai keberadaan anak"))
    }
    if (sons > 0) {
        val perSon = sonsVal / sons
        out.add(FaraidShareResult("Anak Laki-laki ($sons orang)", "Ashabah (2:1)", sonsVal, "Per anak laki-laki: ${String.format(Locale("id", "ID"), "Rp%,.0f", perSon)}"))
    }
    if (daughters > 0) {
        val totalD = daughtersFixedVal + daughtersAsabahVal
        val perD = totalD / daughters
        val dLabel = if (sons > 0) "Ashabah bil Ghair (1:2)" else if (daughters == 1) "1/2" else "2/3"
        out.add(FaraidShareResult("Anak Perempuan ($daughters orang)", dLabel, totalD, "Per anak perempuan: ${String.format(Locale("id", "ID"), "Rp%,.0f", perD)}"))
    }
    return out
}
