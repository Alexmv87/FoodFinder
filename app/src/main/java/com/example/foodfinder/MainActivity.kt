package com.example.foodfinder

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.foodfinder.ui.theme.FoodFinderTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FoodFinderTheme {
                ListaRestaurantesScreen { restaurante, pestana ->
                    val intent = Intent(this@MainActivity, RestauranteActivity::class.java)
                    intent.putExtra("restauranteId", restaurante.id)
                    intent.putExtra("pestana", pestana)
                    startActivity(intent)
                }
            }
        }
    }
}

@Composable
fun ListaRestaurantesScreen(onAbrir: (Restaurante, Int) -> Unit) {
    var consulta by rememberSaveable { mutableStateOf("") }
    val filtrados = Datos.restaurantes.filter {
        it.nombre.contains(consulta, ignoreCase = true)
    }

    Scaffold(
        topBar = {
            BarraSuperior(
                titulo = "Restaurantes",
                consulta = consulta,
                onConsultaChange = { consulta = it }
            )
        }
    ) { padding ->
        if (filtrados.isEmpty()) {
            Text("Sin resultados", modifier = Modifier.padding(padding).padding(16.dp))
        } else {
            LazyColumn(modifier = Modifier.padding(padding)) {
                items(filtrados) { restaurante ->
                    FilaRestaurante(restaurante) { pestana -> onAbrir(restaurante, pestana) }
                }
            }
        }
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun FilaRestaurante(restaurante: Restaurante, onAbrir: (Int) -> Unit) {
    var menuAbierto by remember { mutableStateOf(false) }

    Column {
        Box {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .combinedClickable(
                        onClick = { onAbrir(0) },                 // toque normal: abre en Comida
                        onLongClick = { menuAbierto = true }      // toque largo: menú contextual
                    )
                    .padding(start = 16.dp, top = 4.dp, bottom = 4.dp, end = 4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = restaurante.nombre,
                    fontSize = 20.sp,
                    modifier = Modifier.weight(1f)
                )
                IconButton(onClick = { menuAbierto = true }) {
                    Icon(Icons.Default.MoreVert, contentDescription = "Opciones")
                }
            }

            DropdownMenu(expanded = menuAbierto, onDismissRequest = { menuAbierto = false }) {
                DropdownMenuItem(text = { Text("Comida") },
                    onClick = { menuAbierto = false; onAbrir(0) })
                DropdownMenuItem(text = { Text("Bebida") },
                    onClick = { menuAbierto = false; onAbrir(1) })
                DropdownMenuItem(text = { Text("Complementos") },
                    onClick = { menuAbierto = false; onAbrir(2) })
            }
        }
        HorizontalDivider()
    }
}