package com.example.smartdailyexpensetracker.presentation.Screen

sealed class Screen(val route:String) {
    object Entry:Screen("entry")
    object List : Screen("list")
    object Report : Screen("report")
}