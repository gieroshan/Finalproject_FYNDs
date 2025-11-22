package com.example.fyndss.utils

import com.example.fyndss.R
import com.example.fyndss.models.Banner
import com.example.fyndss.models.Category
import com.example.fyndss.models.Product

object DataGenerator {
    
    fun getMockBanners(): List<Banner> {
        return listOf(
            Banner("1", "", "Special Offer"),
            Banner("2", "", "New Arrivals"),
            Banner("3", "", "Flash Sale")
        )
    }
    
    fun getMockCategories(): List<Category> {
        return listOf(
            Category("1", "Clothing", R.drawable.ic_category),
            Category("2", "Bags", R.drawable.ic_category),
            Category("3", "Toys", R.drawable.ic_category),
            Category("4", "Shoes", R.drawable.ic_category)
        )
    }
    
    fun getMockProducts(): List<Product> {
        return listOf(
            Product("1", "Vintage Denim Jacket", 450.0, "Second-hand vintage denim jacket in good condition", "Clothing"),
            Product("2", "Leather Backpack", 650.0, "Used leather backpack, perfect for everyday use", "Bags"),
            Product("3", "Teddy Bear", 250.0, "Soft teddy bear toy for kids", "Toys"),
            Product("4", "Canvas Sneakers", 350.0, "Comfortable canvas sneakers, size 8", "Shoes"),
            Product("5", "Summer Dress", 280.0, "Light summer dress, good condition", "Clothing"),
            Product("6", "Travel Bag", 550.0, "Medium-sized travel bag with wheels", "Bags"),
            Product("7", "Board Game", 320.0, "Popular board game, complete with pieces", "Toys"),
            Product("8", "Running Shoes", 480.0, "Used running shoes, size 9", "Shoes")
        )
    }
}

