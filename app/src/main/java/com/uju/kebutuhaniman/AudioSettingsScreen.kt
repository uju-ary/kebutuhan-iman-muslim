package com.uju.kebutuhaniman

import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun AudioSettingsScreen() {
    val context = LocalContext.current
    var targetSlot by remember { mutableStateOf<SoundSlot?>(null) }
    var playingSlot by remember { mutableStateOf<SoundSlot?>(null) }
    var refreshTrigger by remember { mutableIntStateOf(0) }

    DisposableEffect(Unit) {
        onDispose { AudioStorageHelper.stopPreview() }
    }

    val audioPicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        val slot = targetSlot
        if (uri != null && slot != null) {
            val saved = AudioStorageHelper.saveCustomSound(context, slot, uri)
            if (saved) {
                refreshTrigger++
                Toast.makeText(context, "${slot.title} berhasil diganti", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(context, "Gagal menyimpan file audio", Toast.LENGTH_SHORT).show()
            }
        }
    }

    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        items(SoundSlot.entries) { slot ->
            val currentLabel = remember(refreshTrigger) {
                AudioStorageHelper.getActiveSoundLabel(context, slot)
            }
            val hasCustom = remember(refreshTrigger) {
                AudioStorageHelper.isCustomActive(context, slot)
            }
            val isPlaying = playingSlot == slot

            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(slot.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Text(slot.description, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)

                    AssistChip(
                        onClick = {},
                        label = { Text(currentLabel) },
                        leadingIcon = {
                            Icon(
                                imageVector = if (hasCustom) Icons.Default.MusicNote else Icons.Default.VolumeUp,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        OutlinedButton(
                            onClick = {
                                if (isPlaying) {
                                    AudioStorageHelper.stopPreview()
                                    playingSlot = null
                                } else {
                                    playingSlot = slot
                                    AudioStorageHelper.playPreview(context, slot) {
                                        playingSlot = null
                                    }
                                }
                            },
                            modifier = Modifier.weight(1f)
                        ) {
                            Icon(if (isPlaying) Icons.Default.Stop else Icons.Default.PlayArrow, contentDescription = null)
                            Spacer(Modifier.width(4.dp))
                            Text(if (isPlaying) "Stop" else "Tes")
                        }

                        Button(
                            onClick = {
                                targetSlot = slot
                                audioPicker.launch("audio/*")
                            },
                            modifier = Modifier.weight(1.3f)
                        ) {
                            Icon(Icons.Default.FolderOpen, contentDescription = null)
                            Spacer(Modifier.width(4.dp))
                            Text("Ganti")
                        }

                        if (hasCustom) {
                            IconButton(
                                onClick = {
                                    AudioStorageHelper.stopPreview()
                                    if (playingSlot == slot) playingSlot = null
                                    AudioStorageHelper.resetToDefault(context, slot)
                                    refreshTrigger++
                                    Toast.makeText(context, "Kembali ke suara default", Toast.LENGTH_SHORT).show()
                                }
                            ) {
                                Icon(Icons.Default.Restore, contentDescription = "Reset Default")
                            }
                        }
                    }
                }
            }
        }
    }
}
