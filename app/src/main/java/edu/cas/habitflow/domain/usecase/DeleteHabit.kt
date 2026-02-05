package edu.cas.habitflow.domain.usecase

import edu.cas.habitflow.domain.repository.HabitRepository

class DeleteHabit(
    private val repository: HabitRepository
) {
    suspend operator fun invoke(habitId: String) {
        repository.deleteHabit(habitId)
    }
}
