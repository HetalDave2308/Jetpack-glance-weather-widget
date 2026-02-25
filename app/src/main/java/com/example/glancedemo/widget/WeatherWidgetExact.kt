package com.example.glancedemo.widget

import android.content.Context
import android.util.Log
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.datastore.preferences.core.Preferences
import androidx.glance.GlanceId
import androidx.glance.GlanceModifier
import androidx.glance.LocalSize
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.SizeMode
import androidx.glance.appwidget.provideContent
import androidx.glance.currentState
import androidx.glance.layout.Column
import androidx.glance.layout.padding
import androidx.glance.state.PreferencesGlanceStateDefinition
import androidx.glance.text.FontWeight
import androidx.glance.text.Text
import androidx.glance.text.TextStyle
import androidx.glance.unit.ColorProvider
import com.example.glancedemo.WeatherPrefsKeys

class WeatherWidgetExact : GlanceAppWidget() {

    override val stateDefinition = PreferencesGlanceStateDefinition
    override val sizeMode = SizeMode.Exact

    override suspend fun provideGlance(context: Context, id: GlanceId) {
        provideContent {
            val prefs = currentState<Preferences>()
            val city = prefs[WeatherPrefsKeys.City] ?: "City"
            val temp = prefs[WeatherPrefsKeys.Temp] ?: "--"
            val desc = prefs[WeatherPrefsKeys.Desc] ?: "Loading..."
            val size = LocalSize.current

            if (size.width < 170.dp) {
                Text("🌡 $temp°C", style = TextStyle(fontSize = 18.sp, color = ColorProvider(Color.White)))
                Log.d("Widgetsize", "${size.width}")
            } else {
                Column(modifier = GlanceModifier.padding(8.dp)) {
                    Text("🌤 $city", style = TextStyle(fontSize = 20.sp, fontWeight = FontWeight.Bold, color = ColorProvider(Color.White)))
                    Text("Temp: $temp°C", style = TextStyle(fontSize = 18.sp, fontWeight = FontWeight.Medium, color = ColorProvider(Color.White)))
                    Text(desc, style = TextStyle(fontSize = 18.sp, fontWeight = FontWeight.Normal, color = ColorProvider(Color.White)))
                }
            }
        }
    }
}
