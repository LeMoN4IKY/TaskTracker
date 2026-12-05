package com.example.tasktracker.domain

import android.app.ActivityManager
import androidx.compose.foundation.MutatePriority

data class TaskModel(
    val id: Int = 0,
    val title: String,
    val description: String, // описание
    val priority: String,
    val isDone: Boolean = false
)
