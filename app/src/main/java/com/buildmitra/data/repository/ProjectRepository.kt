package com.buildmitra.data.repository

import com.buildmitra.data.dao.ProjectDao
import com.buildmitra.data.models.Project
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ProjectRepository @Inject constructor(
    private val projectDao: ProjectDao
) {
    fun getAllProjects(): Flow<List<Project>> = projectDao.getAllProjects()

    fun getProjectById(id: Int): Flow<Project> = projectDao.getProjectById(id)

    fun getProjectsByStatus(status: String): Flow<List<Project>> =
        projectDao.getProjectsByStatus(status)

    suspend fun insertProject(project: Project): Long =
        projectDao.insertProject(project)

    suspend fun updateProject(project: Project) =
        projectDao.updateProject(project)

    suspend fun deleteProject(project: Project) =
        projectDao.deleteProject(project)

    suspend fun deleteProjectById(id: Int) =
        projectDao.deleteProjectById(id)
}
