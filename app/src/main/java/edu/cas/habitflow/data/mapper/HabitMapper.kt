package edu.cas.habitflow.data.mapper

import edu.cas.habitflow.data.local.entity.HabitEntity
import edu.cas.habitflow.domain.model.Habit
import java.util.Collections.frequency


fun HabitEntity.toDomain(): Habit {
    return Habit(
        id = id,
        name = name,
        description = description,
        daysOfWeek = daysOfWeek,
        reminderTime = reminderTime,
        streak = streak
    )
}

fun Habit.toEntity(): HabitEntity {
    return HabitEntity(
        id = id,
        name = name,
        description = description,
        daysOfWeek = daysOfWeek,
        reminderTime = reminderTime,
        streak = streak
    )
}