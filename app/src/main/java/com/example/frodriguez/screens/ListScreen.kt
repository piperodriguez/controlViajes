package com.example.frodriguez.screens
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.material3.TopAppBarDefaults
import androidx.navigation.NavController

// Esta será la estructura para cada registro de viaje.
data class Viaje(val fecha: String, val descripcion: String, val ruta: String)

// PASO 2: Creamos una lista de ejemplo con datos de tus archivos.
fun getHistorialDeViajes(): List<Viaje> {
    return listOf(
        Viaje(fecha = "25/08/23", descripcion = "Viaje Normal", ruta = "Origen - Destino"),
        Viaje(fecha = "26/08/23", descripcion = "Viaje Normal", ruta = "Origen - Destino"),
        Viaje(fecha = "29/08/23", descripcion = "Segundo Viaje", ruta = "Origen - Destino"),
        Viaje(fecha = "30/08/23", descripcion = "Viaje Normal", ruta = "Origen - Destino")
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListScreen(navController: NavController) {
    Scaffold(
        topBar = {
            TopAppBar(
                // PASO 3: Cambiamos el título de la barra superior.
                title = { Text("Historial de Viajes") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Volver"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.DarkGray,
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White
                )
            )
        }
    ) { innerPadding ->
        // Usamos la nueva función para obtener los datos de los viajes.
        val historialViajes = getHistorialDeViajes()
        LazyColumn(
            modifier = Modifier.padding(innerPadding)
        ) {
            items(historialViajes) { viaje ->
                // Usamos el nuevo Composable para dibujar cada fila de viaje.
                ViajeRow(viaje = viaje)
            }
        }
    }
}

// PASO 4: Renombramos "PlatoRow" a "ViajeRow".
// Este Composable define cómo se ve cada elemento en la lista.
@Composable
fun ViajeRow(viaje: Viaje) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp, horizontal = 16.dp)
    ) {
        Column {
            Text(
                text = viaje.fecha,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = viaje.descripcion,
                fontSize = 14.sp,
                color = Color.Gray
            )
        }
    }
}