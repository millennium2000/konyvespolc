package com.example.bookshelfscanner.ui

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.bookshelfscanner.ui.screen.HomeScreen
import com.example.bookshelfscanner.ui.screen.LibraryScreen
import com.example.bookshelfscanner.ui.screen.LoginScreen
import com.example.bookshelfscanner.ui.screen.ScanScreen

@Composable
fun BookshelfScannerApp() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Route.Login.path,
    ) {
        composable(Route.Login.path) {
            LoginScreen(
                onContinue = { navController.navigate(Route.Home.path) },
            )
        }
        composable(Route.Home.path) {
            HomeScreen(
                onScanShelf = { navController.navigate(Route.Scan.path) },
                onOpenLibrary = { navController.navigate(Route.Library.path) },
            )
        }
        composable(Route.Scan.path) {
            ScanScreen(
                onBack = { navController.popBackStack() },
            )
        }
        composable(Route.Library.path) {
            LibraryScreen(
                onBack = { navController.popBackStack() },
            )
        }
    }
}

private enum class Route(val path: String) {
    Login("login"),
    Home("home"),
    Scan("scan"),
    Library("library"),
}
