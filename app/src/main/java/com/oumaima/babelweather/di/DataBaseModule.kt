package com.oumaima.babelweather.di

import android.content.Context
import androidx.room.Room
import androidx.room.RoomDatabase
import com.oumaima.babelweather.data.local.dao.CityDao
import com.oumaima.babelweather.data.local.database.AppDataBase
import com.oumaima.babelweather.data.local.database.AppDatabaseCallback
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DataBaseModule {

    @Provides
    @Singleton
    fun provideAppDataBase(
        @ApplicationContext context: Context,
        callback: AppDatabaseCallback
    ): AppDataBase {
        return Room.databaseBuilder(
            context,
            AppDataBase::class.java, "app-db"
        )
            .addCallback(callback)
            .build()

    }

    @Provides
    @Singleton
    fun provideDao(db: AppDataBase): CityDao {
        return db.cityDao()
    }

    @Provides
    @Singleton
    fun provideApplicationScope(): CoroutineScope {
        return CoroutineScope(SupervisorJob() + Dispatchers.IO)
    }
}