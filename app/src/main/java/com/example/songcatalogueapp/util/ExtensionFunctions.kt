package com.example.songcatalogueapp.util

import android.app.Activity
import android.content.Intent
import androidx.fragment.app.Fragment

fun Activity.navigateTo(destination: Class<*>, finish: Boolean = true) {

    val intent = Intent(this, destination)
    //intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
    startActivity(intent)
    if (finish) {
        this.finish()
    }
}

fun Fragment.navigateTo(destination: Class<*>, finish: Boolean = true) {

    val intent = Intent(requireContext(), destination)
    //intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
    startActivity(intent)
}

fun formatFollowers(count: Int): String {
    return when {
        count >= 1_000_000_000 -> String.format("%.1fB", count / 1_000_000_000.0)
        count >= 1_000_000 -> String.format("%.1fM", count / 1_000_000.0)
        count >= 1_000 -> String.format("%.1fK", count / 1_000.0)
        else -> count.toString()
    }
}