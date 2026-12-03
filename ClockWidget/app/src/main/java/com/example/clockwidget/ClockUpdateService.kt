package com.example.clockwidget

import android.app.Service
import android.content.Intent
import android.os.Handler
import android.os.IBinder
import android.os.Looper

class ClockUpdateService : Service() {

    private val handler = Handler(Looper.getMainLooper())
    private val updateRunnable = Runnable { updateAndReschedule() }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        scheduleNextUpdate()
        return START_STICKY
    }

    private fun scheduleNextUpdate() {
        val now = System.currentTimeMillis()
        val nextMinute = ((now / 60000) + 1) * 60000
        val delay = nextMinute - now
        handler.postDelayed(updateRunnable, delay)
    }

    private fun updateAndReschedule() {
        ClockWidgetProvider.updateAllWidgets(this)
        scheduleNextUpdate()
    }

    override fun onDestroy() {
        super.onDestroy()
        handler.removeCallbacks(updateRunnable)
    }

    override fun onBind(intent: Intent?): IBinder? = null
}