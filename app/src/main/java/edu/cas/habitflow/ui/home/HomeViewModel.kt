package edu.cas.habitflow.ui.home

import androidx.lifecycle.ViewModel
import edu.cas.habitflow.domain.model.Habit
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class HomeViewModel : ViewModel() {

    private val _habits = MutableStateFlow<List<Habit>>(emptyList())
    val habits = _habits.asStateFlow()

    init {
        // Datos de prueba
        _habits.value = listOf(
            Habit("1", "Leer", null, listOf(1, 2, 3), "20:00"),
            Habit("2", "Ejercicio", null, listOf(1, 3, 5), "18:00")
        )
    }
}