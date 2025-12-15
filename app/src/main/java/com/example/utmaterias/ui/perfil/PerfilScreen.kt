package com.example.utmaterias.ui.perfil

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun PerfilScreen() {

    Card(
        shape = RoundedCornerShape(24.dp),
        modifier = Modifier
            .fillMaxWidth()
            .padding(24.dp)
    ) {
        Column(Modifier.padding(24.dp)) {

            Text("Información Personal", style = MaterialTheme.typography.titleMedium)

            Spacer(modifier = Modifier.height(12.dp))

            Text("Nombre: Rigoberto Vega")
            Text("Matrícula: 20231234")
            Text("Carrera: TIC")
            Text("Grupo: TIC-4A")

            Spacer(modifier = Modifier.height(16.dp))

            Text("Promedio: 9.1")
            Text("Estado: Exelente")
        }
    }
}
