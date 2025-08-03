package com.example.frodriguez

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.frodriguez.screens.ListScreen
import com.example.frodriguez.screens.MainMenuScreen
import com.example.frodriguez.ui.theme.FrodriguezTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            FrodriguezTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    // ¡PUNTO CLAVE! Aquí llamamos a nuestro sistema de navegación.
                    AppNavigation()
                }
            }
        }
    }
}

@Composable
fun AppNavigation() {
    // 1. Crea el controlador de navegación
    val navController = rememberNavController()

    // 2. Define el "host" de navegación y las rutas
    NavHost(navController = navController, startDestination = "mainMenu") {

        // Ruta para la pantalla principal
        composable(route = "mainMenu") {
            // Llama al Composable desde el archivo screens/MainMenuScreen.kt
            MainMenuScreen(navController = navController)
        }

        // Ruta para la pantalla del listado
        composable(route = "listScreen") {
            // Llama al Composable desde el archivo screens/ListScreen.kt
            ListScreen(navController = navController)
        }
    }
}