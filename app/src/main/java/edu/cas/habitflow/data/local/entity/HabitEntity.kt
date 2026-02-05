package edu.cas.habitflow.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity(tableName = "habits")
data class HabitEntity(

    @PrimaryKey
    val id: String,

    val name: String,
    val description: String?,
    val daysOfWeek: List<String>, // "1,3,5"
    val reminderTime: String?,
    val streak: Int
)
