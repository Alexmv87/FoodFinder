package com.example.foodfinder

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.foodfinder.ui.theme.FoodFinderTheme

class DetalleActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val restauranteId = intent.getIntExtra("restauranteId", 0)
        val categoria = intent.getIntExtra("categoria", 0)
        val nombre = intent.getStringExtra("producto") ?: ""

        val restaurante = Datos.porId(restauranteId)
        val producto = restaurante.productos(categoria).first { it.nombre == nombre }

        setContent {
            FoodFinderTheme {
                DetalleScreen(producto = producto, onAtras = { finish() })
            }
        }
    }
}

@Composable
fun DetalleScreen(producto: Producto, onAtras: () -> Unit) {
    Scaffold(
        topBar = { BarraSuperior(titulo = producto.nombre, onAtras = onAtras) }
        // sin "consulta": aquí no hay lista, entonces no aparece la lupa
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
        ) {
            Text(producto.nombre, fontSize = 26.sp)
            Spacer(Modifier.height(8.dp))
            Text("$%.2f".format(producto.precio), fontSize = 22.sp)
            Spacer(Modifier.height(16.dp))
            Text(producto.descripcion, fontSize = 18.sp)
        }
    }
}