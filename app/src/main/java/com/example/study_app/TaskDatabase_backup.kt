package com.example.study_app

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [Task::class],
    version = 1,
    exportSchema = false
)

abstract class TaskDatabase_backup : RoomDatabase() {


    abstract fun taskDao(): TaskDao

}