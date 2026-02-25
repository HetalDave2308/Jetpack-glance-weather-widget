package com.example.glancedemo.widget

import android.content.Context
import android.util.Log
import androidx.glance.appwidget.GlanceAppWidgetManager
import androidx.glance.appwidget.state.updateAppWidgetState
import androidx.glance.state.PreferencesGlanceStateDefinition
import androidx.work.CoroutineWorker
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.WorkerParameters
import com.example.glancedemo.WeatherPrefsKeys
import com.example.glancedemo.service.RetrofitClient

class RefreshWeatherWorker(context: Context, params: WorkerParameters) : CoroutineWorker(context, params) {

    override suspend fun doWork(): Result {
        val glanceId = GlanceAppWidgetManager(context = applicationContext).getGlanceIds(WeatherWidget::class.java).firstOrNull()
            ?: return Result.failure()

        val response = RetrofitClient.weatherService.getCurrentWeather("Pune", "333def334e1cb18e65a09dc08a161487")

        Log.d("GlanceWidget", "Response: $response")

        updateAppWidgetState(applicationContext, PreferencesGlanceStateDefinition, glanceId) { prefs ->
            prefs.toMutablePreferences().apply {
                this[WeatherPrefsKeys.City] = response.name
                this[WeatherPrefsKeys.Temp] = response.main.temp.toInt().toString()
                this[WeatherPrefsKeys.Desc] = response.weather.firstOrNull()?.description ?: ""
                this[WeatherPrefsKeys.dataLoaded] = true
            }
        }

        WeatherWidget().update(applicationContext,glanceId)
        return Result.success()
    }

    companion object {
        fun enqueue(context: Context) {
            val work = OneTimeWorkRequestBuilder<RefreshWeatherWorker>().build()
            WorkManager.getInstance(context).enqueue(work)
        }
    }
}
