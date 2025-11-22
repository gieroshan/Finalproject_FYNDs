package com.example.fyndss.utils

import com.example.fyndss.models.Product

object ProductRepository {
    private val products = mutableListOf<Product>()
    
    init {
        products.addAll(DataGenerator.getMockProducts())
    }
    
    fun getAllProducts(): List<Product> {
        return products.toList()
    }
    
    fun addProduct(product: Product) {
        products.add(0, product)
    }
    
    fun searchProducts(query: String): List<Product> {
        if (query.isEmpty()) {
            return getAllProducts()
        }
        return products.filter {
            it.name.contains(query, ignoreCase = true) ||
            it.description.contains(query, ignoreCase = true) ||
            it.category.contains(query, ignoreCase = true)
        }
    }
}

