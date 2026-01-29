package com.example.ticketbooking.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.ticketbooking.ui.events.EventListScreen
import com.example.ticketbooking.ui.profile.ProfileScreen

@Composable
fun AppNavGraph(
    navController: NavHostController
) {
    NavHost(
        navController = navController,
        startDestination = "events"
    ) {

        composable("events") {
            EventListScreen(navController)
        }

        composable("profile") {
            ProfileScreen()
        }
    }
}
