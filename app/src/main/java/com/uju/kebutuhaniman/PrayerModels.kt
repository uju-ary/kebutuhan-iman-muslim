package com.uju.kebutuhaniman

import android.content.Context

data class PrayerCategoryInfo(
    val id: String,
    val number: Int,
    val title: String,
    val hasSubcategories: Boolean = false
)

data class DailyPrayerItem(
    val uniqueId: String,
    val categoryId: String,
    val subcategory: String? = null,
    val title: String,
    val arabic: String,
    val latin: String,
    val translation: String,
    val source: String,
    val referenceNumber: String,
    val hadithGrade: String,
    val whenToRead: String,
    val salatPosition: String? = null,
    val repeatCount: Int = 1,
    val repeatNote: String? = null,
    val scholarlyNote: String? = null
)

object MemorizationStorage {
    private const val PREFS_NAME = "doa_hafalan_prefs_v1"

    fun isMemorized(context: Context, uniqueId: String): Boolean {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        return prefs.getBoolean("hafal_$uniqueId", false)
    }

    fun setMemorized(context: Context, uniqueId: String, memorized: Boolean) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        prefs.edit().putBoolean("hafal_$uniqueId", memorized).apply()
    }

    fun getArabicFontSize(context: Context): Float {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        return prefs.getFloat("arabic_font_size", 24f)
    }

    fun setArabicFontSize(context: Context, size: Float) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        prefs.edit().putFloat("arabic_font_size", size).apply()
    }
}

val mainPrayerCategories = listOf(
    PrayerCategoryInfo("cat_tidur", 1, "Tidur dan Bangun"),
    PrayerCategoryInfo("cat_mandi", 2, "Kamar Mandi dan Pakaian"),
    PrayerCategoryInfo("cat_makan", 3, "Makan dan Minum"),
    PrayerCategoryInfo("cat_rumah", 4, "Rumah dan Perjalanan"),
    PrayerCategoryInfo("cat_wudu", 5, "Wudu dan Masjid"),
    PrayerCategoryInfo("cat_salat", 6, "Salat dan Bacaan di Dalamnya", hasSubcategories = true),
    PrayerCategoryInfo("cat_zikir", 7, "Zikir Pagi dan Petang"),
    PrayerCategoryInfo("cat_keluarga", 8, "Keluarga dan Rezeki"),
    PrayerCategoryInfo("cat_ilmu", 9, "Ilmu, Hati, dan Kesehatan"),
    PrayerCategoryInfo("cat_alam", 10, "Alam, Musibah, dan Keselamatan"),
    PrayerCategoryInfo("cat_quran", 11, "Ayat dan Doa Pilihan Al-Qur'an")
)
