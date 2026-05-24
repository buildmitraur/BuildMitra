package com.buildmitra.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.buildmitra.data.models.Material
import com.buildmitra.data.repository.MaterialRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MaterialViewModel @Inject constructor(
    private val materialRepository: MaterialRepository
) : ViewModel() {

    val allMaterials: Flow<List<Material>> = materialRepository.getAllMaterials()

    fun insertMaterial(material: Material) {
        viewModelScope.launch {
            materialRepository.insertMaterial(material)
        }
    }

    fun updateMaterial(material: Material) {
        viewModelScope.launch {
            materialRepository.updateMaterial(material)
        }
    }

    fun deleteMaterial(material: Material) {
        viewModelScope.launch {
            materialRepository.deleteMaterial(material)
        }
    }
}
