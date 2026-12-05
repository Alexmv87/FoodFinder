package com.example.foodfinder

data class Producto(
    val nombre: String,
    val precio: Double,
    val descripcion: String
)

data class Restaurante(
    val id: Int,
    val nombre: String,
    val comidas: List<Producto>,
    val bebidas: List<Producto>,
    val complementos: List<Producto>
){
    fun productos(categoria: Int): List<Producto> = when (categoria){
            0-> comidas
            1-> bebidas
            else-> complementos
    }
}