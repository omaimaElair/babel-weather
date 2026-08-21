package com.oumaima.babelweather.data.local.database

import androidx.room.Database
import androidx.room.Insert
import androidx.room.RoomDatabase
import com.oumaima.babelweather.data.local.dao.CityDao
import com.oumaima.babelweather.data.local.entity.CityEntity

@Database(entities = [CityEntity::class], version = 1)
abstract class AppDataBase : RoomDatabase() {
    abstract fun cityDao(): CityDao

}