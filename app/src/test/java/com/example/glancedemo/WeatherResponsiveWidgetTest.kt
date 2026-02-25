package com.example.glancedemo

import androidx.glance.appwidget.testing.unit.runGlanceAppWidgetUnitTest
import androidx.glance.testing.unit.hasTestTag
import androidx.glance.testing.unit.hasText
import com.example.glancedemo.widget.WeatherWidget
import org.junit.Test

class WeatherWidgetTest {
    @Test
    fun statusContent_statusFalse_outputsPending() = runGlanceAppWidgetUnitTest {
        provideComposable { WeatherWidget().WeatherWidgetContent("Pune", "30", "Sunny") }
        onNode(hasTestTag("cityText")).assert(
            hasText("City")
        )
        onNode(hasTestTag("tempText")).assert(
            hasText("30")
        )
        onNode(hasTestTag("description")).assert(
            hasText("Sunny")
        )
    }
}
