package com.example.controlapp.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.controlapp.firebase.ActuatorControl
import com.example.controlapp.firebase.DeviceSensors
import com.example.controlapp.firebase.ReadFirebase
import androidx.compose.material3.Button

@Composable
fun ReviewDataScreen(navController: NavController) {
    val (sensors, loadingSensors, errorSensors) = ReadFirebase("device_sensors", DeviceSensors::class.java)
    val (actuators, loadingActuators, errorActuators) = ReadFirebase("actuator_control", ActuatorControl::class.java)

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        if (loadingSensors || loadingActuators) {
            Text("Cargando...")
        } else if (errorSensors != null || errorActuators != null) {
            Text("Error: ${errorSensors ?: errorActuators}")
        } else {
            Card(elevation = CardDefaults.cardElevation(defaultElevation = 8.dp), modifier = Modifier.padding(8.dp)) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Conexión: ${if (sensors?.connected == true) "Conectado" else "Desconectado"}")
                    Text("Aceleración: ${sensors?.acceleration}")
                    Text("Rotación: ${sensors?.rotation}")
                    Text("Postura: ${sensors?.posture}")
                    Text("Peso Izquierda: ${sensors?.weight_left}%")
                    Text("Peso Derecha: ${sensors?.weight_right}%")
                    Text("Batería: ${sensors?.battery_level}%")
                    Text("Buzzer: ${actuators?.buzzer_status}")
                }
            }
        }
        Button(onClick = { navController.popBackStack() }) {
            Text("Volver")
        }
    }
}