package com.example.glancedemo.widget

import android.content.Context
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.datastore.preferences.core.Preferences
import androidx.glance.GlanceId
import androidx.glance.GlanceModifier
import androidx.glance.Image
import androidx.glance.ImageProvider
import androidx.glance.action.clickable
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.SizeMode
import androidx.glance.appwidget.action.actionRunCallback
import androidx.glance.appwidget.provideContent
import androidx.glance.currentState
import androidx.glance.layout.Alignment
import androidx.glance.layout.Column
import androidx.glance.layout.fillMaxSize
import androidx.glance.layout.padding
import androidx.glance.layout.size
import androidx.glance.semantics.semantics
import androidx.glance.semantics.testTag
import androidx.glance.text.FontWeight
import androidx.glance.text.Text
import androidx.glance.text.TextStyle
import androidx.glance.unit.ColorProvider
import com.example.glancedemo.R
import com.example.glancedemo.WeatherPrefsKeys
import java.util.Locale

class WeatherWidget : GlanceAppWidget() {

    override val sizeMode = SizeMode.Single

    override suspend fun provideGlance(context: Context, id: GlanceId) {
        provideContent {
            val prefs = currentState<Preferences>()
            val isLoaded = prefs[WeatherPrefsKeys.dataLoaded] ?: false

            // Trigger refresh action only if data is not loaded
            if (!isLoaded) {
                actionRunCallback<RefreshWeatherAction>()
            } else {
                val city = prefs[WeatherPrefsKeys.City] ?: "Pune"
                val temp = prefs[WeatherPrefsKeys.Temp] ?: "--"
                val desc = prefs[WeatherPrefsKeys.Desc] ?: "Loading..."
                WeatherWidgetContent(city, temp, desc)
            }
        }
    }

    @Composable
    fun WeatherWidgetContent(city: String, temp: String, desc: String) {
        Column(
            modifier = GlanceModifier.padding(16.dp).fillMaxSize(),
            verticalAlignment = Alignment.Vertical.CenterVertically,
            horizontalAlignment = Alignment.Horizontal.CenterHorizontally
        ) {
            Text(
                "City $city",
                modifier = GlanceModifier
                    .semantics { testTag = "cityText" },
                style = TextStyle(fontSize = 18.sp, color = ColorProvider(Color.White))
            )
            Text(
                "$temp°C",
                modifier = GlanceModifier
                    .semantics { testTag = "tempText" },
                style = TextStyle(
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = ColorProvider(Color.White)
                )
            )
            Text(
                desc.replaceFirstChar { if (it.isLowerCase()) it.titlecase(Locale.ROOT) else it.toString() },
                modifier = GlanceModifier
                    .semantics { testTag = "description" },
                style = TextStyle(fontSize = 16.sp, color = ColorProvider(Color.White))
            )
            Image(
                modifier = GlanceModifier.size(32.dp).padding(6.dp)
                    .clickable(onClick = actionRunCallback<RefreshWeatherAction>()),
                provider = ImageProvider(resId = R.drawable.ic_refresh),
                contentDescription = "Refresh icon",
            )
        }
    }
}
