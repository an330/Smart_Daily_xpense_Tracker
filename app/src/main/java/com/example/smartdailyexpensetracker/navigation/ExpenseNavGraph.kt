package com.example.smartdailyexpensetracker.navigation

import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.NavHost
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.smartdailyexpensetracker.presentation.ExpenseReportScreen
import com.example.smartdailyexpensetracker.presentation.ExpenseViewModal
import com.example.smartdailyexpensetracker.presentation.Screen.ExpenseEntryScreen
import com.example.smartdailyexpensetracker.presentation.Screen.ExpenseListScreen
import com.example.smartdailyexpensetracker.presentation.Screen.Screen

@Composable
fun ExpenseNavGraph() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = Screen.Entry.route) {

        composable(Screen.Entry.route) {
            ExpenseEntryScreen( onNavigate = { navController.navigate(it) })
        }

        composable(Screen.List.route) {
            ExpenseListScreen( onNavigate = { navController.navigate(it) })
        }

        composable(Screen.Report.route) {
            ExpenseReportScreen(onNavigate = { navController.navigate(it) })
        }
    }
}