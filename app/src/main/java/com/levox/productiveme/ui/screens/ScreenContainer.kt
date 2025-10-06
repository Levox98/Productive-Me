package com.levox.productiveme.ui.screens

import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.room.Room
import com.levox.productiveme.data.db.AppDatabase
import com.levox.productiveme.data.repository.TaskRepositoryImpl
import com.levox.productiveme.ui.vm.CurrentDayScreenViewModel

sealed class Screen(val route: String, val title: String, val icon: ImageVector) {
    object Current : Screen("current", "Current", Icons.AutoMirrored.Filled.List)
    object History : Screen("history", "History", Icons.Filled.DateRange)
}

@Composable
fun ScreenContainer() {
    val navController = rememberNavController()
    val items = listOf(
        Screen.Current,
        Screen.History,
    )

    val context = LocalContext.current
    val db = Room.databaseBuilder(
        context,
        AppDatabase::class.java, "tasks-db"
    ).build()
    val taskRepository = TaskRepositoryImpl(db.tasksDao())
    val viewModelFactory = object : ViewModelProvider.Factory {
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            if (modelClass.isAssignableFrom(CurrentDayScreenViewModel::class.java)) {
                @Suppress("UNCHECKED_CAST")
                return CurrentDayScreenViewModel(taskRepository) as T
            }
            throw IllegalArgumentException("Unknown ViewModel class")
        }
    }

    Scaffold(
        bottomBar = {
            NavigationBar {
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentDestination = navBackStackEntry?.destination
                items.forEach { screen ->
                    NavigationBarItem(
                        icon = { Icon(screen.icon, contentDescription = screen.title) },
                        label = { Text(screen.title) },
                        selected = currentDestination?.hierarchy?.any { it.route == screen.route } == true,
                        onClick = {
                            navController.navigate(screen.route) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Current.route,
            enterTransition = { EnterTransition.None },
            exitTransition = { ExitTransition.None },
            modifier = Modifier
                .padding(bottom = innerPadding.calculateBottomPadding())
        ) {
            composable(Screen.Current.route) { CurrentDayScreen(viewModel = viewModel(factory = viewModelFactory)) }
            composable(Screen.History.route) { HistoryScreen() }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun ScreenContainerPreview() {
    ScreenContainer()
}
