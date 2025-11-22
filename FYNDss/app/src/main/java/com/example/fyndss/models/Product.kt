package com.example.fyndss.models

data class Product(
    val id: String,
    val name: String,
    val price: Double,
    val description: String,
    val category: String,
    val imageUrl: String = "",
    val sellerId: String = ""
)

