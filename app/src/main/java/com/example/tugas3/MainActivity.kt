package com.example.tugas3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import com.example.tugas3.ui.Screen.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                val navController = rememberNavController()
                NavHost(
                    navController = navController,
                    startDestination = "login"
                ) {
                    composable("login") {
                        Login(navController)
                    }
                    composable("daftar") {
                        Daftar(navController)
                    }
                    composable(
                        "detail/{nim}/{nama}/{email}",
                        arguments = listOf(
                            navArgument("nim") { type = NavType.StringType },
                            navArgument("nama") { type = NavType.StringType },
                            navArgument("email") { type = NavType.StringType }
                        )
                    ) { backStackEntry ->
                        val nim = backStackEntry.arguments?.getString("nim") ?: ""
                        val nama = backStackEntry.arguments?.getString("nama") ?: ""
                        val email = backStackEntry.arguments?.getString("email") ?: ""
                        Detail(navController, nim, nama, email)
                    }
                }
            }
        }
    }
}