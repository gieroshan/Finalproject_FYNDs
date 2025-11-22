package com.example.fyndss.viewmodels

import androidx.lifecycle.ViewModel
import com.example.fyndss.models.Product
import java.util.UUID

class SellerViewModel : ViewModel() {
    
    fun createProduct(
        name: String,
        price: Double,
        description: String,
        category: String,
        imageUrl: String = ""
    ): Product {
        return Product(
            id = UUID.randomUUID().toString(),
            name = name,
            price = price,
            description = description,
            category = category,
            imageUrl = imageUrl,
            sellerId = ""
        )
    }
}

