package com.example.foodfinder

object Datos {
    val restaurantes = listOf(
        Restaurante(
            id=1,
            nombre = "Vips",
            comidas = listOf(
                Producto(
                    nombre = "Chilaquiles",
                    precio = 80.0,
                    descripcion = "Totopos con salsa de la casa y frijoles refritos"
                ),
                Producto(
                    nombre = "Chiles en nogada",
                    precio = 220.0,
                    descripcion = "Chile poblano relleno de picadillo, nogada y granada."
                )
            ),
            bebidas = listOf(
                Producto(
                    nombre = "Chocolate caliente",
                    precio = 55.0,
                    descripcion = "Chocolate de molino preparado con leche o agua."
                ),
                Producto(
                    nombre = "Agua de jamaica",
                    precio = 40.0,
                    descripcion = "Agua fresca de flor de jamaica, servida con hielo."
                )
            ),
            complementos = listOf(
                Producto(
                    nombre = "Pan dulce",
                    precio = 25.0,
                    descripcion = "Pieza de pan dulce tradicional de la casa."
                ),
                Producto(
                    nombre = "Frijoles refritos",
                    precio = 35.0,
                    descripcion = "Porción de frijoles refritos con queso fresco."
                )

            )

        ),
        Restaurante(
            id = 2,
            nombre = "la cueva de chucho",
            comidas = listOf(
                Producto(
                    nombre = "Taco al pastor",
                    precio = 30.0,
                    descripcion = "Carne de cerdo adobada con una pasta de achiote, chiles secos y especias, servido en pequeñas tortillas de maiz"
                ),
                Producto(
                    nombre = "Burrito",
                    precio = 70.0,
                    descripcion = "Ensadala de verduras con carne al gusto enrollada en tortilla grande de harina"
                )
            ),
            bebidas = listOf(
                Producto(
                    nombre = "Refresco",
                    precio = 25.0,
                    descripcion = "Bebida gaseosa de la familia Coca en presentación de 355 mililitros"
                ),
                Producto(
                    nombre = "Agua fresca",
                    precio = 50.0,
                    descripcion = "Agua de horchata o jamaica en presentación de un litro"
                )
            ),
            complementos = listOf(
                Producto(
                    nombre = "Pay de queso",
                    precio = 50.0,
                    descripcion = "Base crujiente hecha con galletas trituradasy relleno suave con queso crema, leche evaporada y huevos"
                ),
                Producto(
                    nombre = "Nieve",
                    precio = 30.0,
                    descripcion = "Helado de distintos sabores"
                )
            ),

        ),
        Restaurante(
            id = 3,
            nombre = "Salt Bae",
            comidas = listOf(
                Producto(
                    nombre = "Tomahawk",
                    precio = 5000.0,
                    descripcion = "Corte de carne con extraido del costillar de la res que conserva entre 12 a 30 cm del hueso de la costilla"
                ),
                Producto(
                    nombre = "Filet Mignon",
                    precio = 800.0,
                    descripcion = "corte de carne premium, extraído del extremo más estrecho y tierno del solomillo de la res"
                )
            ),
            bebidas = listOf(
                Producto(
                    nombre = "Vino tinto Vietti Barolo",
                    precio = 3000.0,
                    descripcion = "Copa de vino tinto italiano"
                ),
                Producto(
                    nombre = "Cerveza Sapporo",
                    precio = 250.0,
                    descripcion = "Cerveza dorada premium proveniente de Japón"
                )
            ),
            complementos = listOf(
                Producto(
                    nombre = "Tiramisú",
                    precio = 200.0,
                    descripcion = "postre frío italiano que se monta en capas alternas de bizcochos humedecidos en café espresso y crema suave"
                ),
                Producto(
                    nombre = "Cheesecake",
                    precio = 300.0,
                    descripcion = "Pastel de queso caracterizado por su relleno cremoso y suave, elaborado principalmente con queso crema"
                )
            )
        ),
        Restaurante(
            id = 4,
            nombre = "Burger King",
            comidas = listOf(
                Producto(
                    nombre = "Hamburguesa Sencilla",
                    precio = 80.0,
                    descripcion = "Hamburguesa con una porción de 70 gramos carne con lechuga, cebolla y jitomate acompañada de salsa catsup"
                ),
                Producto(
                    nombre = "Hamburguesa 1/4 de libra",
                    precio = 120.0,
                    descripcion = "Hamburguesa con una porción de 115 gramos carne con lechuga, cebolla y jitomate acompañada de salsa catsup"
                )
            ),
            bebidas = listOf(
                Producto(
                    nombre = "Refresco",
                    precio = 25.0,
                    descripcion = "Bebida gaseosa de la familia Coca en presentación de 355 mililitros"
                ),
                Producto(
                    nombre = "Agua fresca",
                    precio = 50.0,
                    descripcion = "Agua de horchata o jamaica en presentación de un litro"
                )
            ),
            complementos = listOf(
                Producto(
                    nombre = "Sundae Icecream",
                    precio = 50.0,
                    descripcion = "Helado cremoso de sabor fresa o chocolate"
                ),
                Producto(
                    nombre = "Pan Francés",
                    precio = 80.0,
                    descripcion = "Ricos y crujientes French Toast Sticks para complacer tu antojo dulce"
                )
            )
        ),
    )

    fun porId(id: Int): Restaurante = restaurantes.first { it.id == id }

}