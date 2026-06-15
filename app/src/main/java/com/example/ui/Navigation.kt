package com.example.ui

import kotlinx.serialization.Serializable

sealed interface Screen {
    @Serializable
    data object HabitList : Screen

    @Serializable
    data object HabitDashboard : Screen

    @Serializable
    data object AddHabit : Screen
}
