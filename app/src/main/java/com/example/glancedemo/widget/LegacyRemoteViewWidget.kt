package com.example.glancedemo.widget

import android.content.Context
import android.widget.RemoteViews
import androidx.glance.GlanceId
import androidx.glance.GlanceModifier
import androidx.glance.LocalContext
import androidx.glance.appwidget.AndroidRemoteViews
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.GlanceAppWidgetReceiver
import androidx.glance.appwidget.provideContent
import com.example.glancedemo.R

class LegacyRemoteViewWidget : GlanceAppWidget() {

    override suspend fun provideGlance(context: Context, id: GlanceId) {
        provideContent {
            val appContext = LocalContext.current

            // Option 1
            AndroidRemoteViews(
                modifier = GlanceModifier,
                remoteViews = RemoteViews(context.packageName, R.layout.widget_legacy)
            )

            // Option 2
            val rv = RemoteViews(context.packageName, R.layout.widget_legacy).apply {
                setTextViewText(R.id.weatherTemp, "30°C")
            }

            AndroidRemoteViews(remoteViews = rv)
        }
    }
}

class LegacyRemoteViewWidgetReceiver : GlanceAppWidgetReceiver() {
    override val glanceAppWidget: GlanceAppWidget = LegacyRemoteViewWidget()
}
