

package com.example.controlapp.firebase

data class DeviceSensors(
    var acceleration: Float = 0f,
    var rotation: Float = 0f,
    var posture: String = "normal",
    var weight_left: Int = 0,
    var weight_right: Int = 0,
    var battery_level: Int = 100,
    var connected: Boolean = true
) {
    constructor() : this(0f, 0f, "normal", 0, 0, 100, true)  // Empty constructor for Firebase
}