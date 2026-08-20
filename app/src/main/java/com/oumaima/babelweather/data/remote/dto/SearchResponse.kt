package com.oumaima.babelweather.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class SearchResponse(
    val results: List<CityDto> = emptyList()
)

@Serializable
data class CityDto(
    val id: Int,
    val name: String,
    val latitude: Double,
    val longitude: Double,
    val country: String,
    @SerialName("country_code")
    val countryCode: String,
    @SerialName("admin1")
    val admin: String?

)
