package com.foodventors.personalfinancemktapp.ui.component

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.foodventors.personalfinancemktapp.navigation.AppNavigation
import com.foodventors.personalfinancemktapp.navigation.AppScreen

/**
 * Main app scaffold that includes the bottom navigation and handles the overall app structure
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppScaffold(
    navController: NavHostController,
    startDestination: String = AppScreen.Login.route
) {
    val navBackStackEntry = navController.currentBackStackEntryAsState().value
    val currentRoute = navBackStackEntry?.destination?.route
    val showBottomNav = currentRoute in listOf(
        AppScreen.Dashboard.route,
        AppScreen.TransactionList.route,
        AppScreen.AddTransaction.route,
        AppScreen.Budget.route,
        AppScreen.Profile.route
    )
    
    Scaffold(
        bottomBar = {
            if (showBottomNav) {
                BottomNavigation(navController = navController)
            }
        }
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding)) {
            AppNavigation(navController = navController, startDestination = startDestination)
        }
    }
}

// Use the imported currentBackStackEntryAsState function