package com.example.hotel.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Hotel
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.hotel.ui.screens.*
import com.example.hotel.viewmodel.HotelViewModel

sealed class Screen(val route: String, val title: String, val icon: ImageVector) {
    object Home : Screen("home", "Explore", Icons.Default.Explore)
    object MyBookings : Screen("bookings", "Bookings", Icons.Default.Hotel)
    object AIChat : Screen("aichat", "AI Concierge", Icons.Default.Chat)
    object Profile : Screen("profile", "Profile", Icons.Default.Person)
    object Detail : Screen("detail", "Detail", Icons.Default.Explore)
    object Booking : Screen("booking", "Booking", Icons.Default.Explore)
    object Confirmation : Screen("confirmation", "Confirmation", Icons.Default.Explore)
}

@Composable
fun HotelNavGraph() {
    val navController = rememberNavController()
    val viewModel: HotelViewModel = viewModel()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val bottomNavScreens = listOf(
        Screen.Home,
        Screen.MyBookings,
        Screen.AIChat,
        Screen.Profile
    )

    val showBottomBar = bottomNavScreens.any { it.route == currentRoute }

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                NavigationBar {
                    bottomNavScreens.forEach { screen ->
                        NavigationBarItem(
                            icon = { Icon(screen.icon, contentDescription = screen.title) },
                            label = { Text(screen.title) },
                            selected = currentRoute == screen.route,
                            onClick = {
                                if (currentRoute != screen.route) {
                                    navController.navigate(screen.route) {
                                        popUpTo(navController.graph.findStartDestination().id) {
                                            saveState = true
                                        }
                                        launchSingleTop = true
                                        restoreState = true
                                    }
                                }
                            }
                        )
                    }
                }
            }
        }
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Home.route,
            modifier = Modifier.padding(padding)
        ) {
            composable(Screen.Home.route) {
                HomeScreen(
                    viewModel = viewModel,
                    onHotelClick = { navController.navigate(Screen.Detail.route) },
                    onAiChatClick = { navController.navigate(Screen.AIChat.route) }
                )
            }
            composable(Screen.Detail.route) {
                DetailScreen(
                    viewModel = viewModel,
                    onBackClick = { navController.popBackStack() },
                    onRoomSelect = { navController.navigate(Screen.Booking.route) }
                )
            }
            composable(Screen.Booking.route) {
                BookingScreen(
                    viewModel = viewModel,
                    onBackClick = { navController.popBackStack() },
                    onConfirmBooking = { hotelName, roomTitle, checkIn, checkOut, guests, price ->
                        viewModel.addBooking(hotelName, roomTitle, checkIn, checkOut, guests, price)
                        navController.navigate(Screen.Confirmation.route) {
                            popUpTo(Screen.Home.route)
                        }
                    }
                )
            }
            composable(Screen.Confirmation.route) {
                ConfirmationScreen(
                    booking = viewModel.bookings.firstOrNull(),
                    onViewBookings = {
                        navController.navigate(Screen.MyBookings.route) {
                            popUpTo(Screen.Home.route)
                        }
                    },
                    onHomeClick = {
                        navController.navigate(Screen.Home.route) {
                            popUpTo(Screen.Home.route) { inclusive = true }
                        }
                    }
                )
            }
            composable(Screen.MyBookings.route) {
                MyBookingsScreen(viewModel = viewModel)
            }
            composable(Screen.AIChat.route) {
                AIChatScreen(viewModel = viewModel)
            }
            composable(Screen.Profile.route) {
                ProfileScreen(viewModel = viewModel)
            }
        }
    }
}
