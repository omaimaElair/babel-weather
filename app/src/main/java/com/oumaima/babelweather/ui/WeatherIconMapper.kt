package com.oumaima.babelweather.ui

import com.oumaima.babelweather.R
import com.oumaima.babelweather.domain.model.WeatherState

fun WeatherState.toIconRes(): Int? =
    when (this) {
        WeatherState.CLEAR -> R.drawable.ic_weather_clear
        WeatherState.CLOUDY -> R.drawable.ic_weather_cloudy
        WeatherState.FOG -> R.drawable.ic_weather_fog
        WeatherState.RAIN -> R.drawable.ic_weather_rain
        WeatherState.SNOW -> R.drawable.ic_weather_snow
        WeatherState.THUNDERSTORM -> R.drawable.ic_weather_thunderstorms
        WeatherState.UNKNOWN -> null
    }