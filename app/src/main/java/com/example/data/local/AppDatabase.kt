package com.example.data.local

import android.content.Context
import androidx.room.*
import com.example.data.local.dao.HabitDao
import com.example.data.local.dao.HabitTrackDao
import com.example.data.local.entities.Habit
import com.example.data.local.entities.HabitTrack

@Database(entities = [Habit::class, HabitTrack::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun habitDao(): HabitDao
    abstract fun habitTrackDao(): HabitTrackDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "habit_flow_db"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
