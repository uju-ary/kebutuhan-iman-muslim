package com.uju.kebutuhaniman

import android.app.AlarmManager
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.os.Build
import androidx.core.app.NotificationCompat
import java.util.*

object AlarmScheduler {
    const val ACTION_TRIGGER_ALARM = "com.uju.kebutuhaniman.TRIGGER_ALARM"
    const val ACTION_STOP_AUDIO = "com.uju.kebutuhaniman.STOP_AUDIO"

    fun isToggleEnabled(context: Context, key: String, defaultVal: Boolean = true): Boolean {
        return context.getSharedPreferences("alarm_toggles", Context.MODE_PRIVATE)
            .getBoolean(key, defaultVal)
    }

    fun setToggleEnabled(context: Context, key: String, enabled: Boolean) {
        context.getSharedPreferences("alarm_toggles", Context.MODE_PRIVATE)
            .edit()
            .putBoolean(key, enabled)
            .apply()
        rescheduleAll(context)
    }

    fun rescheduleAll(context: Context) {
        val (lat, lon) = PrayerTimeHelper.getSavedCoordinates(context)
        val now = System.currentTimeMillis()
        val today = Date()
        val tomorrow = Calendar.getInstance().apply { add(Calendar.DAY_OF_YEAR, 1) }.time

        val schedToday = PrayerTimeHelper.calculateSchedule(lat, lon, today)
        val schedTomorrow = PrayerTimeHelper.calculateSchedule(lat, lon, tomorrow)

        data class EventItem(
            val id: Int,
            val toggleKey: String,
            val defaultOn: Boolean,
            val title: String,
            val body: String,
            val slot: SoundSlot,
            val timeToday: Long,
            val timeTomorrow: Long
        )

        val events = listOf(
            EventItem(101, "imsak", true, "Waktu Imsak", "Segera bersiap, waktu Subuh 10 menit lagi.", SoundSlot.NOTIF_IMSAK, schedToday.imsak.time, schedTomorrow.imsak.time),
            EventItem(102, "subuh", true, "Waktu Sholat Subuh", "Assalatu khairum minan naum - Masuk waktu Subuh.", SoundSlot.ADZAN_SUBUH, schedToday.subuh.time, schedTomorrow.subuh.time),
            EventItem(103, "dzuhur", true, "Waktu Sholat Dzuhur", "Hayya 'alas shalah - Masuk waktu Dzuhur.", SoundSlot.ADZAN, schedToday.dzuhur.time, schedTomorrow.dzuhur.time),
            EventItem(104, "ashar", true, "Waktu Sholat Ashar", "Hayya 'alas shalah - Masuk waktu Ashar.", SoundSlot.ADZAN, schedToday.ashar.time, schedTomorrow.ashar.time),
            EventItem(105, "maghrib", true, "Waktu Sholat Maghrib", "Hayya 'alas shalah - Masuk waktu Maghrib.", SoundSlot.ADZAN, schedToday.maghrib.time, schedTomorrow.maghrib.time),
            EventItem(106, "isya", true, "Waktu Sholat Isya", "Hayya 'alas shalah - Masuk waktu Isya.", SoundSlot.ADZAN, schedToday.isya.time, schedTomorrow.isya.time),
            EventItem(107, "tahajud", false, "Sepertiga Malam (Tahajud)", "Waktunya bangun menunaikan sholat Tahajud & bermunajat.", SoundSlot.ALARM_TAHAJUD, schedToday.sepertigaMalam.time, schedTomorrow.sepertigaMalam.time)
        )

        val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager

        for (ev in events) {
            val intent = Intent(context, PrayerAlarmReceiver::class.java).apply {
                action = ACTION_TRIGGER_ALARM
                putExtra("title", ev.title)
                putExtra("body", ev.body)
                putExtra("slot_name", ev.slot.name)
                putExtra("notif_id", ev.id)
            }
            val pendingIntent = PendingIntent.getBroadcast(
                context,
                ev.id,
                intent,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )

            if (!isToggleEnabled(context, ev.toggleKey, ev.defaultOn)) {
                alarmManager.cancel(pendingIntent)
                continue
            }

            val triggerAt = if (ev.timeToday > now + 5000L) ev.timeToday else ev.timeTomorrow
            try {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S && !alarmManager.canScheduleExactAlarms()) {
                    alarmManager.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, triggerAt, pendingIntent)
                } else {
                    alarmManager.setExactAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, triggerAt, pendingIntent)
                }
            } catch (_: SecurityException) {
                alarmManager.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, triggerAt, pendingIntent)
            }
        }
    }
}

class PrayerAlarmReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action == AlarmScheduler.ACTION_STOP_AUDIO) {
            AudioStorageHelper.stopPreview()
            val nm = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            nm.cancelAll()
            return
        }

        val title = intent.getStringExtra("title") ?: "Kebutuhan Iman Muslim"
        val body = intent.getStringExtra("body") ?: "Pengingat Waktu Ibadah"
        val slotName = intent.getStringExtra("slot_name") ?: SoundSlot.ADZAN.name
        val notifId = intent.getIntExtra("notif_id", 100)

        val slot = try {
            SoundSlot.valueOf(slotName)
        } catch (_: Exception) {
            SoundSlot.ADZAN
        }

        AudioStorageHelper.playPreview(context, slot) {}
        showNotification(context, notifId, title, body)
        AlarmScheduler.rescheduleAll(context)
    }

    private fun showNotification(context: Context, id: Int, title: String, body: String) {
        val channelId = "kebutuhan_iman_channel"
        val nm = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                channelId,
                "Pengingat Sholat, Imsak & Tahajud",
                NotificationManager.IMPORTANCE_HIGH
            ).apply {
                setSound(null, null)
            }
            nm.createNotificationChannel(channel)
        }

        val openAppIntent = PendingIntent.getActivity(
            context,
            0,
            Intent(context, MainActivity::class.java),
            PendingIntent.FLAG_IMMUTABLE
        )

        val stopIntent = PendingIntent.getBroadcast(
            context,
            999,
            Intent(context, PrayerAlarmReceiver::class.java).apply {
                action = AlarmScheduler.ACTION_STOP_AUDIO
            },
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val notif = NotificationCompat.Builder(context, channelId)
            .setSmallIcon(android.R.drawable.ic_lock_idle_alarm)
            .setContentTitle(title)
            .setContentText(body)
            .setPriority(NotificationCompat.PRIORITY_MAX)
            .setCategory(NotificationCompat.CATEGORY_ALARM)
            .setContentIntent(openAppIntent)
            .addAction(android.R.drawable.ic_media_pause, "Matikan Suara", stopIntent)
            .setAutoCancel(true)
            .build()

        nm.notify(id, notif)
    }
}

class BootReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action == Intent.ACTION_BOOT_COMPLETED) {
            AlarmScheduler.rescheduleAll(context)
        }
    }
}
