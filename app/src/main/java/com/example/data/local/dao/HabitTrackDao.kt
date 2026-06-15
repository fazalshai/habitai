package com.example.data.local.dao

import androidx.room.*
import com.example.data.local.entities.HabitTrack
import kotlinx.coroutines.flow.Flow

@Dao
interface HabitTrackDao {
    @Query("SELECT * FROM habit_tracks WHERE habitId = :habitId AND date = :date")
    suspend fun getTrackForDate(habitId: Int, date: String): HabitTrack?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTrack(track: HabitTrack)

    @Update
    suspend fun updateTrack(track: HabitTrack)

    @Query("SELECT * FROM habit_tracks WHERE habitId = :habitId ORDER BY date DESC")
    fun getAllTracksForHabit(habitId: Int): Flow<List<HabitTrack>>

    @Query("SELECT * FROM habit_tracks WHERE date BETWEEN :startDate AND :endDate")
    fun getTracksInRange(startDate: String, endDate: String): Flow<List<HabitTrack>>
}
