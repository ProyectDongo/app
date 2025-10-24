package com.example.controlapp.firebase

data class ActuatorControl(
    var buzzer_status: String = "disconnected"
) {
    constructor() : this("disconnected")  // Empty constructor for Firebase
}
