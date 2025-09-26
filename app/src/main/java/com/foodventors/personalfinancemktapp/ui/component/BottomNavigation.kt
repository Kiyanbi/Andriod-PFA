package com.foodventors.personalfinancemktapp.ui.component

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import com.foodventors.personalfinancemktapp.ui.component.CustomIcons
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.foodventors.personalfinancemktapp.navigation.AppScreen

/**
 * Data class representing a bottom navigation item
 */
data class BottomNavItem(
    val name: String,
    val route: String,
    val icon: ImageVector
)

/**
 * Bottom navigation component for the main app screens
 */
@Composable
fun BottomNavigation(navController: NavController) {
    val navItems = listOf(
        BottomNavItem(
            name = "Home",
            route = AppScreen.Dashboard.route,
            icon = Icons.Default.Home
        ),
        BottomNavItem(
            name = "Transactions",
            route = AppScreen.TransactionList.route,
            icon = Icons.Default.List
        ),
        BottomNavItem(
            name = "Add",
            route = AppScreen.AddTransaction.route,
            icon = Icons.Default.Add
        ),
        BottomNavItem(
            name = "Budget",
            route = AppScreen.Budget.route,
            icon = CustomIcons.PieChart
        ),
        BottomNavItem(
            name = "Profile",
            route = AppScreen.Profile.route,
            icon = Icons.Default.AccountCircle
        )
    )
    
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route
    
    NavigationBar {
        navItems.forEach { item ->
            NavigationBarItem(
                icon = { Icon(item.icon, contentDescription = item.name) },
                label = { Text(text = item.name) },
                selected = currentRoute == item.route,
                onClick = {
                    navController.navigate(item.route) {
                        // Pop up to the start destination of the graph to
                        // avoid building up a large stack of destinations
                        popUpTo(AppScreen.Dashboard.route) {
                            saveState = true
                        }
                        // Avoid multiple copies of the same destination when
                        // reselecting the same item
                        launchSingleTop = true
                        // Restore state when reselecting a previously selected item
                        restoreState = true
                    }
                }
            )
        }
    }
}