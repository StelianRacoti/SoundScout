package com.example.songcatalogueapp.infra.local

import android.content.SharedPreferences
import androidx.core.content.edit
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import javax.inject.Inject

class SharedPreferencesHelper @Inject constructor(private val prefs: SharedPreferences) {

    fun saveString(key: String, value: String) {
        prefs.edit { putString(key, value) }
    }

    fun getString(key: String, default: String = ""): String {
        return prefs.getString(key, default) ?: default
    }

    fun saveBoolean(key: String, value: Boolean) {
        prefs.edit { putBoolean(key, value) }
    }

    fun getBoolean(key: String, default: Boolean = false): Boolean {
        return prefs.getBoolean(key, default)
    }

    fun saveInt(key: String, value: Int) {
        prefs.edit { putInt(key, value) }
    }

    fun getInt(key: String, default: Int = 0): Int {
        return prefs.getInt(key, default)
    }

    fun clear() {
        prefs.edit { clear() }
    }

    private val gson = Gson()

    fun saveIntList(key: String, list: List<Int>) {
        prefs.edit(commit = true) {
            val json = gson.toJson(list)
            putString(key, json)
        }
    }

    fun getIntList(key: String): List<Int> {
        val json = prefs.getString(key, null)
        if (json.isNullOrBlank()) return emptyList()

        return try {
            val type = object : TypeToken<List<Int>>() {}.type
            gson.fromJson<List<Int>>(json, type) ?: emptyList()
        } catch (e: Exception) {
            emptyList()
        }
    }

    companion object {
        const val IS_LOGGED_IN = "isLoggedIn"
        const val EMAIL = "email"
        const val PASSWORD = "password"
        const val NAME = "name"
        const val NICKNAME = "nickname"
        const val PROFILE_IMAGE_URI = "profileImageUri"
        const val FAVOURITE_SONGS = "favouriteSongs"
    }
}