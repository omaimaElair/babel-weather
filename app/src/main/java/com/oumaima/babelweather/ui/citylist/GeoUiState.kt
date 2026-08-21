package com.oumaima.babelweather.ui.citylist

import com.oumaima.babelweather.domain.model.City

sealed interface GeoUiState {
    object Idle : GeoUiState
    object Loading : GeoUiState
    data class Success(val cities: List<City>) : GeoUiState
    object Error : GeoUiState
}