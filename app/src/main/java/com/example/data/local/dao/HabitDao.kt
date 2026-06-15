package com.example.data.local.dao

import androidx.room.*
import com.example.data.local.entities.Habit
import com.example.data.local.entities.HabitTrack
import kotlinx.coroutines.flow.Flow

@Dao
interface HabitDao {
    @Query("SELECT * FROM habits ORDER BY createdAt DESC")
    fun getAllHabits(): Flow<List<Habit>>

    @Query("SELECT * FROM habits WHERE id = :id")
    suspend fun getHabitById(id: Int): Habit?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertHabit(habit: Habit): Long

    @Update
    suspend fun updateHabit(habit: Habit)

    @Delete
    suspend fun deleteHabit(habit: Habit)

    @Transaction
    @Query("""
        SELECT h.*, t.completedValue, t.date as trackDate 
        FROM habits h 
        LEFT JOIN habit_tracks t ON h.id = t.habitId AND t.date = :date
    """)
    fun getHabitsWithTracksForDate(date: String): Flow<List<HabitWithTrack>>
}

data class HabitWithTrack(
    @Embedded val habit: Habit,
    val completedValue: Int?,
    val trackDate: String?
)
