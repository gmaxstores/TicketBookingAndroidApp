package com.example.ticketbooking.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.ticketbooking.ui.events.EventListScreen
import com.example.ticketbooking.ui.events.AddEventScreen

@Composable
fun AppNav() {
    val navController = rememberNavController()

    NavHost(navController, startDestination = "events") {
        composable("events") { EventListScreen(navController) }
        composable("addEvent") { AddEventScreen(navController) }
    }
}
