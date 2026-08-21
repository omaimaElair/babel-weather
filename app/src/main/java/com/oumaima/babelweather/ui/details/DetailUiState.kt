package com.oumaima.babelweather.ui.details

import com.oumaima.babelweather.domain.model.City
import com.oumaima.babelweather.domain.model.Weather

sealed interface DetailUiState {
    data class Success(val city: City, val weather: Weather) : DetailUiState
    object Loading : DetailUiState
    object Error : DetailUiState
}