package com.example.foodfinder

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.foodfinder.ui.theme.FoodFinderTheme

class RestauranteActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val restauranteId = intent.getIntExtra("restauranteId", 0)
        val pestanaInicial = intent.getIntExtra("pestana", 0)
        val restaurante = Datos.porId(restauranteId)

        setContent {
            FoodFinderTheme {
                RestauranteScreen(
                    restaurante = restaurante,
                    pestanaInicial = pestanaInicial,
                    onAtras = { finish() },
                    onProductoClick = { categoria, producto ->
                        val intent = Intent(this@RestauranteActivity, DetalleActivity::class.java)
                        intent.putExtra("restauranteId", restaurante.id)
                        intent.putExtra("categoria", categoria)
                        intent.putExtra("producto", producto.nombre)
                        startActivity(intent)
                    }
                )
            }
        }
    }
}

@Composable
fun RestauranteScreen(
    restaurante: Restaurante,
    pestanaInicial: Int,
    onAtras: () -> Unit,
    onProductoClick: (Int, Producto) -> Unit
) {
    var consulta by rememberSaveable { mutableStateOf("") }
    var pestana by rememberSaveable { mutableIntStateOf(pestanaInicial) }
    val titulos = listOf("Comida", "Bebidas", "Complementos")

    val lista = restaurante.productos(pestana).filter {
        it.nombre.contains(consulta, ignoreCase = true)
    }

    Scaffold(
        topBar = {
            Column {
                BarraSuperior(
                    titulo = restaurante.nombre,
                    onAtras = onAtras,
                    consulta = consulta,
                    onConsultaChange = { consulta = it }
                )
                TabRow(selectedTabIndex = pestana) {
                    titulos.forEachIndexed { indice, titulo ->
                        Tab(
                            selected = pestana == indice,
                            onClick = { pestana = indice },
                            text = { Text(titulo) }
                        )
                    }
                }
            }
        }
    ) { padding ->
        if (lista.isEmpty()) {
            Text("Sin resultados", modifier = Modifier.padding(padding).padding(16.dp))
        } else {
            LazyColumn(modifier = Modifier.padding(padding)) {
                items(lista) { producto ->
                    FilaProducto(producto) { onProductoClick(pestana, producto) }
                }
            }
        }
    }
}

@Composable
fun FilaProducto(producto: Producto, onClick: () -> Unit) {
    Column {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clickable(onClick = onClick)
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(producto.nombre, fontSize = 20.sp, modifier = Modifier.weight(1f))
            Text("$%.2f".format(producto.precio), fontSize = 18.sp)
        }
        HorizontalDivider()
    }
}