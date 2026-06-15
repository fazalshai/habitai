package com.example.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.serialization.Serializable

@Serializable
@Entity(tableName = "habits")
data class Habit(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val description: String = "",
    val iconName: String = "Check",
    val color: Int, // Hex color
    val goalType: GoalType = GoalType.DAILY,
    val targetValue: Int = 1,
    val reminderHour: Int? = null,
    val reminderMinute: Int? = null,
    val createdAt: Long = System.currentTimeMillis()
)

enum class GoalType {
    DAILY, WEEKLY
}
