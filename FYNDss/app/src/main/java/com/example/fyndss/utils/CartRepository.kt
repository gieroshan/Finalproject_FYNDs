package com.example.fyndss.utils

import android.content.Context
import com.example.fyndss.models.Product

object CartRepository {
    private val cartItems = mutableListOf<Product>()
    
    fun initializeWithUser(context: Context, userId: String) {
        // Clear cart when user changes or logs in
        clearCart()
    }
    
    fun addToCart(product: Product) {
        cartItems.add(product)
    }
    
    fun removeFromCart(product: Product) {
        cartItems.remove(product)
    }
    
    fun getCartItems(): List<Product> {
        return cartItems.toList()
    }
    
    fun clearCart() {
        cartItems.clear()
    }
    
    fun getTotalPrice(): Double {
        return cartItems.sumOf { it.price }
    }
    
    fun isCartEmpty(): Boolean {
        return cartItems.isEmpty()
    }
}
