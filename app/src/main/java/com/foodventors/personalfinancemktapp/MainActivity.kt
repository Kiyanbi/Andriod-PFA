package com.foodventors.personalfinancemktapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.rememberNavController
import com.foodventors.personalfinancemktapp.navigation.AppScreen
import com.foodventors.personalfinancemktapp.ui.component.AppScaffold
import com.foodventors.personalfinancemktapp.ui.theme.PersonalFinanceMktAppTheme
import com.google.firebase.FirebaseApp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Initialize Firebase
        FirebaseApp.initializeApp(this)
        
        enableEdgeToEdge()
        setContent {
            PersonalFinanceMktAppTheme {
                val navController = rememberNavController()
                AppScaffold(
                    navController = navController,
                    startDestination = AppScreen.Login.route
                )
            }
        }
    }
}