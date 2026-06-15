package com.example.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.local.dao.HabitWithTrack
import com.example.data.local.entities.GoalType
import com.example.data.local.entities.Habit
import com.example.data.local.entities.HabitTrack
import com.example.data.repository.HabitRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.format.DateTimeFormatter

class HabitViewModel(private val repository: HabitRepository) : ViewModel() {

    private val _selectedDate = MutableStateFlow(LocalDate.now())
    val selectedDate: StateFlow<LocalDate> = _selectedDate.asStateFlow()

    val habitsWithTracks: StateFlow<List<HabitWithTrack>> = _selectedDate
        .flatMapLatest { date ->
            repository.getHabitsWithTracksForDate(date.format(DateTimeFormatter.ISO_LOCAL_DATE))
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val weeklyTracks: StateFlow<List<HabitTrack>> = flow {
        val today = LocalDate.now()
        val startOfWeek = today.minusDays(today.dayOfWeek.value.toLong() - 1)
        val endOfWeek = startOfWeek.plusDays(6)
        emitAll(repository.getTracksInRange(
            startOfWeek.format(DateTimeFormatter.ISO_LOCAL_DATE),
            endOfWeek.format(DateTimeFormatter.ISO_LOCAL_DATE)
        ))
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun selectDate(date: LocalDate) {
        _selectedDate.value = date
    }

    fun toggleHabit(habitWithTrack: HabitWithTrack) {
        viewModelScope.launch {
            repository.toggleHabitCompletion(
                habitWithTrack.habit.id,
                _selectedDate.value.format(DateTimeFormatter.ISO_LOCAL_DATE),
                habitWithTrack.habit.targetValue
            )
        }
    }

    fun addHabit(name: String, description: String, color: Int, goalType: GoalType, targetValue: Int) {
        viewModelScope.launch {
            repository.insertHabit(
                Habit(
                    name = name,
                    description = description,
                    color = color,
                    goalType = goalType,
                    targetValue = targetValue
                )
            )
        }
    }
}

class HabitViewModelFactory(private val repository: HabitRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(HabitViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return HabitViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
