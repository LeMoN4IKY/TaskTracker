package com.example.tasktracker.data

import androidx.room3.Entity
import androidx.room3.PrimaryKey

@Entity(tableName = "task")
data class TaskEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val title: String,
    val description: String,
    val priority: String,
    val isDone: Boolean
)
