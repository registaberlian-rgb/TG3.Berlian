package com.example.tugas3.ui.Screen

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun DetailScreen(navController: NavController, nim: String, nama: String, email: String) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text("NIM: $nim")
        Text("Nama: $nama")
        Text("Email: $email")
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = { navController.popBackStack("login", inclusive = false) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Logout")
        }
    }
}