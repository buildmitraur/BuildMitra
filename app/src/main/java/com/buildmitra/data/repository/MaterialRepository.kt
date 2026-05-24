package com.buildmitra.data.repository

import com.buildmitra.data.dao.MaterialDao
import com.buildmitra.data.models.Material
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class MaterialRepository @Inject constructor(
    private val materialDao: MaterialDao
) {
    fun getAllMaterials(): Flow<List<Material>> = materialDao.getAllMaterials()

    fun getMaterialById(id: Int): Flow<Material> = materialDao.getMaterialById(id)

    fun getMaterialsByCategory(category: String): Flow<List<Material>> =
        materialDao.getMaterialsByCategory(category)

    suspend fun insertMaterial(material: Material): Long =
        materialDao.insertMaterial(material)

    suspend fun updateMaterial(material: Material) =
        materialDao.updateMaterial(material)

    suspend fun deleteMaterial(material: Material) =
        materialDao.deleteMaterial(material)

    suspend fun deleteMaterialById(id: Int) =
        materialDao.deleteMaterialById(id)
}
