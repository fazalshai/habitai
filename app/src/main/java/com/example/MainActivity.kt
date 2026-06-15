package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.data.local.AppDatabase
import com.example.data.repository.HabitRepository
import com.example.ui.Screen
import com.example.ui.screens.AddHabitScreen
import com.example.ui.screens.HabitDashboardScreen
import com.example.ui.screens.HabitListScreen
import com.example.ui.theme.HabitFlowTheme
import com.example.ui.viewmodel.HabitViewModel
import com.example.ui.viewmodel.HabitViewModelFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        val database = AppDatabase.getDatabase(applicationContext)
        val repository = HabitRepository(database.habitDao(), database.habitTrackDao())
        
        enableEdgeToEdge()
        setContent {
            HabitFlowTheme {
                val navController = rememberNavController()
                val viewModel: HabitViewModel = viewModel(
                    factory = HabitViewModelFactory(repository)
                )

                NavHost(
                    navController = navController,
                    startDestination = Screen.HabitList
                ) {
                    composable<Screen.HabitList> {
                        HabitListScreen(
                            viewModel = viewModel,
                            onAddHabitClick = { navController.navigate(Screen.AddHabit) },
                            onAnalyticsClick = { navController.navigate(Screen.HabitDashboard) }
                        )
                    }
                    composable<Screen.HabitDashboard> {
                        HabitDashboardScreen(
                            viewModel = viewModel,
                            onBackClick = { navController.popBackStack() }
                        )
                    }
                    composable<Screen.AddHabit> {
                        AddHabitScreen(
                            viewModel = viewModel,
                            onBack = { navController.popBackStack() }
                        )
                    }
                }
            }
        }
    }
}
