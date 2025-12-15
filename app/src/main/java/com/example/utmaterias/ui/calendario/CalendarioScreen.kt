package com.example.utmaterias.ui.calendario

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.material3.ExperimentalMaterial3Api
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CalendarioScreen() {

    val datePickerState = rememberDatePickerState()
    var selectedDate by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(24.dp)
    ) {

        Text(
            text = "Calendario Académico",
            style = MaterialTheme.typography.titleMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        DatePicker(
            state = datePickerState,
            showModeToggle = false
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                datePickerState.selectedDateMillis?.let { millis ->
                    val formatter = SimpleDateFormat("dd / MM / yyyy", Locale.getDefault())
                    selectedDate = formatter.format(Date(millis))
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Confirmar fecha")
        }

        if (selectedDate.isNotEmpty()) {
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "Fecha seleccionada: $selectedDate",
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}

