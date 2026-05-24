package com.buildmitra.di

import com.buildmitra.data.dao.EstimateDao
import com.buildmitra.data.dao.MaterialDao
import com.buildmitra.data.dao.ProjectDao
import com.buildmitra.data.repository.EstimateRepository
import com.buildmitra.data.repository.MaterialRepository
import com.buildmitra.data.repository.ProjectRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {

    @Singleton
    @Provides
    fun provideMaterialRepository(materialDao: MaterialDao): MaterialRepository {
        return MaterialRepository(materialDao)
    }

    @Singleton
    @Provides
    fun provideProjectRepository(projectDao: ProjectDao): ProjectRepository {
        return ProjectRepository(projectDao)
    }

    @Singleton
    @Provides
    fun provideEstimateRepository(estimateDao: EstimateDao): EstimateRepository {
        return EstimateRepository(estimateDao)
    }
}
