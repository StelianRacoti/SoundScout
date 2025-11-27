package com.example.songcatalogueapp.application.receivers

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.widget.Toast

class BatteryChangedReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context?, intent: Intent) {
        if (intent.action == "ACTION_BATTERY_CHANGED") {
            Toast.makeText(
                context,
                "Battery Level Changed",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}