package com.uju.kebutuhaniman

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import java.text.NumberFormat
import java.util.Locale

@Composable
fun ZakatCalculatorScreen() {
    var tabIndex by remember { mutableIntStateOf(0) }
    val tabs = listOf("Zakat Maal", "Zakat Penghasilan", "Zakat Fitrah")

    var goldPriceStr by remember { mutableStateOf("1400000") }
    var savingsStr by remember { mutableStateOf("") }
    var goldWeightStr by remember { mutableStateOf("") }
    var debtStr by remember { mutableStateOf("") }

    var monthlyIncomeStr by remember { mutableStateOf("") }
    var monthlyBonusStr by remember { mutableStateOf("") }

    var familyCountStr by remember { mutableStateOf("1") }
    var ricePriceStr by remember { mutableStateOf("15000") }

    val rupiah = remember { NumberFormat.getCurrencyInstance(Locale("id", "ID")).apply { maximumFractionDigits = 0 } }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        TabRow(selectedTabIndex = tabIndex) {
            tabs.forEachIndexed { idx, title ->
                Tab(
                    selected = tabIndex == idx,
                    onClick = { tabIndex = idx },
                    text = { Text(title, maxLines = 1) }
                )
            }
        }

        when (tabIndex) {
            0 -> {
                val goldPrice = goldPriceStr.toDoubleOrNull() ?: 0.0
                val nisab = goldPrice * 85.0
                val savings = savingsStr.toDoubleOrNull() ?: 0.0
                val goldGram = goldWeightStr.toDoubleOrNull() ?: 0.0
                val debt = debtStr.toDoubleOrNull() ?: 0.0
                val netWealth = (savings + (goldGram * goldPrice) - debt).coerceAtLeast(0.0)
                val isWajib = netWealth >= nisab && nisab > 0
                val zakatAmount = if (isWajib) netWealth * 0.025 else 0.0

                OutlinedTextField(
                    value = goldPriceStr,
                    onValueChange = { goldPriceStr = it.filter(Char::isDigit) },
                    label = { Text("Harga Emas per Gram (Rp)") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = savingsStr,
                    onValueChange = { savingsStr = it.filter(Char::isDigit) },
                    label = { Text("Total Tabungan / Deposito / Uang Tunai (Rp)") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = goldWeightStr,
                    onValueChange = { goldWeightStr = it.filter { c -> c.isDigit() || c == '.' } },
                    label = { Text("Berat Emas / Perak Simpanan (Gram)") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = debtStr,
                    onValueChange = { debtStr = it.filter(Char::isDigit) },
                    label = { Text("Hutang Jatuh Tempo (Rp)") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.fillMaxWidth()
                )

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text("Nisab (85 gr emas): ${rupiah.format(nisab)}", style = MaterialTheme.typography.bodyMedium)
                        Text("Harta Bersih (1 Haul): ${rupiah.format(netWealth)}", style = MaterialTheme.typography.bodyMedium)
                        HorizontalDivider()
                        Text(
                            text = if (isWajib) "Wajib Zakat Maal (2,5%):" else "Belum Mencapai Nisab",
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = rupiah.format(zakatAmount),
                            style = MaterialTheme.typography.headlineMedium,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
            1 -> {
                val goldPrice = goldPriceStr.toDoubleOrNull() ?: 0.0
                val monthlyNisab = (goldPrice * 85.0) / 12.0
                val income = monthlyIncomeStr.toDoubleOrNull() ?: 0.0
                val bonus = monthlyBonusStr.toDoubleOrNull() ?: 0.0
                val totalMonthly = income + bonus
                val isWajib = totalMonthly >= monthlyNisab && monthlyNisab > 0
                val zakatAmount = if (isWajib) totalMonthly * 0.025 else 0.0

                OutlinedTextField(
                    value = goldPriceStr,
                    onValueChange = { goldPriceStr = it.filter(Char::isDigit) },
                    label = { Text("Harga Emas per Gram (Rp)") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = monthlyIncomeStr,
                    onValueChange = { monthlyIncomeStr = it.filter(Char::isDigit) },
                    label = { Text("Penghasilan Bulanan (Rp)") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = monthlyBonusStr,
                    onValueChange = { monthlyBonusStr = it.filter(Char::isDigit) },
                    label = { Text("Pendapatan Lain / Bonus (Rp)") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.fillMaxWidth()
                )

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text("Nisab Bulanan (85 gr / 12): ${rupiah.format(monthlyNisab)}", style = MaterialTheme.typography.bodyMedium)
                        Text("Total Penghasilan: ${rupiah.format(totalMonthly)}", style = MaterialTheme.typography.bodyMedium)
                        HorizontalDivider()
                        Text(
                            text = if (isWajib) "Wajib Zakat Profesi (2,5%):" else "Belum Mencapai Nisab Bulanan",
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = rupiah.format(zakatAmount),
                            style = MaterialTheme.typography.headlineMedium,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
            2 -> {
                val count = (familyCountStr.toIntOrNull() ?: 1).coerceAtLeast(1)
                val ricePrice = ricePriceStr.toDoubleOrNull() ?: 15000.0
                val totalKg = count * 2.5
                val totalMoney = totalKg * ricePrice

                OutlinedTextField(
                    value = familyCountStr,
                    onValueChange = { familyCountStr = it.filter(Char::isDigit) },
                    label = { Text("Jumlah Anggota Keluarga (Jiwa)") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = ricePriceStr,
                    onValueChange = { ricePriceStr = it.filter(Char::isDigit) },
                    label = { Text("Harga Beras per Kg (Rp)") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.fillMaxWidth()
                )

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text("Takaran Beras: $totalKg Kg (2,5 Kg / jiwa)", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Text("Atau Setara Uang Tunai:", style = MaterialTheme.typography.bodyMedium)
                        Text(
                            text = rupiah.format(totalMoney),
                            style = MaterialTheme.typography.headlineMedium,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}
