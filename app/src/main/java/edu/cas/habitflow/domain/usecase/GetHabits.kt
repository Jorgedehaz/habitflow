package edu.cas.habitflow.domain.usecase

import edu.cas.habitflow.domain.repository.HabitRepository

class GetHabits(
    private val repository: HabitRepository
) {
    operator fun invoke() = repository.getHabits()
}