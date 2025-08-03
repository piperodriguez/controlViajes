package com.example.frodriguez.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.List // Puedes cambiar el ícono si quieres
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarColors
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.graphics.Color
import androidx.compose.material3.TopAppBarDefaults
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainMenuScreen(navController: NavController) {
    Scaffold(
        topBar = {
            // PASO 1: Cambiamos el título de la app.
            TopAppBar(
                title = { Text("Control de Viajes Vehiculos") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.DarkGray,
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White
                )
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
        ) {
            // PASO 2: Cambiamos el texto de la opción del menú.
            MenuOption(
                text = "Ver Historial de Viajes",
                onClick = { navController.navigate("listScreen") }
            )
            // Aquí podrías agregar más opciones en el futuro, como "Registrar Nuevo Viaje"
        }
    }
}

// Este Composable se mantiene igual, es reutilizable.
@Composable
fun MenuOption(text: String, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(imageVector = Icons.Default.List, contentDescription = null)
        Spacer(modifier = Modifier.width(16.dp))
        Text(text = text, fontSize = 20.sp, fontWeight = FontWeight.Medium)
    }
}