package com.oumaima.babelweather.data.mapper


import com.oumaima.babelweather.data.remote.dto.SearchResponse
import com.oumaima.babelweather.domain.model.City


fun SearchResponse.toCities(): List<City> {
    return results.map {
        City(
            id = it.id,
            name = it.name,
            latitude = it.latitude,
            longitude = it.longitude,
            country = it.country,
            countryCode = it.countryCode,
            admin = it.admin
        )
    }
}
