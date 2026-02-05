package edu.cas.habitflow.domain.repository
import edu.cas.habitflow.domain.model.Habit
import kotlinx.coroutines.flow.Flow
import java.time.LocalDate

interface HabitRepository {

    fun getHabits(): Flow<List<Habit>>

    suspend fun getHabitById(id: String): Habit?

    suspend fun addHabit(habit: Habit)

    suspend fun updateHabit(habit: Habit)

    suspend fun deleteHabit(habitId: String)

    suspend fun completeHabit(habitId: String)

    suspend fun isHabitCompletedOnDate(habitId: String, date: LocalDate): Boolean

    suspend fun markHabitAsCompleted(habitId: String, date: LocalDate)
}
