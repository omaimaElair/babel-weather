package com.oumaima.babelweather.ui.geocoding

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.oumaima.babelweather.domain.repository.GeocodingRepository
import com.oumaima.babelweather.domain.util.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.transformLatest
import javax.inject.Inject
import kotlin.time.Duration.Companion.milliseconds

@HiltViewModel
class GeocodingViewModel @Inject constructor(private val repository: GeocodingRepository) :
    ViewModel() {

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery


    @OptIn(ExperimentalCoroutinesApi::class)
    val uiState: StateFlow<GeoUiState> =
        _searchQuery.map { it.trim() }.distinctUntilChanged().transformLatest { query ->
            if (query.length >= 3) {
                delay(300.milliseconds)
                when (val response = repository.searchForCity(query)) {
                    Resource.Error -> emit(GeoUiState.Error)
                    is Resource.Success -> emit(GeoUiState.Success(response.data))
                }
            } else {
                emit(GeoUiState.Idle)
            }
        }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), GeoUiState.Idle)

    fun queryChanged(query: String) {
        _searchQuery.value = query
    }
}