package com.bpareja.pomodorotec.pomodoro

import android.app.Application
import android.appwidget.AppWidgetManager
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.os.CountDownTimer
import androidx.core.app.NotificationManagerCompat
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.work.ExistingWorkPolicy
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.workDataOf
import com.bpareja.pomodorotec.BuildConfig
import com.bpareja.pomodorotec.MainActivity
import com.bpareja.pomodorotec.PomodoroWidgetProvider
import com.bpareja.pomodorotec.utils.DataSyncManager
import java.util.Locale

enum class Phase { FOCUS, BREAK }

class PomodoroViewModel(application: Application) : AndroidViewModel(application) {
    companion object {
        internal var instance: PomodoroViewModel? = null
        fun skipBreak() { instance?.startFocusSession() }
    }

    init { instance = this }

    private val context = application.applicationContext
    private val _timeLeft = MutableLiveData("25:00")
    val timeLeft: LiveData<String> = _timeLeft
    private val _isRunning = MutableLiveData(false)
    val isRunning: LiveData<Boolean> = _isRunning
    private val _currentPhase = MutableLiveData(Phase.FOCUS)
    val currentPhase: LiveData<Phase> = _currentPhase
    private val _isSkipBreakButtonVisible = MutableLiveData(false)
    val isSkipBreakButtonVisible: LiveData<Boolean> = _isSkipBreakButtonVisible
    private val _progress = MutableLiveData(0f)
    val progress: LiveData<Float> = _progress
    private val _demoMode = MutableLiveData(false)
    val demoMode: LiveData<Boolean> = _demoMode

    private val focusDuration: Long
        get() = if (_demoMode.value == true) 20_000L else 25 * 60 * 1000L
    private val breakDuration: Long
        get() = if (_demoMode.value == true) 12_000L else 5 * 60 * 1000L
    private var timer: CountDownTimer? = null
    private var remaining = focusDuration
    private var duration = remaining

    fun setDemoMode(enabled: Boolean) {
        if (!BuildConfig.DEBUG || _isRunning.value == true) return
        _demoMode.value = enabled
        resetTimer()
    }

    fun startFocusSession() {
        val completedBreak = _currentPhase.value == Phase.BREAK
        preparePhase(Phase.FOCUS, focusDuration)
        startTimer()
        showNotification(
            if (completedBreak) "Descanso terminado" else "Inicio de concentración",
            if (completedBreak) "El descanso terminó. Comienza una nueva sesión."
            else "La sesión de concentración ha comenzado.",
        )
    }

    private fun startBreakSession() {
        preparePhase(Phase.BREAK, breakDuration)
        startTimer()
        showNotification("Concentración terminada", "Terminaste la concentración. Empieza el descanso.")
    }

    private fun preparePhase(phase: Phase, millis: Long) {
        timer?.cancel()
        _currentPhase.value = phase
        remaining = millis
        duration = millis
        _timeLeft.value = formatTime(millis)
        _progress.value = 0f
        _isSkipBreakButtonVisible.value = phase == Phase.BREAK
    }

    fun startTimer() {
        timer?.cancel()
        _isRunning.value = true
        timer = object : CountDownTimer(remaining, 1000L) {
            override fun onTick(millisUntilFinished: Long) {
                remaining = millisUntilFinished
                _timeLeft.value = formatTime(remaining)
                _progress.value = (1f - remaining.toFloat() / duration).coerceIn(0f, 1f)
                updateWidgetData()
            }

            override fun onFinish() {
                _isRunning.value = false
                _progress.value = 1f
                if (_currentPhase.value == Phase.FOCUS) startBreakSession()
                else startFocusSession()
            }
        }.start()
    }

    fun pauseTimer() {
        if (_isRunning.value != true) return
        timer?.cancel()
        _isRunning.value = false
        updateWidgetData()
        showNotification("Sesión en pausa", "Puedes reanudar cuando estés listo.", paused = true)
    }

    fun resumeTimer() {
        if (_isRunning.value == true) return
        startTimer()
        showNotification("Sesión reanudada", "Continúa desde el tiempo que quedaba.")
    }

    fun resetTimer() {
        preparePhase(Phase.FOCUS, focusDuration)
        _isRunning.value = false
        val preferences = context.getSharedPreferences("notification_state", Context.MODE_PRIVATE)
        preferences.edit().putInt("generation", preferences.getInt("generation", 0) + 1).apply()
        WorkManager.getInstance(context).cancelUniqueWork(PomodoroNotificationWorker.WORK_NAME)
        NotificationManagerCompat.from(context).cancel(MainActivity.NOTIFICATION_ID)
        updateWidgetData()
    }

    fun updateDurations(sessionDuration: Int, breakDuration: Int) {
        DataSyncManager.sendPomodoroData(context, sessionDuration, breakDuration)
    }

    fun updateTimerData() { updateDurations(25, 5) }

    private fun formatTime(millis: Long): String {
        val seconds = (millis + 999) / 1000
        return String.format(Locale.ROOT, "%02d:%02d", seconds / 60, seconds % 60)
    }

    private fun updateWidgetData() {
        context.getSharedPreferences("pomodoro_prefs", Context.MODE_PRIVATE).edit()
            .putString("phase", if (_currentPhase.value == Phase.FOCUS) "Concentración" else "Descanso")
            .putString("timeLeft", _timeLeft.value)
            .putInt("progress", ((_progress.value ?: 0f) * 100).toInt()).apply()
        val ids = AppWidgetManager.getInstance(context)
            .getAppWidgetIds(ComponentName(context, PomodoroWidgetProvider::class.java))
        if (ids.isEmpty()) return
        context.sendBroadcast(Intent(context, PomodoroWidgetProvider::class.java).apply {
            action = AppWidgetManager.ACTION_APPWIDGET_UPDATE
            putExtra(AppWidgetManager.EXTRA_APPWIDGET_IDS, ids)
        })
    }

    // CountDownTimer controla los intervalos; WorkManager entrega cada aviso.
    private fun showNotification(title: String, message: String, paused: Boolean = false) {
        val generation = context.getSharedPreferences("notification_state", Context.MODE_PRIVATE)
            .getInt("generation", 0)
        val work = OneTimeWorkRequestBuilder<PomodoroNotificationWorker>()
            .setInputData(workDataOf(
                "title" to title, "message" to message,
                "focus" to (_currentPhase.value == Phase.FOCUS),
                "paused" to paused, "time" to _timeLeft.value,
                "demo" to (_demoMode.value == true), "generation" to generation,
            )).build()
        WorkManager.getInstance(context).enqueueUniqueWork(
            PomodoroNotificationWorker.WORK_NAME, ExistingWorkPolicy.REPLACE, work,
        )
    }

    override fun onCleared() {
        timer?.cancel()
        if (instance === this) instance = null
        super.onCleared()
    }
}
