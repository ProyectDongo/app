package com.example.controlapp.firebase

import android.util.Log
import com.google.firebase.database.database

fun writeFirebase(
    field: String,
    value: Any,
    onSuccess: () -> Unit = {},
    onError: (String) -> Unit = {}
) {
    val database = com.google.firebase.Firebase.database
    val myRef = database.getReference(field)

    Log.d("FirebaseWrite", "Writing to: $field with value: $value")

    myRef.setValue(value)
        .addOnSuccessListener {
            Log.d("FirebaseWrite", "Write successful")
            onSuccess()
        }
        .addOnFailureListener { error ->
            Log.e("FirebaseWrite", "Write failed", error)
            onError("Error: ${error.message}")
        }
}