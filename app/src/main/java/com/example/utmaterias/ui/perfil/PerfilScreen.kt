package com.example.utmaterias.ui.perfil

import android.content.Context
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PerfilScreen() {

    val context = LocalContext.current
    val prefs = context.getSharedPreferences("perfil_prefs", Context.MODE_PRIVATE)

    // Datos personales (cargados desde SharedPreferences)
    var nombre by remember { mutableStateOf(prefs.getString("nombre", "María López")!!) }
    var genero by remember { mutableStateOf(prefs.getString("genero", "Mujer")!!) }
    var curp by remember { mutableStateOf(prefs.getString("curp", "LOPM010101HMCRRRA1")!!) }
    var nss by remember { mutableStateOf(prefs.getString("nss", "12345678901")!!) }
    var telefono by remember { mutableStateOf(prefs.getString("telefono", "4431234567")!!) }
    var correo by remember { mutableStateOf(prefs.getString("correo", "maria.lopez@utm.edu.mx")!!) }

    // Domicilio
    var calle by remember { mutableStateOf(prefs.getString("calle", "Av. Universidad #123")!!) }
    var colonia by remember { mutableStateOf(prefs.getString("colonia", "Centro")!!) }
    var ciudad by remember { mutableStateOf(prefs.getString("ciudad", "Morelia")!!) }
    var codigoPostal by remember { mutableStateOf(prefs.getString("cp", "58000")!!) }

    var editando by remember { mutableStateOf(false) }
    var generoExpandido by remember { mutableStateOf(false) }

    Card(
        shape = RoundedCornerShape(24.dp),
        modifier = Modifier
            .fillMaxWidth()
            .padding(24.dp)
    ) {
        Column(Modifier.padding(24.dp)) {

            Text("Perfil del Alumno", style = MaterialTheme.typography.titleMedium)

            Spacer(modifier = Modifier.height(16.dp))

            if (editando) {

                OutlinedTextField(nombre, { nombre = it }, label = { Text("Nombre completo") }, modifier = Modifier.fillMaxWidth())
                Spacer(Modifier.height(8.dp))

                ExposedDropdownMenuBox(
                    expanded = generoExpandido,
                    onExpandedChange = { generoExpandido = !generoExpandido }
                ) {
                    OutlinedTextField(
                        value = genero,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Género") },
                        modifier = Modifier.menuAnchor().fillMaxWidth()
                    )
                    ExposedDropdownMenu(
                        expanded = generoExpandido,
                        onDismissRequest = { generoExpandido = false }
                    ) {
                        DropdownMenuItem(text = { Text("Hombre") }, onClick = {
                            genero = "Hombre"; generoExpandido = false
                        })
                        DropdownMenuItem(text = { Text("Mujer") }, onClick = {
                            genero = "Mujer"; generoExpandido = false
                        })
                    }
                }

                Spacer(Modifier.height(8.dp))
                OutlinedTextField(curp, { curp = it }, label = { Text("CURP") }, modifier = Modifier.fillMaxWidth())
                Spacer(Modifier.height(8.dp))
                OutlinedTextField(nss, { nss = it }, label = { Text("NSS") }, modifier = Modifier.fillMaxWidth())
                Spacer(Modifier.height(8.dp))
                OutlinedTextField(telefono, { telefono = it }, label = { Text("Teléfono") }, modifier = Modifier.fillMaxWidth())
                Spacer(Modifier.height(8.dp))
                OutlinedTextField(correo, { correo = it }, label = { Text("Correo") }, modifier = Modifier.fillMaxWidth())

                Spacer(Modifier.height(16.dp))
                Text("Domicilio", style = MaterialTheme.typography.titleSmall)

                Spacer(Modifier.height(8.dp))
                OutlinedTextField(calle, { calle = it }, label = { Text("Calle") }, modifier = Modifier.fillMaxWidth())
                Spacer(Modifier.height(8.dp))
                OutlinedTextField(colonia, { colonia = it }, label = { Text("Colonia") }, modifier = Modifier.fillMaxWidth())
                Spacer(Modifier.height(8.dp))
                OutlinedTextField(ciudad, { ciudad = it }, label = { Text("Ciudad") }, modifier = Modifier.fillMaxWidth())
                Spacer(Modifier.height(8.dp))
                OutlinedTextField(codigoPostal, { codigoPostal = it }, label = { Text("Código Postal") }, modifier = Modifier.fillMaxWidth())

                Spacer(Modifier.height(20.dp))

                Button(
                    onClick = {
                        guardarPerfil(
                            context,
                            nombre, genero, curp, nss,
                            telefono, correo,
                            calle, colonia, ciudad, codigoPostal
                        )
                        editando = false
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Guardar cambios")
                }

            } else {

                Text("Nombre: $nombre")
                Text("Género: $genero")
                Text("CURP: $curp")
                Text("NSS: $nss")
                Text("Teléfono: $telefono")
                Text("Correo: $correo")

                Spacer(Modifier.height(12.dp))
                Text("Domicilio:")
                Text("Calle: $calle")
                Text("Colonia: $colonia")
                Text("Ciudad: $ciudad")
                Text("CP: $codigoPostal")

                Spacer(Modifier.height(16.dp))

                OutlinedButton(
                    onClick = { editando = true },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Editar perfil")
                }
            }
        }
    }
}

fun guardarPerfil(
    context: Context,
    nombre: String,
    genero: String,
    curp: String,
    nss: String,
    telefono: String,
    correo: String,
    calle: String,
    colonia: String,
    ciudad: String,
    cp: String
) {
    val prefs = context.getSharedPreferences("perfil_prefs", Context.MODE_PRIVATE)
    prefs.edit().apply {
        putString("nombre", nombre)
        putString("genero", genero)
        putString("curp", curp)
        putString("nss", nss)
        putString("telefono", telefono)
        putString("correo", correo)
        putString("calle", calle)
        putString("colonia", colonia)
        putString("ciudad", ciudad)
        putString("cp", cp)
        apply()
    }
}

