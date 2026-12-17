package com.example.sharebite

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.widget.Button
import android.widget.RemoteViews
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat
import com.example.campus.R

class Notifications2 : AppCompatActivity() {

    private val channelId = "assignment_channel"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_notifications2)

        createNotificationChannel()

        val btnNotify = findViewById<Button>(R.id.btnNotify)

        if (Build.VERSION.SDK_INT >= 33) {
            requestPermissions(
                arrayOf(Manifest.permission.POST_NOTIFICATIONS),
                101
            )
        }

        btnNotify.setOnClickListener {
            showNotification()
        }
    }

    private fun createNotificationChannel() {

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {

            val channel = NotificationChannel(
                channelId,
                "Assignment Notifications",
                NotificationManager.IMPORTANCE_HIGH
            )

            channel.description =
                "Notifications about student assignments"

            val manager = getSystemService(
                NOTIFICATION_SERVICE
            ) as NotificationManager

            manager.createNotificationChannel(channel)
        }
    }

    private fun showNotification() {

        if (Build.VERSION.SDK_INT >= 33 &&
            ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.POST_NOTIFICATIONS
            ) != PackageManager.PERMISSION_GRANTED
        ) {
            return
        }

        val customLayout = RemoteViews(packageName, R.layout.notification_custom)
        customLayout.setImageViewResource(R.id.imgNotificationLogo, R.drawable.food_logo)
        customLayout.setTextViewText(R.id.tvNotificationTitle, "food Reminder")
        customLayout.setTextViewText(R.id.tvNotificationText, "Your food is pending. Submit it today!")

        val notification =
            NotificationCompat.Builder(this, channelId)
                .setSmallIcon(R.mipmap.ic_launcher)
                .setCustomContentView(customLayout)
                .setStyle(NotificationCompat.DecoratedCustomViewStyle())
                .setPriority(NotificationCompat.PRIORITY_HIGH)
                .setAutoCancel(true)
                .build()

        NotificationManagerCompat.from(this)
            .notify(101, notification)
    }
}