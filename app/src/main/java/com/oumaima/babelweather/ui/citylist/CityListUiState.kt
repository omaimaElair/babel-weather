package com.oumaima.babelweather.ui.citylist

import com.oumaima.babelweather.domain.model.CityForecast

sealed interface CityListUiState {
    object Loading : CityListUiState
    data class Success(val cities: List<CityForecast>, val isRefreshing: Boolean=false) : CityListUiState
    object Error : CityListUiState
}