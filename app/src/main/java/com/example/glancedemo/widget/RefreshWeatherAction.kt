package com.example.glancedemo.widget

import android.content.Context
import androidx.glance.GlanceId
import androidx.glance.action.ActionParameters
import androidx.glance.appwidget.action.ActionCallback
import androidx.glance.appwidget.state.updateAppWidgetState
import androidx.glance.state.PreferencesGlanceStateDefinition
import com.example.glancedemo.WeatherPrefsKeys
import com.example.glancedemo.data.WeatherResponse
import com.example.glancedemo.service.RetrofitClient

class RefreshWeatherAction : ActionCallback {
    override suspend fun onAction(
        context: Context,
        glanceId: GlanceId,
        parameters: ActionParameters
    ) {
        try {
            val response = getWeatherData()
            // Store the data using Preferences
            updateAppWidgetState(
                context,
                PreferencesGlanceStateDefinition,
                glanceId
            ) { prefs ->
                prefs.toMutablePreferences().apply {
                    this[WeatherPrefsKeys.City] = response.name
                    this[WeatherPrefsKeys.Temp] = response.main.temp.toString()
                    this[WeatherPrefsKeys.Desc] =
                        response.weather.firstOrNull()?.description ?: "N/A"
                    this[WeatherPrefsKeys.dataLoaded] = true
                }
            }

            // 🔄 Trigger UI refresh
            WeatherWidget().update(context, glanceId)

        } catch (e: Exception) {
            e.printStackTrace()

            // (Optional) Handle error by updating description
            updateAppWidgetState(context, PreferencesGlanceStateDefinition, glanceId) { prefs ->
                prefs.toMutablePreferences().apply {
                    this[WeatherPrefsKeys.Desc] = "Error fetching weather"
                }
            }

            WeatherWidget().update(context, glanceId)
        }
    }

    private suspend fun getWeatherData(): WeatherResponse {
        val city = "Pune"
        val apiKey = "333def334e1cb18e65a09dc08a161487"

//      https://api.openweathermap.org/data/2.5/weather?q=Pune&appid=333def334e1cb18e65a09dc08a161487&units=metric
       return RetrofitClient.weatherService.getCurrentWeather(city, apiKey)
    }
}
