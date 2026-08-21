package com.oumaima.babelweather.data.mapper

import com.oumaima.babelweather.data.local.entity.CityEntity
import com.oumaima.babelweather.domain.model.City

fun CityEntity.toCity(): City {
    return City(
        id = id,
        name = name,
        latitude = latitude,
        longitude = longitude,
        country = country,
        countryCode = countryCode,
        admin = admin
    )
}

fun City.toCityEntity(): CityEntity {
    return CityEntity(
        id = id,
        name = name,
        latitude = latitude,
        longitude = longitude,
        country = country,
        countryCode = countryCode,
        admin = admin
    )
}