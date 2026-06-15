package com.example.data.repository

import com.example.data.local.dao.HabitDao
import com.example.data.local.dao.HabitTrackDao
import com.example.data.local.dao.HabitWithTrack
import com.example.data.local.entities.Habit
import com.example.data.local.entities.HabitTrack
import kotlinx.coroutines.flow.Flow

class HabitRepository(
    private val habitDao: HabitDao,
    private val habitTrackDao: HabitTrackDao
) {
    val allHabits: Flow<List<Habit>> = habitDao.getAllHabits()

    fun getHabitsWithTracksForDate(date: String): Flow<List<HabitWithTrack>> =
        habitDao.getHabitsWithTracksForDate(date)

    suspend fun insertHabit(habit: Habit): Long = habitDao.insertHabit(habit)

    suspend fun updateHabit(habit: Habit) = habitDao.updateHabit(habit)

    suspend fun deleteHabit(habit: Habit) = habitDao.deleteHabit(habit)

    suspend fun toggleHabitCompletion(habitId: Int, date: String, targetValue: Int) {
        val existingTrack = habitTrackDao.getTrackForDate(habitId, date)
        if (existingTrack != null) {
            val newValue = if (existingTrack.completedValue >= targetValue) 0 else targetValue
            habitTrackDao.updateTrack(existingTrack.copy(completedValue = newValue))
        } else {
            habitTrackDao.insertTrack(HabitTrack(habitId = habitId, date = date, completedValue = targetValue))
        }
    }

    fun getTracksInRange(startDate: String, endDate: String): Flow<List<HabitTrack>> =
        habitTrackDao.getTracksInRange(startDate, endDate)
}
