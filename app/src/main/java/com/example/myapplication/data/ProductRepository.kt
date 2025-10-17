package com.example.myapplication.data

class ProductRepository {
    val productList = listOf(
            Product(
                id = 1,
                name = "Cimento Votoran",
                price = 28.90,
                description = "Saco de cimento de 50kg, ideal para rebocos e estruturas.",
                available = true
            ),
            Product(
                id = 2,
                name = "Areia Média Lavada",
                price = 95.50,
                description = "Metro cúbico de areia média, lavada e ensacada.",
                available = true
            ),
            Product(
                id = 3,
                name = "Brita N° 1",
                price = 110.00,
                description = "Metro cúbico de brita número 1 para concreto.",
                available = true
            ),
            Product(
                id = 4,
                name = "Tijolo Baiano 9 Furos",
                price = 750.00,
                description = "Milheiro de tijolo baiano 9 furos, 11.5x14x24cm.",
                available = false
            ),
        Product(
                id = 5,
                name = "Argamassa ACIII Quartzolit",
                price = 35.50,
                description = "Saco de 20kg de argamassa colante para áreas externas e piscinas.",
                available = true
            ),
            Product(
                id = 6,
                name = "Vergalhão GG50 10mm",
                price = 52.00,
                description = "Barra de vergalhão de 12 metros, 10mm (3/8'').",
                available = true
            ),
            Product(
                id = 7,
                name = "Telha Cerâmica Romana",
                price = 2.80,
                description = "Telha cerâmica modelo romana, vermelha.",
                available = true
            ),
            Product(
                id = 8,
                name = "Tinta Acrílica Branca Suvinil",
                price = 350.00,
                description = "Lata de 18L de tinta acrílica premium, acabamento fosco.",
                available = true
            ),
            Product(
                id = 9,
                name = "Cano PVC Esgoto 100mm",
                price = 38.90,
                description = "Barra de 6 metros de cano de PVC para esgoto, DN 100mm.",
                available = false
            ),
            Product(
                id = 10,
                name = "Janela de Alumínio",
                price = 450.00,
                description = "Janela de correr de alumínio branco, 1.00x1.20m, com vidro.",
                available = true
            )
        )
    fun getAll() = productList

    }
