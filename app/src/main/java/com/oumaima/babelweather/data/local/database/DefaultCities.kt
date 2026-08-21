package com.oumaima.babelweather.data.local.database

import com.oumaima.babelweather.data.local.entity.CityEntity

object DefaultCities {
    val list = listOf(
        CityEntity(
            id = 2553604,
            name = "Casablanca",
            latitude = 33.5731,
            longitude = -7.5898,
            country = "Morocco",
            countryCode = "MA",
            admin = "Casablanca-Settat"
        ),
        CityEntity(
            id = 2538475,
            name = "Rabat",
            latitude = 34.0209,
            longitude = -6.8416,
            country = "Morocco",
            countryCode = "MA",
            admin = "Rabat-Sale-Kenitra"
        ),
        CityEntity(
            id = 2542997,
            name = "Marrakech",
            latitude = 31.6295,
            longitude = -7.9811,
            country = "Morocco",
            countryCode = "MA",
            admin = "Marrakech-Safi"
        ),
        CityEntity(
            id = 2530335,
            name = "Tangier",
            latitude = 35.7595,
            longitude = -5.8340,
            country = "Morocco",
            countryCode = "MA",
            admin = "Tanger-Tetouan-Al Hoceima"
        ),
        CityEntity(
            id = 2548885,
            name = "Fes",
            latitude = 34.03313,
            longitude = -5.00028,
            country = "Morocco",
            countryCode = "MA",
            admin = "Fes-Meknes"
        )
    )
}