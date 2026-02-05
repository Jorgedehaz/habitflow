package edu.cas.habitflow.domain.model

data class Habit(
    val id: String,
    val name: String,
    val description: String?,
    val daysOfWeek: List<String>, // 1=Lunes, 2=Martes...
    val reminderTime: String?,
    val streak: Int = 0
)