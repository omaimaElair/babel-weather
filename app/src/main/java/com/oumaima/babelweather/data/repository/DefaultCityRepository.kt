package com.oumaima.babelweather.data.repository

import com.oumaima.babelweather.data.local.dao.CityDao
import com.oumaima.babelweather.data.mapper.toCity
import com.oumaima.babelweather.data.mapper.toCityEntity
import com.oumaima.babelweather.domain.model.City
import com.oumaima.babelweather.domain.repository.CityRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class DefaultCityRepository @Inject constructor(private val dao: CityDao) : CityRepository {
    override fun getCities(): Flow<List<City>> {
        return dao.getCities().map { it.map { cityEntity -> cityEntity.toCity() } }
    }

    override suspend fun addCity(city: City) {
        dao.insert(city.toCityEntity())
    }

    override suspend fun deleteCity(id: Int) {
        dao.deleteCityById(id)
    }

    override suspend fun getCityById(id: Int): City? {
        return dao.getCityById(id)?.toCity()
    }
}