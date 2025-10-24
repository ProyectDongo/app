package com.example.controlapp.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardElevation
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.controlapp.navigator.Routes
import androidx.compose.material3.CardDefaults // Asegúrate de tener este import
@Composable
fun HomeScreen(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Card(
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp), modifier = Modifier.padding(8.dp)) {
            Button(onClick = { navController.navigate(Routes.REVIEW) }, modifier = Modifier.padding(16.dp)) {
                Text("Revisar Datos")
            }
        }
        Card(
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp), modifier = Modifier.padding(8.dp)) {
            Button(onClick = { navController.navigate(Routes.SEND) }, modifier = Modifier.padding(16.dp)) {
                Text("Mandar Datos")
            }
        }
        Button(onClick = { navController.popBackStack() }) {
            Text("Volver")
        }
    }
}