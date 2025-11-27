package com.example.songcatalogueapp.application.services

import android.app.NotificationManager
import android.app.Service
import android.content.Context
import android.content.Intent
import android.os.Handler
import android.os.IBinder
import android.os.Looper
import android.util.Log
import androidx.core.app.NotificationCompat
import com.example.songcatalogueapp.R

class UserInactivityService : Service() {

    private val CHANNEL_ID = "user_inactivity_channel"
    private val handler = Handler(Looper.getMainLooper())
    private val inactivityRunnable = Runnable {
        showInactivityNotification()
        stopSelf()
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        Log.i("Service Log", "User Inactivity Service Started")
        //start the 30 seconds timer
        handler.postDelayed(inactivityRunnable, 30000)
        return START_STICKY
    }

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onDestroy() {
        // stop the timer
        handler.removeCallbacks(inactivityRunnable)
        super.onDestroy()
    }

    private fun showInactivityNotification() {

        val notif = NotificationCompat.Builder(this, CHANNEL_ID)
            .setContentTitle("Inactivity Detected")
            .setContentText("User inactive for 30 seconds")
            .setSmallIcon(R.drawable.home)
            .build()

        val manager = getSystemService(NOTIFICATION_SERVICE) as NotificationManager
        manager.notify(101, notif)

        Log.i("Service Log", "Inactivity Notification Shown")
    }

}
