package com.example.glancedemo.widget

import android.content.Context
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.datastore.preferences.core.Preferences
import androidx.glance.Button
import androidx.glance.GlanceId
import androidx.glance.GlanceModifier
import androidx.glance.LocalSize
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.SizeMode
import androidx.glance.appwidget.action.actionRunCallback
import androidx.glance.appwidget.provideContent
import androidx.glance.background
import androidx.glance.currentState
import androidx.glance.layout.Alignment
import androidx.glance.layout.Box
import androidx.glance.layout.Column
import androidx.glance.layout.Spacer
import androidx.glance.layout.fillMaxSize
import androidx.glance.layout.height
import androidx.glance.layout.padding
import androidx.glance.state.PreferencesGlanceStateDefinition
import androidx.glance.text.FontWeight
import androidx.glance.text.Text
import androidx.glance.text.TextStyle
import androidx.glance.unit.ColorProvider
import com.example.glancedemo.WeatherPrefsKeys

class WeatherWidgetResponsive : GlanceAppWidget() {

    override val stateDefinition = PreferencesGlanceStateDefinition

    override val sizeMode = SizeMode.Responsive(
        setOf(
            DpSize(120.dp, 60.dp),     // Small (2x1)
            DpSize(240.dp, 120.dp),    // Medium (4x2)
            DpSize(240.dp, 240.dp)     // Large (4x4)
        )
    )

    override suspend fun provideGlance(context: Context, id: GlanceId) {
        provideContent {
            val prefs = currentState<Preferences>()
            val city = prefs[WeatherPrefsKeys.City] ?: "City"
            val temp = prefs[WeatherPrefsKeys.Temp] ?: "--"
            val desc = prefs[WeatherPrefsKeys.Desc] ?: "Loading..."
            val icon = prefs[WeatherPrefsKeys.WeatherIcon] ?: "☁"

            when (LocalSize.current) {
                DpSize(120.dp, 60.dp) -> SmallLayout(temp)
                DpSize(240.dp, 120.dp) -> MediumLayout(city, temp, icon)
                DpSize(240.dp, 240.dp) -> LargeLayout(city, temp, desc, icon)
                else -> SmallLayout(temp) // fallback
            }
        }
    }

    @Composable
    private fun SmallLayout(temp: String) {
        Box(modifier = GlanceModifier.fillMaxSize().background(Color(0xFFBBDEFB))) {
            Text(
                text = "🌡 $temp°C",
                style = TextStyle(fontSize = 16.sp, fontWeight = FontWeight.Medium, color = ColorProvider(Color.White)),
                modifier = GlanceModifier.padding(12.dp)
            )
        }
    }

    @Composable
    private fun MediumLayout(city: String, temp: String, icon: String) {
        Column(
            modifier = GlanceModifier
                .fillMaxSize()
                .background(Color(0xFF90CAF9))
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("📍 $city", style = TextStyle(fontSize = 16.sp, fontWeight = FontWeight.Bold, color = ColorProvider(Color.White)))
            Text("🌡 $temp°C", style = TextStyle(fontSize = 14.sp, color = ColorProvider(Color.White)))
            Text("🌤 $icon", style = TextStyle(fontSize = 14.sp, color = ColorProvider(Color.White)))
        }
    }

    @Composable
    private fun LargeLayout(city: String, temp: String, desc: String, icon: String) {
        Column(
            modifier = GlanceModifier
                .fillMaxSize()
                .background(Color(0xFF64B5F6))
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("📍 $city", style = TextStyle(fontSize = 18.sp, fontWeight = FontWeight.Bold, color = ColorProvider(Color.White)))
            Text("🌡 Temperature: $temp°C", style = TextStyle(fontSize = 16.sp, color = ColorProvider(Color.White)))
            Text("🌤 $desc", style = TextStyle(fontSize = 14.sp, color = ColorProvider(Color.White)))
            Spacer(modifier = GlanceModifier.height(8.dp))
            Button(
                text = "Refresh",
                onClick = actionRunCallback<RefreshWeatherAction>()
            )
        }
    }
}
