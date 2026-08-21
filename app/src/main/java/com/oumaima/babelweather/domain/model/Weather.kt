package com.oumaima.babelweather.domain.model

import java.time.LocalDate

data class Weather(
    val temperature: Double,
    val state: WeatherState,
    val humidity: Double,
    val windSpeed: Double,
    val pressure: Double,
    val dailyWeather: List<DailyWeather>

)

data class DailyWeather(
    val date: LocalDate,
    val state: WeatherState,
    val temperatureMin: Double,
    val temperatureMax: Double
)

enum class WeatherState {
    CLEAR,
    CLOUDY,
    FOG,
    RAIN,
    SNOW,
    THUNDERSTORM,
    UNKNOWN
}