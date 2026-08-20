package com.oumaima.babelweather.di

import android.content.Context
import com.chuckerteam.chucker.api.ChuckerInterceptor
import com.oumaima.babelweather.data.remote.ForecastApi
import com.oumaima.babelweather.data.remote.GeocodingApi
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory
import javax.inject.Qualifier
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    private val json = Json { ignoreUnknownKeys = true }
    private val jsonMediaType = "application/json".toMediaType()
    @Singleton
    @Provides
    fun provideHttpClient(@ApplicationContext context: Context): OkHttpClient {
        return OkHttpClient.Builder().addInterceptor(ChuckerInterceptor(context)).build()
    }

    @Singleton
    @Provides
    @ForecastRetrofit
    fun provideForecastRetrofit(client: OkHttpClient): Retrofit {
        return Retrofit.Builder()
            .baseUrl(FORECAST_URL)
            .client(client)
            .addConverterFactory(json.asConverterFactory(jsonMediaType))
            .build()
    }

    @Singleton
    @Provides
    @GeocodingRetrofit
    fun provideGeocodingRetrofit(client: OkHttpClient): Retrofit {
        return Retrofit.Builder()
            .baseUrl(GEOCODING_URL)
            .client(client)
            .addConverterFactory(json.asConverterFactory(jsonMediaType))
            .build()
    }

    @Provides
    @Singleton
    fun provideForecastApi(@ForecastRetrofit retrofit: Retrofit): ForecastApi {
        return retrofit.create(ForecastApi::class.java)
    }

    @Provides
    @Singleton
    fun provideGeocodingApi(@GeocodingRetrofit retrofit: Retrofit): GeocodingApi {
        return retrofit.create(GeocodingApi::class.java)
    }

}


@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class ForecastRetrofit

@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class GeocodingRetrofit


private const val FORECAST_URL = "https://api.open-meteo.com/v1/"
private const val GEOCODING_URL = "https://geocoding-api.open-meteo.com/v1/"