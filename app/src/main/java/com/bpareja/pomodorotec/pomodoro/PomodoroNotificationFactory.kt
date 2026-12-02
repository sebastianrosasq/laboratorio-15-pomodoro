package com.bpareja.pomodorotec.pomodoro

import android.app.Notification
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.graphics.Color
import androidx.core.app.NotificationCompat
import androidx.work.Data
import com.bpareja.pomodorotec.MainActivity
import com.bpareja.pomodorotec.PomodoroReceiver
import com.bpareja.pomodorotec.R

object PomodoroNotificationFactory {
    fun build(context: Context, data: Data): Notification {
        val focus = data.getBoolean("focus", true)
        val paused = data.getBoolean("paused", false)
        val demo = data.getBoolean("demo", false)
        val title = data.getString("title").orEmpty()
        val message = data.getString("message").orEmpty()
        val time = data.getString("time").orEmpty()
        val icon = if (paused) "⏸" else if (focus) "🎯" else "☕"
        val intent = Intent(context, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_REORDER_TO_FRONT or Intent.FLAG_ACTIVITY_SINGLE_TOP
        }
        val openApp = PendingIntent.getActivity(
            context, 0, intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE,
        )
        val details = buildString {
            append(message)
            append("\nTiempo al emitir el aviso: $time.")
            append(if (paused) "\nReanuda cuando estés listo." else "\nPuedes controlar la sesión desde aquí.")
            if (demo) append("\nDemostración: concentración de 20 s y descanso de 12 s.")
        }
        val builder = NotificationCompat.Builder(context, MainActivity.CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_focus_notification)
            .setContentTitle("$icon ${if (demo) "[PRUEBA] " else ""}$title")
            .setContentText(message)
            .setStyle(NotificationCompat.BigTextStyle().bigText(details))
            .setColor(if (focus) Color.rgb(178, 34, 34) else Color.rgb(25, 105, 75))
            .setCategory(NotificationCompat.CATEGORY_EVENT)
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setContentIntent(openApp)
            .setAutoCancel(false)
            .addAction(
                if (paused) R.drawable.ic_resume else R.drawable.baseline_pause_circle_24,
                if (paused) "Reanudar" else "Pausar",
                control(context, if (paused) "RESUME_TIMER" else "PAUSE_TIMER", if (paused) 2 else 1),
            )
            .addAction(R.drawable.ic_stop, "Detener", control(context, "END_TIMER", 4))
        if (!focus) {
            builder.addAction(R.drawable.ic_skip, "Saltar descanso", control(context, "SKIP_BREAK", 3))
        }
        return builder.build()
    }

    private fun control(context: Context, action: String, code: Int): PendingIntent {
        val intent = Intent(context, PomodoroReceiver::class.java).setAction(action)
        return PendingIntent.getBroadcast(
            context, code, intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE,
        )
    }
}
