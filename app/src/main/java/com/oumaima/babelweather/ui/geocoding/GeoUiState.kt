package com.oumaima.babelweather.ui.geocoding

import com.oumaima.babelweather.domain.model.City
import com.oumaima.babelweather.domain.model.Weather

sealed interface GeoUiState {
    object Idle : GeoUiState
    object Loading : GeoUiState
    data class Success(val cities: List<City>) : GeoUiState
    object Error : GeoUiState
}