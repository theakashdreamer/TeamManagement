package com.skysoftsolutions.teammanagementsystem.utility
import android.app.Application
import android.util.Log
import android.app.NotificationChannel
import android.app.NotificationManager
import android.os.Build

class App : Application() {

    companion object {
        private val TAG = App::class.java.simpleName
        const val CHANNEL_ID = "Channel_ID1"
        const val CHANNEL_NAME = "Notification"
        const val CHANNEL_DESCRIPTION = "this channel for notification notification "
    }

    override fun onCreate() {
        super.onCreate()
        createNotificationChannel()
   //     NetworkMonitor.getInstance().init(this)

    }

    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                CHANNEL_ID,
                CHANNEL_NAME,
                NotificationManager.IMPORTANCE_DEFAULT
            ).apply {
                description = CHANNEL_DESCRIPTION
            }

            // Register the channel with the system
            val manager = getSystemService(NotificationManager::class.java)
            if (manager != null) {
                manager.createNotificationChannel(channel)
                Log.d(TAG, "Notification channel created: $CHANNEL_NAME")
            } else {
                Log.e(TAG, "Notification Manager is null")
            }
        }
    }


}

