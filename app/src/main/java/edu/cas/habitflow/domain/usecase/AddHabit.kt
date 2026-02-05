package edu.cas.habitflow.domain.usecase

import edu.cas.habitflow.domain.model.Habit
import edu.cas.habitflow.domain.repository.HabitRepository

class AddHabit(
    private val repository: HabitRepository
) {
    suspend operator fun invoke(habit: Habit) {
        repository.addHabit(habit)
    }
}