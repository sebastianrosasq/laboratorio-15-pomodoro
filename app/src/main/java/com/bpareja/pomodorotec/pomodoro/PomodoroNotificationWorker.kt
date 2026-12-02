package com.bpareja.pomodorotec.pomodoro

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat
import androidx.work.Worker
import androidx.work.WorkerParameters
import androidx.work.workDataOf
import com.bpareja.pomodorotec.MainActivity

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
        val notification = PomodoroNotificationFactory.build(context, inputData)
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
