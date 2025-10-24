package com.example.controlapp.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.controlapp.firebase.ActuatorControl
import com.example.controlapp.firebase.DeviceSensors
import com.example.controlapp.firebase.writeFirebase

@Composable
fun SendDataScreen(navController: NavController) {
    var acceleration by remember { mutableStateOf("0.0") }
    var rotation by remember { mutableStateOf("0.0") }
    var posture by remember { mutableStateOf("normal") }
    var weightLeft by remember { mutableStateOf("50") }
    var weightRight by remember { mutableStateOf("50") }
    var batteryLevel by remember { mutableStateOf("100") }
    var connected by remember { mutableStateOf(true) }
    var buzzerStatus by remember { mutableStateOf("disconnected") }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        OutlinedTextField(value = acceleration, onValueChange = { acceleration = it }, label = { Text("Aceleración") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number))
        OutlinedTextField(value = rotation, onValueChange = { rotation = it }, label = { Text("Rotación") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number))
        OutlinedTextField(value = posture, onValueChange = { posture = it }, label = { Text("Postura") })
        Row {
            OutlinedTextField(value = weightLeft, onValueChange = { weightLeft = it }, label = { Text("Peso Izq") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number))
            OutlinedTextField(value = weightRight, onValueChange = { weightRight = it }, label = { Text("Peso Der") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number))
        }
        OutlinedTextField(value = batteryLevel, onValueChange = { batteryLevel = it }, label = { Text("Batería (0-100)") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("Conectado: ")
            Switch(checked = connected, onCheckedChange = { connected = it })
        }
        OutlinedTextField(value = buzzerStatus, onValueChange = { buzzerStatus = it }, label = { Text("Buzzer (connected/disconnected/sounding)") })

        Button(onClick = {
            val sensors = DeviceSensors(
                acceleration.toFloatOrNull() ?: 0f,
                rotation.toFloatOrNull() ?: 0f,
                posture,
                weightLeft.toIntOrNull() ?: 0,
                weightRight.toIntOrNull() ?: 0,
                batteryLevel.toIntOrNull() ?: 100,
                connected
            )
            writeFirebase("device_sensors", sensors)

            val actuators = ActuatorControl(buzzerStatus)
            writeFirebase("actuator_control", actuators)
        }) {
            Text("Enviar Datos")
        }
        Button(onClick = { navController.popBackStack() }) {
            Text("Volver")
        }
    }
}