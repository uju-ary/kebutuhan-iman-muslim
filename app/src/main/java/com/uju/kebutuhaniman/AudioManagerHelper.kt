package com.uju.kebutuhaniman

import android.content.Context
import android.media.AudioAttributes
import android.media.MediaPlayer
import android.net.Uri
import android.provider.OpenableColumns
import java.io.File
import java.io.FileOutputStream
import java.nio.ByteBuffer
import java.nio.ByteOrder
import kotlin.math.PI
import kotlin.math.exp
import kotlin.math.sin

enum class SoundSlot(
    val key: String,
    val title: String,
    val description: String,
    val customFileName: String,
    val defaultFileName: String,
    val defaultFreqHz: Double,
    val defaultDurationSec: Int
) {
    ADZAN(
        key = "adzan",
        title = "Suara Adzan (Dzuhur - Isya)",
        description = "Diputar saat masuk waktu Dzuhur, Ashar, Maghrib, dan Isya",
        customFileName = "custom_adzan.audio",
        defaultFileName = "default_adzan.wav",
        defaultFreqHz = 523.25,
        defaultDurationSec = 4
    ),
    ADZAN_SUBUH(
        key = "adzan_subuh",
        title = "Suara Adzan Subuh",
        description = "Audio tersendiri khusus untuk waktu sholat Subuh",
        customFileName = "custom_adzan_subuh.audio",
        defaultFileName = "default_adzan_subuh.wav",
        defaultFreqHz = 587.33,
        defaultDurationSec = 4
    ),
    ALARM_TAHAJUD(
        key = "alarm_tahajud",
        title = "Alarm Sepertiga Malam (Tahajud)",
        description = "Suara alarm pengingat bangun sholat Tahajud",
        customFileName = "custom_alarm_tahajud.audio",
        defaultFileName = "default_alarm_tahajud.wav",
        defaultFreqHz = 659.25,
        defaultDurationSec = 4
    ),
    NOTIF_IMSAK(
        key = "notif_imsak",
        title = "Notifikasi Waktu Imsak",
        description = "Suara pemberitahuan saat memasuki waktu Imsak",
        customFileName = "custom_notif_imsak.audio",
        defaultFileName = "default_notif_imsak.wav",
        defaultFreqHz = 783.99,
        defaultDurationSec = 2
    )
}

object AudioStorageHelper {
    private var activePlayer: MediaPlayer? = null

    fun ensureDefaultAudioExists(context: Context, slot: SoundSlot): File {
        val defaultFile = File(context.filesDir, slot.defaultFileName)
        if (!defaultFile.exists() || defaultFile.length() == 0L) {
            generateChimeWav(defaultFile, slot.defaultFreqHz, slot.defaultDurationSec)
        }
        return defaultFile
    }

    fun saveCustomSound(context: Context, slot: SoundSlot, sourceUri: Uri): Boolean {
        return try {
            val destFile = File(context.filesDir, slot.customFileName)
            context.contentResolver.openInputStream(sourceUri)?.use { input ->
                FileOutputStream(destFile).use { output ->
                    input.copyTo(output)
                }
            }
            val displayName = getFileNameFromUri(context, sourceUri) ?: "Audio Custom"
            context.getSharedPreferences("audio_prefs", Context.MODE_PRIVATE)
                .edit()
                .putString("${slot.key}_name", displayName)
                .apply()
            true
        } catch (e: Exception) {
            e.printStackTrace()
            false
        }
    }

    fun resetToDefault(context: Context, slot: SoundSlot) {
        val customFile = File(context.filesDir, slot.customFileName)
        if (customFile.exists()) customFile.delete()
        context.getSharedPreferences("audio_prefs", Context.MODE_PRIVATE)
            .edit()
            .remove("${slot.key}_name")
            .apply()
    }

    fun isCustomActive(context: Context, slot: SoundSlot): Boolean {
        val customFile = File(context.filesDir, slot.customFileName)
        return customFile.exists() && customFile.length() > 0L
    }

    fun getActiveSoundLabel(context: Context, slot: SoundSlot): String {
        return if (isCustomActive(context, slot)) {
            val savedName = context.getSharedPreferences("audio_prefs", Context.MODE_PRIVATE)
                .getString("${slot.key}_name", "Audio Custom")
            "Custom: $savedName"
        } else {
            "Default Bawaan Aplikasi"
        }
    }

    fun getActiveSoundUri(context: Context, slot: SoundSlot): Uri {
        val customFile = File(context.filesDir, slot.customFileName)
        return if (customFile.exists() && customFile.length() > 0L) {
            Uri.fromFile(customFile)
        } else {
            Uri.fromFile(ensureDefaultAudioExists(context, slot))
        }
    }

    fun playPreview(context: Context, slot: SoundSlot, onFinished: () -> Unit) {
        stopPreview()
        try {
            val uri = getActiveSoundUri(context, slot)
            val usage = if (slot == SoundSlot.NOTIF_IMSAK) {
                AudioAttributes.USAGE_NOTIFICATION
            } else {
                AudioAttributes.USAGE_ALARM
            }
            activePlayer = MediaPlayer().apply {
                setAudioAttributes(
                    AudioAttributes.Builder()
                        .setUsage(usage)
                        .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                        .build()
                )
                setDataSource(context, uri)
                prepare()
                setOnCompletionListener {
                    stopPreview()
                    onFinished()
                }
                start()
            }
        } catch (e: Exception) {
            e.printStackTrace()
            onFinished()
        }
    }

    fun stopPreview() {
        try {
            activePlayer?.let {
                if (it.isPlaying) it.stop()
                it.release()
            }
        } catch (_: Exception) {
        } finally {
            activePlayer = null
        }
    }

    private fun getFileNameFromUri(context: Context, uri: Uri): String? {
        var name: String? = null
        context.contentResolver.query(uri, null, null, null, null)?.use { cursor ->
            val nameIndex = cursor.getColumnIndex(OpenableColumns.DISPLAY_NAME)
            if (cursor.moveToFirst() && nameIndex >= 0) {
                name = cursor.getString(nameIndex)
            }
        }
        return name
    }

    private fun generateChimeWav(file: File, baseFreq: Double, durationSec: Int) {
        val sampleRate = 22050
        val numSamples = sampleRate * durationSec
        val pcmData = ByteArray(numSamples * 2)
        val buffer = ByteBuffer.wrap(pcmData).order(ByteOrder.LITTLE_ENDIAN)

        for (i in 0 until numSamples) {
            val t = i.toDouble() / sampleRate
            val pulse = t % 1.0
            val envelope = exp(-3.5 * pulse)
            val wave = (sin(2.0 * PI * baseFreq * t) * 0.6 +
                    sin(2.0 * PI * (baseFreq * 1.5) * t) * 0.3) * envelope
            val sample = (wave * 24000).toInt().coerceIn(-32768, 32767).toShort()
            buffer.putShort(sample)
        }

        FileOutputStream(file).use { out ->
            val dataSize = pcmData.size
            val header = ByteBuffer.allocate(44).order(ByteOrder.LITTLE_ENDIAN).apply {
                put("RIFF".toByteArray())
                putInt(36 + dataSize)
                put("WAVE".toByteArray())
                put("fmt ".toByteArray())
                putInt(16)
                putShort(1)
                putShort(1)
                putInt(sampleRate)
                putInt(sampleRate * 2)
                putShort(2)
                putShort(16)
                put("data".toByteArray())
                putInt(dataSize)
            }
            out.write(header.array())
            out.write(pcmData)
        }
    }
}
