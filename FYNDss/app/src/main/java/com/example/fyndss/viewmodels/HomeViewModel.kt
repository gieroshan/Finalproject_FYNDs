package com.example.fyndss.viewmodels

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.fyndss.models.Banner
import com.example.fyndss.models.Category
import com.example.fyndss.models.Product
import com.example.fyndss.utils.DataGenerator
import com.example.fyndss.utils.ProductRepository

class HomeViewModel : ViewModel() {
    
    private val _banners = MutableLiveData<List<Banner>>()
    val banners: LiveData<List<Banner>> = _banners
    
    private val _categories = MutableLiveData<List<Category>>()
    val categories: LiveData<List<Category>> = _categories
    
    private val _products = MutableLiveData<List<Product>>()
    val products: LiveData<List<Product>> = _products
    
    private val _filteredProducts = MutableLiveData<List<Product>>()
    val filteredProducts: LiveData<List<Product>> = _filteredProducts
    
    init {
        loadData()
    }
    
    fun loadData() {
        _banners.value = DataGenerator.getMockBanners()
        _categories.value = DataGenerator.getMockCategories()
        val allProducts = ProductRepository.getAllProducts()
        _products.value = allProducts
        _filteredProducts.value = allProducts
    }
    
    fun searchProducts(query: String) {
        val filtered = ProductRepository.searchProducts(query)
        _filteredProducts.value = filtered
    }
    
    fun filterByCategory(category: String?) {
        if (category == null || category.isEmpty()) {
            _filteredProducts.value = _products.value
        } else {
            val filtered = _products.value?.filter { it.category.equals(category, ignoreCase = true) } ?: emptyList()
            _filteredProducts.value = filtered
        }
    }
    
    fun addProduct(product: Product) {
        ProductRepository.addProduct(product)
        val allProducts = ProductRepository.getAllProducts()
        _products.value = allProducts
        _filteredProducts.value = allProducts
    }
}

