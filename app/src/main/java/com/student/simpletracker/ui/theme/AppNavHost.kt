package com.student.simpletracker.ui.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import androidx.navigation.compose.composable
import com.student.simpletracker.ui.theme.screens.AddScreen
import com.student.simpletracker.ui.theme.screens.ListScreen
import com.student.simpletracker.ui.theme.screens.SettingsScreen
import com.student.simpletracker.viewmodel.TaskViewModel

@Composable
fun AppNavHost() {
    val navController = rememberNavController()
    val vm: TaskViewModel = viewModel()
    NavHost(navController = navController, startDestination = "list") {
        composable("list") { ListScreen(navController = navController, vm = vm) }
        composable("add") { AddScreen(navController = navController, vm = vm) }
        composable("settings") { SettingsScreen() }
    }
}
