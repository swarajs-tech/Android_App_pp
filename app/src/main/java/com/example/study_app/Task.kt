package com.example.study_app

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tasks")
data class Task(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val priority: String,
    val subject: String,
    val deadline: String,
    val description: String,
    var isCompleted: Boolean = false,
    var isDeleted: Boolean = false
)
