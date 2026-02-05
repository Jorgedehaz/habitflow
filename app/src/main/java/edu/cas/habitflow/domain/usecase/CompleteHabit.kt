package edu.cas.habitflow.domain.usecase

import edu.cas.habitflow.domain.repository.HabitRepository
import java.time.LocalDate

class CompleteHabit(
    private val repository: HabitRepository
) {
    suspend operator fun invoke(habitId: String) {

        val habit = repository.getHabitById(habitId) ?: return

        val today = LocalDate.now()

        // ¿Ya estaba completado hoy?
        val alreadyDone = repository.isHabitCompletedOnDate(habitId, today)
        if (alreadyDone) return

        // Calcular nueva racha
        val yesterday = today.minusDays(1)
        val completedYesterday = repository.isHabitCompletedOnDate(habitId, yesterday)

        val newStreak = if (completedYesterday) habit.streak + 1 else 1

        val updatedHabit = habit.copy(streak = newStreak)

        repository.updateHabit(updatedHabit)
        repository.markHabitAsCompleted(habitId, today)
    }
}
