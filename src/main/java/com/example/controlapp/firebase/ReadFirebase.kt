package com.example.controlapp.firebase
import kotlinx.coroutines.awaitCancellation
import android.util.Log
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.ValueEventListener
import com.google.firebase.database.database

@Composable
fun <T> ReadFirebase(
    field: String,
    valueType: Class<T>
): Triple<T?, Boolean, String?> {
    var currentValue by remember { mutableStateOf<T?>(null) }
    var isLoading by remember { mutableStateOf(true) }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    val database = com.google.firebase.Firebase.database
    val myRef = database.getReference(field)

    LaunchedEffect(field) {
        val valueEventListener = object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                try {
                    val value = snapshot.getValue(valueType)
                    currentValue = value
                    isLoading = false
                    errorMessage = null
                    Log.d("FirebaseRead", "Data read: $value")
                } catch (e: Exception) {
                    errorMessage = "Error parsing: ${e.message}"
                    isLoading = false
                }
            }

            override fun onCancelled(error: DatabaseError) {
                errorMessage = "Error: ${error.message}"
                isLoading = false
                Log.e("FirebaseRead", "Read failed", error.toException())
            }
        }

        myRef.addValueEventListener(valueEventListener)
        awaitCancellation()  // Keeps listener active
    }

    return Triple(currentValue, isLoading, errorMessage)
}
