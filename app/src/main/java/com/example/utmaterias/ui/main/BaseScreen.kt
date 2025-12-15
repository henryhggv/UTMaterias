package com.example.utmaterias.ui.main

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.material3.ExperimentalMaterial3Api

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BaseScreen(

    title: String,
    onCuatrimestres: () -> Unit,
    onPerfil: () -> Unit,
    onCalendario: () -> Unit,
    onLogout: () -> Unit,
    content: @Composable () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(title) },
                actions = {
                    TextButton(onClick = onCuatrimestres) {
                        Text("Cuatrimestres")
                    }
                    TextButton(onClick = onPerfil) {
                        Text("Perfil")
                    }
                    TextButton(onClick = onCalendario) {
                        Text("Calendario")
                    }
                    TextButton(onClick = onLogout) {
                        Text("Salir")
                    }
                }
            )
        }
    ) { padding ->
        Surface(modifier = Modifier.padding(padding)) {
            content()
        }
    }
}
