package com.example.fakestoreapp.models

data class Product(
    val category: String,
    val description: String,
    val id: Int,
    val image: String,
    val price: Double,
    val rating: Rating,
    val title: String
)

val productList = listOf(
    Product(
        id = 1,
        title = "Sofá Esquinero Milano",
        price = 12999.0,
        description = "Sofá esquinero tapizado en tela antimanchas, estructura de madera sólida. Ideal para salas amplias. Disponible en gris, beige y café.",
        category = "salas",
        image = "https://fakestoreapi.com/img/81fPKd-2AYL._AC_SL1500_t.png",
        rating = Rating(rate = 4.5, count = 89)
    ),
    Product(
        id = 2,
        title = "Comedor Rústico 6 Personas",
        price = 8500.0,
        description = "Comedor de madera de pino tratada, incluye 6 sillas tapizadas. Estilo rústico moderno perfecto para el hogar.",
        category = "comedores",
        image = "https://fakestoreapi.com/img/71-3HjGNDUL._AC_SY879._SX._UX._SY._UY_t.png",
        rating = Rating(rate = 4.2, count = 134)
    )
)