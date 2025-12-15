package com.example.utmaterias

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.utmaterias.ui.login.LoginScreen
import com.example.utmaterias.ui.cuatrimestres.CuatrimestresScreen
import com.example.utmaterias.ui.materias.MateriasScreen
import com.example.utmaterias.ui.materia.InfoMateriaScreen
import com.example.utmaterias.ui.perfil.PerfilScreen
import com.example.utmaterias.ui.calendario.CalendarioScreen
import com.example.utmaterias.ui.main.BaseScreen
import com.example.utmaterias.ui.theme.UTMateriasTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            UTMateriasTheme {
                AppNavigation()
            }
        }
    }
}

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "login"
    ) {

        // 🔐 LOGIN
        composable("login") {
            LoginScreen {
                navController.navigate("cuatrimestres") {
                    popUpTo("login") { inclusive = true }
                }
            }
        }

        // 📚 CUATRIMESTRES
        composable("cuatrimestres") {
            BaseScreen(
                title = "Cuatrimestres",
                onCuatrimestres = { /* ya estás aquí */ },
                onPerfil = { navController.navigate("perfil") },
                onCalendario = { navController.navigate("calendario") },
                onLogout = {
                    navController.navigate("login") {
                        popUpTo("cuatrimestres") { inclusive = true }
                    }
                }
            ) {
                CuatrimestresScreen {
                    navController.navigate("materias")
                }
            }
        }

        // 📖 MATERIAS
        composable("materias") {
            BaseScreen(
                title = "Materias",
                onCuatrimestres = { navController.navigate("cuatrimestres") },
                onPerfil = { navController.navigate("perfil") },
                onCalendario = { navController.navigate("calendario") },
                onLogout = {
                    navController.navigate("login") {
                        popUpTo("cuatrimestres") { inclusive = true }
                    }
                }
            ) {
                MateriasScreen {
                    navController.navigate("infoMateria")
                }
            }
        }

        // 📝 INFO MATERIA
        composable("infoMateria") {
            BaseScreen(
                title = "Información de la materia",
                onCuatrimestres = { navController.navigate("cuatrimestres") },
                onPerfil = { navController.navigate("perfil") },
                onCalendario = { navController.navigate("calendario") },
                onLogout = {
                    navController.navigate("login") {
                        popUpTo("cuatrimestres") { inclusive = true }
                    }
                }
            ) {
                InfoMateriaScreen()
            }
        }

        // 👤 PERFIL
        composable("perfil") {
            BaseScreen(
                title = "Perfil",
                onCuatrimestres = { navController.navigate("cuatrimestres") },
                onPerfil = { /* ya estás aquí */ },
                onCalendario = { navController.navigate("calendario") },
                onLogout = {
                    navController.navigate("login") {
                        popUpTo("cuatrimestres") { inclusive = true }
                    }
                }
            ) {
                PerfilScreen()
            }
        }

        // 📅 CALENDARIO
        composable("calendario") {
            BaseScreen(
                title = "Calendario",
                onCuatrimestres = { navController.navigate("cuatrimestres") },
                onPerfil = { navController.navigate("perfil") },
                onCalendario = { /* ya estás aquí */ },
                onLogout = {
                    navController.navigate("login") {
                        popUpTo("cuatrimestres") { inclusive = true }
                    }
                }
            ) {
                CalendarioScreen()
            }
        }
    }
}
