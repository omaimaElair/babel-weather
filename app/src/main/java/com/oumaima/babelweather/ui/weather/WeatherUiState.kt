package com.oumaima.babelweather.ui.weather

import com.oumaima.babelweather.domain.model.Weather

sealed interface WeatherUiState {
    object Idle : WeatherUiState
    object Loading : WeatherUiState
    data class Success(val weather: Weather) : WeatherUiState
    object Error : WeatherUiState
}