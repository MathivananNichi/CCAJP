package com.example.ccajc.ui.di

import android.Manifest
//noinspection SuspiciousImport
import android.R

import android.util.Log
import androidx.annotation.RequiresPermission
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage

class MyFirebaseMessagingService : FirebaseMessagingService() {

    override fun onNewToken(token: String) {
        super.onNewToken(token)

        Log.e("New FCM Token:", token)

        // Update backend server
    }

    @RequiresPermission(Manifest.permission.POST_NOTIFICATIONS)
    override fun onMessageReceived(remoteMessage: RemoteMessage) {
        super.onMessageReceived(remoteMessage)

        Log.d("FCM Message:", "${remoteMessage.data}")
        showNotification(
            remoteMessage.data["title"] ?: "wwww",
            remoteMessage.data["message"] ?: "errrrr"
        )
    }

    @RequiresPermission(Manifest.permission.POST_NOTIFICATIONS)
    private fun showNotification(
        title: String,
        message: String
    ) {
        val builder = NotificationCompat.Builder(
            this,
            "my_channel_id"
        )
            .setSmallIcon(R.drawable.ic_notification_overlay)
            .setContentTitle(title)
            .setContentText(message)
            .setPriority(NotificationCompat.PRIORITY_HIGH)

        NotificationManagerCompat.from(this)
            .notify(1001, builder.build())
    }
}
