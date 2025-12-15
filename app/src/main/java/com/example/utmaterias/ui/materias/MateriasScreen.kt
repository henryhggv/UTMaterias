package com.example.utmaterias.ui.materias

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun MateriasScreen(onMateria: () -> Unit) {

    val materias = listOf(
        "Inglés IV",
        "Análisis",
        "Ética Profesional",
        "App Móvil",
        "Estructura de Datos"
    )

    LazyColumn(Modifier.padding(16.dp)) {
        items(materias) {
            Card(
                shape = RoundedCornerShape(20.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                onClick = onMateria
            ) {
                Column(Modifier.padding(16.dp)) {
                    Text(it, style = MaterialTheme.typography.titleMedium)
                    Text("LIC. Luis Vega")
                }
            }
        }
    }
}
