package com.veggie.handler.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.veggie.handler.ui.dashboard.DashboardScreen
import com.veggie.handler.ui.stock.StockScreen

@Composable
fun AppNavHost() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = NavRoutes.DASHBOARD
    ) {

        // 🏠 Dashboard
        composable(NavRoutes.DASHBOARD) {
            DashboardScreen(
                onNavigate = { route ->
                    navController.navigate(route)
                }
            )
        }

        // 📦 Stock
        composable(NavRoutes.STOCK) {
            StockScreen(
                onBack = { navController.popBackStack() }
            )
        }

        // 🧾 Billing
        composable(NavRoutes.BILLING) {
            PlaceholderScreen(
                title = "Billing",
                onBack = { navController.popBackStack() }
            )
        }

        // 👥 Customers
        composable(NavRoutes.CUSTOMERS) {
            PlaceholderScreen(
                title = "Customers",
                onBack = { navController.popBackStack() }
            )
        }

        // 🚚 Suppliers
        composable(NavRoutes.SUPPLIERS) {
            PlaceholderScreen(
                title = "Suppliers",
                onBack = { navController.popBackStack() }
            )
        }

        // 💰 Cash Calculator
        composable(NavRoutes.CASH_CALCULATOR) {
            PlaceholderScreen(
                title = "Cash Calculator",
                onBack = { navController.popBackStack() }
            )
        }

        // 📊 Reports
        composable(NavRoutes.REPORTS) {
            PlaceholderScreen(
                title = "Reports",
                onBack = { navController.popBackStack() }
            )
        }

        // ⚙️ Settings
        composable(NavRoutes.SETTINGS) {
            PlaceholderScreen(
                title = "Settings",
                onBack = { navController.popBackStack() }
            )
        }
    }
}