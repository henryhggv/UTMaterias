package com.example.utmaterias.ui.materia

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun InfoMateriaScreen() {

    Card(
        shape = RoundedCornerShape(24.dp),
        modifier = Modifier
            .fillMaxWidth()
            .padding(24.dp)
    ) {
        Column(Modifier.padding(24.dp)) {

            Text("Inglés IV", style = MaterialTheme.typography.titleLarge)
            Text("LIC. Luis Vega")

            Spacer(modifier = Modifier.height(16.dp))

            Text("• Pasado – 85%")
            Text("• Verbo To Be – 100%")
            Text("• Presente Continuo – 90%")
        }
    }
}
