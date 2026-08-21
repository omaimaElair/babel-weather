package com.oumaima.babelweather.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.OnConflictStrategy.Companion.REPLACE
import androidx.room.Query
import com.oumaima.babelweather.data.local.entity.CityEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface CityDao {
    @Query("SELECT * FROM city")
    fun getCities(): Flow<List<CityEntity>>

    @Query("DELETE FROM city WHERE id = :id")
    suspend fun deleteCityById(id: Int)

    @Insert(onConflict = REPLACE)
    suspend fun insert(city: CityEntity)
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertAll(cities: List<CityEntity>)
    @Query("SELECT * FROM city WHERE id = :id")
    suspend fun getCityById(id: Int): CityEntity?
}