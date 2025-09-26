package com.foodventors.personalfinancemktapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.foodventors.personalfinancemktapp.ui.screen.auth.ForgotPasswordScreen
import com.foodventors.personalfinancemktapp.ui.screen.auth.LoginScreen
import com.foodventors.personalfinancemktapp.ui.screen.auth.RegisterScreen
import com.foodventors.personalfinancemktapp.ui.screen.budget.BudgetScreen
import com.foodventors.personalfinancemktapp.ui.screen.dashboard.DashboardScreen
import com.foodventors.personalfinancemktapp.ui.screen.profile.ProfileScreen
import com.foodventors.personalfinancemktapp.ui.screen.transaction.AddTransactionScreen
import com.foodventors.personalfinancemktapp.ui.screen.transaction.TransactionListScreen

/**
 * Enum class representing the app's navigation routes
 */
enum class AppScreen(val route: String) {
    Login("login"),
    Register("register"),
    ForgotPassword("forgot_password"),
    Dashboard("dashboard"),
    TransactionList("transactions"),
    AddTransaction("add_transaction"),
    Budget("budget"),
    Profile("profile")
}

/**
 * Main navigation component for the app
 */
@Composable
fun AppNavigation(navController: NavHostController, startDestination: String = AppScreen.Login.route) {
    NavHost(navController = navController, startDestination = startDestination) {
        // Auth screens
        composable(AppScreen.Login.route) {
            LoginScreen(navController = navController)
        }
        composable(AppScreen.Register.route) {
            RegisterScreen(navController = navController)
        }
        composable(AppScreen.ForgotPassword.route) {
            ForgotPasswordScreen(navController = navController)
        }
        
        // Main app screens
        composable(AppScreen.Dashboard.route) {
            DashboardScreen(navController = navController)
        }
        composable(AppScreen.TransactionList.route) {
            TransactionListScreen(navController = navController)
        }
        composable(AppScreen.AddTransaction.route) {
            AddTransactionScreen(navController = navController)
        }
        composable(AppScreen.Budget.route) {
            BudgetScreen(navController = navController)
        }
        composable(AppScreen.Profile.route) {
            ProfileScreen(navController = navController)
        }
    }
}