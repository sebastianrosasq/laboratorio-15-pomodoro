package com.bpareja.pomodorotec.pomodoro

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat
import androidx.work.Worker
import androidx.work.WorkerParameters
import androidx.work.workDataOf
import com.bpareja.pomodorotec.MainActivity
import com.bpareja.pomodorotec.R

class PomodoroNotificationWorker(context: Context, params: WorkerParameters) :
    Worker(context, params) {

    override fun doWork(): Result {
        val context = applicationContext
        val generation = context.getSharedPreferences("notification_state", Context.MODE_PRIVATE)
            .getInt("generation", 0)
        if (inputData.getInt("generation", 0) != generation || isStopped) {
            return Result.success()
        }
        if (Build.VERSION.SDK_INT >= 33 && ContextCompat.checkSelfPermission(
                context, Manifest.permission.POST_NOTIFICATIONS
            ) != PackageManager.PERMISSION_GRANTED
        ) return Result.success(workDataOf("posted" to false))

        createChannel(context)
        val intent = Intent(context, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_REORDER_TO_FRONT or Intent.FLAG_ACTIVITY_SINGLE_TOP
        }
        val openApp = PendingIntent.getActivity(
            context, 0, intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE,
        )
        val notification = NotificationCompat.Builder(context, MainActivity.CHANNEL_ID)
            .setSmallIcon(R.drawable.baseline_center_focus_strong_24)
            .setContentTitle(inputData.getString("title"))
            .setContentText(inputData.getString("message"))
            .setContentIntent(openApp)
            .setAutoCancel(true)
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .build()
        NotificationManagerCompat.from(context).notify(MainActivity.NOTIFICATION_ID, notification)
        return Result.success(workDataOf("posted" to true))
    }

    companion object {
        const val WORK_NAME = "pomodoro-notification"

        fun createChannel(context: Context) {
            val channel = NotificationChannel(
                MainActivity.CHANNEL_ID, "Sesiones Pomodoro", NotificationManager.IMPORTANCE_HIGH,
            ).apply { description = "Inicio y cambios de fase del temporizador" }
            context.getSystemService(NotificationManager::class.java)
                .createNotificationChannel(channel)
        }
    }
}
