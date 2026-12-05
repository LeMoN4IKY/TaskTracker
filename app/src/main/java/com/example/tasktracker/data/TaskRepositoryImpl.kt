package com.example.tasktracker.data

import com.example.tasktracker.domain.ITaskRepository
import com.example.tasktracker.domain.TaskModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map


class TaskRepositoryImpl(val dao: TaskDao): ITaskRepository {
    override suspend fun deleteTask(task: TaskModel) {
        val entity = TaskEntity(
            id = task.id,
            title = task.title,
            description = task.description,
            priority = task.priority,
            isDone = task.isDone
        )
        dao.deleteTask(entity)
    }

    override fun getAllTask(): Flow<List<TaskModel>> {

        return dao.getAllTask().map { list ->
            list.map { entity ->

                TaskModel(
                    id = entity.id,
                    title = entity.title,
                    description = entity.description,
                    priority = entity.priority,
                    isDone = entity.isDone
                )
            }
        }
    }

    override suspend fun insertTask(task: TaskModel) {
        val entity = TaskEntity(
            id = task.id,
            title = task.title,
            description = task.description,
            priority = task.priority,
            isDone = task.isDone
        )
        dao.insertTask(entity)
    }

    override suspend fun updateTask(task: TaskModel) {
        val entity = TaskEntity(
            id = task.id,
            title = task.title,
            description = task.description,
            priority = task.priority,
            isDone = task.isDone
        )
         dao.updateTask(entity)
    }


}