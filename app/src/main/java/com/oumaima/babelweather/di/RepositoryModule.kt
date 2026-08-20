package com.oumaima.babelweather.di

import com.oumaima.babelweather.data.repository.DefaultGeocodingRepository
import com.oumaima.babelweather.data.repository.DefaultWeatherRepository
import com.oumaima.babelweather.domain.repository.GeocodingRepository
import com.oumaima.babelweather.domain.repository.WeatherRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds
    @Singleton
    abstract fun bindWeatherRepository(repo: DefaultWeatherRepository): WeatherRepository

    @Singleton
    @Binds
    abstract fun bindGeoLocationRepository(repo: DefaultGeocodingRepository): GeocodingRepository
}

