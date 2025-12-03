package com.example.songcatalogueapp.application.receivers

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.util.Log
import androidx.core.app.NotificationCompat
import com.example.songcatalogueapp.R
import com.example.songcatalogueapp.ui.view.SplashScreenActivity

class TravelAppReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context?, intent: Intent?) {
        if (intent?.action == "com.inesengel.travelapp.ACTION_SHOW_ENTITIES") {
            Log.i("Broadcast Log", "Received from Travel App")
            showInactivityNotification(context)
        }
    }

    private fun showInactivityNotification(context: Context?) {
        val notificationManager =
            (context?.getSystemService(Context.NOTIFICATION_SERVICE) ?: null) as NotificationManager

        val channel = NotificationChannel(
            CHANNEL_ID,
            CHANNEL_NAME,
            NotificationManager.IMPORTANCE_LOW
        )
        notificationManager.createNotificationChannel(channel)
        val intent: Intent = Intent(
            context,
            SplashScreenActivity::class.java
        ).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK
        }

        val pendingIntent: PendingIntent = PendingIntent.getActivity(
            context, 0, intent, PendingIntent.FLAG_IMMUTABLE
        )

        val builder = context?.let {
            NotificationCompat.Builder(it, CHANNEL_ID)
                .setSmallIcon(R.drawable.home)
                .setContentTitle(context.getString(R.string.broadcast_notification_title))
                .setContentText(context.getString(R.string.broadcast_notification_content))
                .setPriority(NotificationCompat.PRIORITY_HIGH)
                .setContentIntent(pendingIntent)
                .setAutoCancel(true)
        }


        notificationManager.notify(1001, builder?.build())
    }

    companion object {
        val CHANNEL_ID: String = "external_channel_id"
        val CHANNEL_NAME: String = "External Channel"
    }

}