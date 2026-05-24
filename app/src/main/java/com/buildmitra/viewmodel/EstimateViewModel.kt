package com.buildmitra.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.buildmitra.data.models.Estimate
import com.buildmitra.data.repository.EstimateRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class EstimateViewModel @Inject constructor(
    private val estimateRepository: EstimateRepository
) : ViewModel() {

    val allEstimates: Flow<List<Estimate>> = estimateRepository.getAllEstimates()

    fun insertEstimate(estimate: Estimate) {
        viewModelScope.launch {
            estimateRepository.insertEstimate(estimate)
        }
    }

    fun updateEstimate(estimate: Estimate) {
        viewModelScope.launch {
            estimateRepository.updateEstimate(estimate)
        }
    }

    fun deleteEstimate(estimate: Estimate) {
        viewModelScope.launch {
            estimateRepository.deleteEstimate(estimate)
        }
    }
}
