package com.buildmitra.data.repository

import com.buildmitra.data.dao.EstimateDao
import com.buildmitra.data.models.Estimate
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class EstimateRepository @Inject constructor(
    private val estimateDao: EstimateDao
) {
    fun getAllEstimates(): Flow<List<Estimate>> = estimateDao.getAllEstimates()

    fun getEstimateById(id: Int): Flow<Estimate> = estimateDao.getEstimateById(id)

    fun getEstimatesByProject(projectId: Int): Flow<List<Estimate>> =
        estimateDao.getEstimatesByProject(projectId)

    fun getProjectTotalCost(projectId: Int): Flow<Double?> =
        estimateDao.getProjectTotalCost(projectId)

    suspend fun insertEstimate(estimate: Estimate): Long =
        estimateDao.insertEstimate(estimate)

    suspend fun updateEstimate(estimate: Estimate) =
        estimateDao.updateEstimate(estimate)

    suspend fun deleteEstimate(estimate: Estimate) =
        estimateDao.deleteEstimate(estimate)

    suspend fun deleteEstimateById(id: Int) =
        estimateDao.deleteEstimateById(id)
}
