package com.example.fyndss.viewmodels

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.fyndss.models.Product

class ProductViewModel : ViewModel() {
    
    private val _selectedProduct = MutableLiveData<Product?>()
    val selectedProduct: LiveData<Product?> = _selectedProduct
    
    fun setSelectedProduct(product: Product) {
        _selectedProduct.value = product
    }
    
    fun clearSelectedProduct() {
        _selectedProduct.value = null
    }
}

