package com.example.utmaterias.ui.historial

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun HistorialScreen(modifier: Modifier = Modifier) {

    val materias = listOf(
        "Inglés" to 90,
        "App Móvil" to 95,
        "Estructura de Datos" to 88
    )

    LazyColumn(
        modifier = modifier.padding(16.dp)
    ) {
        items(materias) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp)
            ) {
                Column(Modifier.padding(16.dp)) {
                    Text(text = it.first)
                    Text(text = "Calificación: ${it.second}")
                }
            }
        }
    }
}
