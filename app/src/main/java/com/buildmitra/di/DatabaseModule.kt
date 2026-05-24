package com.buildmitra.di

import android.content.Context
import androidx.room.Room
import com.buildmitra.data.database.AppDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Singleton
    @Provides
    fun provideAppDatabase(
        @ApplicationContext context: Context
    ): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "buildmitra_database"
        ).build()
    }

    @Singleton
    @Provides
    fun provideMaterialDao(appDatabase: AppDatabase) =
        appDatabase.materialDao()

    @Singleton
    @Provides
    fun provideProjectDao(appDatabase: AppDatabase) =
        appDatabase.projectDao()

    @Singleton
    @Provides
    fun provideEstimateDao(appDatabase: AppDatabase) =
        appDatabase.estimateDao()
}
