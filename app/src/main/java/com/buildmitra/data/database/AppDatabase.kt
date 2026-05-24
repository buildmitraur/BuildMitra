package com.buildmitra.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.buildmitra.data.dao.EstimateDao
import com.buildmitra.data.dao.MaterialDao
import com.buildmitra.data.dao.ProjectDao
import com.buildmitra.data.models.Estimate
import com.buildmitra.data.models.Material
import com.buildmitra.data.models.Project

@Database(
    entities = [
        Material::class,
        Project::class,
        Estimate::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun materialDao(): MaterialDao
    abstract fun projectDao(): ProjectDao
    abstract fun estimateDao(): EstimateDao
}
