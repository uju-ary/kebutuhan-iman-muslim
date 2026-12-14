package com.uju.kebutuhaniman

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DailyPrayersScreen() {
    val context = LocalContext.current
    val allPrayers = remember { prayersPart1 + prayersPart2 + prayersPart3 }

    var selectedCategory by remember { mutableStateOf<PrayerCategoryInfo?>(null) }
    var selectedSubcategory by remember { mutableStateOf("A. Sebelum Salat") }
    var searchQuery by remember { mutableStateOf("") }
    var activePrayerDetail by remember { mutableStateOf<DailyPrayerItem?>(null) }
    var arabicFontSize by remember { mutableStateOf(MemorizationStorage.getArabicFontSize(context)) }
    var showFontDialog by remember { mutableStateOf(false) }

    val memorizedMap = remember {
        mutableStateMapOf<String, Boolean>().apply {
            allPrayers.forEach { item ->
                put(item.uniqueId, MemorizationStorage.isMemorized(context, item.uniqueId))
            }
        }
    }

    BackHandler(enabled = selectedCategory != null) {
        selectedCategory = null
    }

    Column(modifier = Modifier.fillMaxSize()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                placeholder = { Text("Cari doa...", maxLines = 1) },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                trailingIcon = {
                    if (searchQuery.isNotEmpty()) {
                        IconButton(onClick = { searchQuery = "" }) {
                            Icon(Icons.Default.Clear, contentDescription = "Hapus")
                        }
                    }
                },
                singleLine = true,
                modifier = Modifier.weight(1f)
            )
            FilledTonalIconButton(onClick = { showFontDialog = true }) {
                Icon(Icons.Default.FormatSize, contentDescription = "Ukuran Teks Arab")
            }
        }

        if (searchQuery.isNotBlank()) {
            val searchResults = remember(searchQuery) {
                allPrayers.filter {
                    it.title.contains(searchQuery, ignoreCase = true) ||
                        it.latin.contains(searchQuery, ignoreCase = true) ||
                        it.translation.contains(searchQuery, ignoreCase = true)
                }
            }
            LazyColumn(
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                item {
                    Text(
                        text = "Hasil Pencarian (${searchResults.size} doa)",
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
                items(searchResults, key = { it.uniqueId }) { prayer ->
                    PrayerListItemCard(
                        prayer = prayer,
                        isMemorized = memorizedMap[prayer.uniqueId] == true,
                        onClick = { activePrayerDetail = prayer }
                    )
                }
            }
        } else if (selectedCategory == null) {
            LazyColumn(
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(mainPrayerCategories, key = { it.id }) { cat ->
                    val prayersInCat = allPrayers.filter { it.categoryId == cat.id }
                    val totalCount = prayersInCat.size
                    val memorizedCount = prayersInCat.count { memorizedMap[it.uniqueId] == true }

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                selectedSubcategory = "A. Sebelum Salat"
                                selectedCategory = cat
                            },
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "${cat.number}. ${cat.title}",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = "$totalCount materi doa • Hafal: $memorizedCount/$totalCount",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Icon(
                                imageVector = Icons.Default.ChevronRight,
                                contentDescription = "Buka Kategori",
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                }
            }
        } else {
            val currentCat = selectedCategory!!
            Column(modifier = Modifier.fillMaxSize()) {
                Surface(
                    color = MaterialTheme.colorScheme.secondaryContainer,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 8.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        IconButton(onClick = { selectedCategory = null }) {
                            Icon(Icons.Default.ArrowBack, contentDescription = "Kembali ke Kategori")
                        }
                        Text(
                            text = "${currentCat.number}. ${currentCat.title}",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }

                if (currentCat.hasSubcategories) {
                    val subcats = listOf(
                        "A. Sebelum Salat",
                        "B. Bacaan di Dalam Salat",
                        "C. Sesudah Salat"
                    )
                    LazyRow(
                        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(subcats) { sub ->
                            FilterChip(
                                selected = selectedSubcategory == sub,
                                onClick = { selectedSubcategory = sub },
                                label = { Text(sub) }
                            )
                        }
                    }
                }

                val prayersToDisplay = remember(currentCat, selectedSubcategory) {
                    allPrayers.filter { item ->
                        if (currentCat.hasSubcategories) {
                            item.categoryId == currentCat.id && item.subcategory == selectedSubcategory
                        } else {
                            item.categoryId == currentCat.id
                        }
                    }
                }

                LazyColumn(
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.fillMaxSize()
                ) {
                    items(prayersToDisplay, key = { it.uniqueId }) { prayer ->
                        PrayerListItemCard(
                            prayer = prayer,
                            isMemorized = memorizedMap[prayer.uniqueId] == true,
                            onClick = { activePrayerDetail = prayer }
                        )
                    }
                }
            }
        }
    }

    if (activePrayerDetail != null) {
        val prayer = activePrayerDetail!!
        val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
        val isHafal = memorizedMap[prayer.uniqueId] == true
        var zikirCounter by remember(prayer.uniqueId) { mutableIntStateOf(0) }

        ModalBottomSheet(
            onDismissRequest = { activePrayerDetail = null },
            sheetState = sheetState
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
                    .padding(bottom = 24.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = prayer.title,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.weight(1f)
                    )
                    IconButton(onClick = {
                        val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                        val textToCopy = "${prayer.title}\n\n${prayer.arabic}\n\n${prayer.latin}\n\nArtinya: \"${prayer.translation}\"\n(${prayer.source} ${prayer.referenceNumber})"
                        clipboard.setPrimaryClip(ClipData.newPlainText("Doa Harian", textToCopy))
                        Toast.makeText(context, "Teks doa disalin", Toast.LENGTH_SHORT).show()
                    }) {
                        Icon(Icons.Default.ContentCopy, contentDescription = "Salin Doa")
                    }
                }

                HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))

                Column(
                    modifier = Modifier
                        .weight(1f, fill = false)
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = prayer.arabic,
                        style = MaterialTheme.typography.headlineSmall.copy(
                            fontSize = arabicFontSize.sp,
                            lineHeight = (arabicFontSize * 1.6f).sp
                        ),
                        textAlign = TextAlign.End,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 6.dp)
                    )

                    Text(
                        text = prayer.latin,
                        style = MaterialTheme.typography.bodyLarge,
                        fontStyle = FontStyle.Italic,
                        fontWeight = FontWeight.Medium,
                        color = MaterialTheme.colorScheme.secondary
                    )

                    Text(
                        text = "Artinya:\n\"${prayer.translation}\"",
                        style = MaterialTheme.typography.bodyMedium
                    )

                    if (prayer.repeatCount > 1) {
                        Card(
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Column {
                                    Text(
                                        text = "Penghitung Bacaan (${prayer.repeatCount}x)",
                                        style = MaterialTheme.typography.labelLarge,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        text = "Terbaca: $zikirCounter / ${prayer.repeatCount}",
                                        style = MaterialTheme.typography.bodyMedium
                                    )
                                }
                                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    OutlinedButton(onClick = { zikirCounter = 0 }) {
                                        Text("Reset")
                                    }
                                    Button(onClick = {
                                        if (zikirCounter < prayer.repeatCount) zikirCounter++
                                    }) {
                                        Text("+1")
                                    }
                                }
                            }
                        }
                    }

                    Card(
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(
                                text = "Sumber: ${prayer.source}" + if (prayer.referenceNumber.isNotBlank()) " (${prayer.referenceNumber})" else "",
                                style = MaterialTheme.typography.bodySmall,
                                fontWeight = FontWeight.SemiBold
                            )
                            if (prayer.hadithGrade.isNotBlank()) {
                                Text(
                                    text = "Derajat: ${prayer.hadithGrade}",
                                    style = MaterialTheme.typography.bodySmall
                                )
                            }
                            Text(
                                text = "Waktu Dibaca: ${prayer.whenToRead}",
                                style = MaterialTheme.typography.bodySmall
                            )
                            if (!prayer.salatPosition.isNullOrBlank()) {
                                Text(
                                    text = "Posisi Salat: ${prayer.salatPosition}",
                                    style = MaterialTheme.typography.bodySmall
                                )
                            }
                            if (!prayer.repeatNote.isNullOrBlank()) {
                                Text(
                                    text = "Pengulangan: ${prayer.repeatNote}",
                                    style = MaterialTheme.typography.bodySmall
                                )
                            }
                            if (!prayer.scholarlyNote.isNullOrBlank()) {
                                Text(
                                    text = "Catatan: ${prayer.scholarlyNote}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.tertiary
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedButton(
                        onClick = { activePrayerDetail = null },
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Tutup")
                    }

                    Button(
                        onClick = {
                            val nextState = !isHafal
                            memorizedMap[prayer.uniqueId] = nextState
                            MemorizationStorage.setMemorized(context, prayer.uniqueId, nextState)
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (isHafal) Color(0xFF2E7D32) else MaterialTheme.colorScheme.secondaryContainer,
                            contentColor = if (isHafal) Color.White else MaterialTheme.colorScheme.onSecondaryContainer
                        ),
                        modifier = Modifier.weight(1.4f)
                    ) {
                        Icon(
                            imageVector = if (isHafal) Icons.Default.CheckBox else Icons.Default.CheckBoxOutlineBlank,
                            contentDescription = null,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = if (isHafal) "Sudah Hafal" else "Belum Hafal",
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }

    if (showFontDialog) {
        AlertDialog(
            onDismissRequest = { showFontDialog = false },
            title = { Text("Ukuran Teks Arab") },
            text = {
                Column {
                    Text("Ukuran saat ini: ${arabicFontSize.toInt()} sp")
                    Slider(
                        value = arabicFontSize,
                        onValueChange = {
                            arabicFontSize = it
                            MemorizationStorage.setArabicFontSize(context, it)
                        },
                        valueRange = 18f..36f
                    )
                }
            },
            confirmButton = {
                TextButton(onClick = { showFontDialog = false }) {
                    Text("Selesai")
                }
            }
        )
    }
}

@Composable
private fun PrayerListItemCard(
    prayer: DailyPrayerItem,
    isMemorized: Boolean,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = prayer.title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = prayer.source + if (prayer.referenceNumber.isNotBlank()) " • ${prayer.referenceNumber}" else "",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Spacer(modifier = Modifier.width(8.dp))
            AssistChip(
                onClick = onClick,
                label = {
                    Text(
                        text = if (isMemorized) "Sudah Hafal" else "Belum Hafal",
                        style = MaterialTheme.typography.labelSmall
                    )
                },
                leadingIcon = {
                    Icon(
                        imageVector = if (isMemorized) Icons.Default.CheckCircle else Icons.Default.RadioButtonUnchecked,
                        contentDescription = null,
                        tint = if (isMemorized) Color(0xFF4CAF50) else MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(16.dp)
                    )
                }
            )
        }
    }
}
