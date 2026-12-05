package com.example.tasktracker.domain

import kotlinx.coroutines.flow.Flow

interface ITaskRepository {
    fun getAllTask(): Flow<List<TaskModel>>
    suspend fun insertTask(task: TaskModel)
    suspend fun updateTask(task: TaskModel)
    suspend fun deleteTask(task: TaskModel)
}