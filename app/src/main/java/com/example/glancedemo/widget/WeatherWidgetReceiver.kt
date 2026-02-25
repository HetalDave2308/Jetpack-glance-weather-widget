package com.example.glancedemo.widget

import android.content.Context
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.GlanceAppWidgetReceiver
import androidx.glance.appwidget.SizeMode

class WeatherWidgetReceiver : GlanceAppWidgetReceiver() {
    override val glanceAppWidget: GlanceAppWidget = WeatherWidgetResponsive()

    override fun onEnabled(context: Context) {
        super.onEnabled(context)
        // Trigger WorkManager or initiate a one-time data fetch
        RefreshWeatherWorker.enqueue(context)
    }
}