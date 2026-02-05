package edu.cas.habitflow.domain.usecase

import edu.cas.habitflow.domain.model.Habit
import edu.cas.habitflow.domain.repository.HabitRepository

class UpdateHabit(
    private val repository: HabitRepository
) {
    suspend operator fun invoke(habit: Habit) {
        if (habit.name.isBlank()) {
            throw IllegalArgumentException("El hábito debe tener nombre")
        }

        repository.updateHabit(habit)
    }
}