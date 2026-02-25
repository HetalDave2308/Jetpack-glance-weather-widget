package com.example.glancedemo

import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey

object WeatherPrefsKeys {
    val City = stringPreferencesKey("city")
    val Temp = stringPreferencesKey("temp")
    val Desc = stringPreferencesKey("desc")
    val dataLoaded = booleanPreferencesKey("isDataLoaded")
    val WeatherIcon = stringPreferencesKey("weatherIcon")
}