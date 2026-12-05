package com.example.tasktracker.data

import android.content.Context
import androidx.room3.Database
import androidx.room3.Room
import androidx.room3.RoomDatabase

@Database(entities = [TaskEntity::class], version = 1)
abstract class AppDatabase : RoomDatabase(){
    abstract fun task() : TaskDao

    companion object{
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase{
            return INSTANCE ?: synchronized(this){
                val database = Room.databaseBuilder(context = context.applicationContext,
                    klass = AppDatabase::class.java,
                    name = "TaskTracker").build()
                INSTANCE = database
                database
            }

        }
    }
}