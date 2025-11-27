package com.example.songcatalogueapp.infra.local

import android.content.Context
import android.content.SharedPreferences
import androidx.core.content.edit
import javax.inject.Inject

class SharedPreferencesHelper @Inject constructor(context: Context) {

    private val prefsFile = "MyPreferences"

    private val prefs: SharedPreferences =
        context.getSharedPreferences(prefsFile, Context.MODE_PRIVATE)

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

    companion object {
        const val IS_LOGGED_IN = "isLoggedIn"
        const val EMAIL = "email"
        const val PASSWORD = "password"
    }
}