package com.uju.kebutuhaniman

import android.annotation.SuppressLint
import android.content.Context
import android.location.Location
import com.batoulapps.adhan.*
import com.batoulapps.adhan.data.DateComponents
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import com.google.android.gms.tasks.CancellationTokenSource
import java.text.SimpleDateFormat
import java.util.*

data class DailySchedule(
    val latitude: Double,
    val longitude: Double,
    val qiblaDirection: Double,
    val imsak: Date,
    val subuh: Date,
    val terbit: Date,
    val dzuhur: Date,
    val ashar: Date,
    val maghrib: Date,
    val isya: Date,
    val sepertigaMalam: Date
)

object PrayerTimeHelper {

    fun saveCoordinates(context: Context, lat: Double, lon: Double) {
        context.getSharedPreferences("location_prefs", Context.MODE_PRIVATE)
            .edit()
            .putFloat("lat", lat.toFloat())
            .putFloat("lon", lon.toFloat())
            .putBoolean("has_gps", true)
            .apply()
    }

    fun getSavedCoordinates(context: Context): Pair<Double, Double> {
        val prefs = context.getSharedPreferences("location_prefs", Context.MODE_PRIVATE)
        // Default Monas Jakarta jika GPS belum pernah diambil
        val lat = prefs.getFloat("lat", -6.1754f).toDouble()
        val lon = prefs.getFloat("lon", 106.8272f).toDouble()
        return Pair(lat, lon)
    }

    fun hasSavedGps(context: Context): Boolean {
        return context.getSharedPreferences("location_prefs", Context.MODE_PRIVATE)
            .getBoolean("has_gps", false)
    }

    @SuppressLint("MissingPermission")
    fun fetchCurrentLocation(context: Context, onResult: (Double, Double, Boolean) -> Unit) {
        val client = LocationServices.getFusedLocationProviderClient(context)
        val tokenSource = CancellationTokenSource()
        client.getCurrentLocation(Priority.PRIORITY_HIGH_ACCURACY, tokenSource.token)
            .addOnSuccessListener { location: Location? ->
                if (location != null) {
                    saveCoordinates(context, location.latitude, location.longitude)
                    onResult(location.latitude, location.longitude, true)
                } else {
                    client.lastLocation.addOnSuccessListener { last: Location? ->
                        if (last != null) {
                            saveCoordinates(context, last.latitude, last.longitude)
                            onResult(last.latitude, last.longitude, true)
                        } else {
                            val (lat, lon) = getSavedCoordinates(context)
                            onResult(lat, lon, false)
                        }
                    }
                }
            }
            .addOnFailureListener {
                val (lat, lon) = getSavedCoordinates(context)
                onResult(lat, lon, false)
            }
    }

    fun calculateSchedule(lat: Double, lon: Double, date: Date = Date()): DailySchedule {
        val coordinates = Coordinates(lat, lon)
        val dateComponents = DateComponents.from(date)

        // Parameter Kemenag RI / Asia Tenggara (Subuh 20 derajat, Isya 18 derajat)
        val params = CalculationMethod.SINGAPORE.parameters
        params.apply {
            madhab = Madhab.SHAFI
            adjustments.fajr = 2
            adjustments.dhuhr = 2
            adjustments.asr = 2
            adjustments.maghrib = 2
            adjustments.isha = 2
        }

        val prayerTimes = PrayerTimes(coordinates, dateComponents, params)
        val qibla = Qibla(coordinates).direction

        // Imsak = 10 menit sebelum Subuh
        val imsakCal = Calendar.getInstance().apply {
            time = prayerTimes.fajr
            add(Calendar.MINUTE, -10)
        }

        // Hitung Sepertiga Malam Terakhir (antara Maghrib hari ini ke Subuh esok)
        val tomorrowCal = Calendar.getInstance().apply {
            time = date
            add(Calendar.DAY_OF_YEAR, 1)
        }
        val tomorrowPrayers = PrayerTimes(coordinates, DateComponents.from(tomorrowCal.time), params)
        val nightDurationMs = tomorrowPrayers.fajr.time - prayerTimes.maghrib.time
        val lastThirdStartMs = prayerTimes.maghrib.time + ((nightDurationMs * 2) / 3)

        return DailySchedule(
            latitude = lat,
            longitude = lon,
            qiblaDirection = qibla,
            imsak = imsakCal.time,
            subuh = prayerTimes.fajr,
            terbit = prayerTimes.sunrise,
            dzuhur = prayerTimes.dhuhr,
            ashar = prayerTimes.asr,
            maghrib = prayerTimes.maghrib,
            isya = prayerTimes.isha,
            sepertigaMalam = Date(lastThirdStartMs)
        )
    }

    fun formatTime(date: Date): String {
        return SimpleDateFormat("HH:mm", Locale.getDefault()).format(date)
    }
}
