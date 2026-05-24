package com.buildmitra.data.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.buildmitra.data.models.Estimate
import kotlinx.coroutines.flow.Flow

@Dao
interface EstimateDao {
    @Query("SELECT * FROM estimates ORDER BY createdAt DESC")
    fun getAllEstimates(): Flow<List<Estimate>>

    @Query("SELECT * FROM estimates WHERE id = :id")
    fun getEstimateById(id: Int): Flow<Estimate>

    @Query("SELECT * FROM estimates WHERE projectId = :projectId ORDER BY createdAt DESC")
    fun getEstimatesByProject(projectId: Int): Flow<List<Estimate>>

    @Query("SELECT SUM(totalCost) FROM estimates WHERE projectId = :projectId")
    fun getProjectTotalCost(projectId: Int): Flow<Double?>

    @Insert
    suspend fun insertEstimate(estimate: Estimate): Long

    @Update
    suspend fun updateEstimate(estimate: Estimate)

    @Delete
    suspend fun deleteEstimate(estimate: Estimate)

    @Query("DELETE FROM estimates WHERE id = :id")
    suspend fun deleteEstimateById(id: Int)
}
