package com.example.fyndss.activities

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.fyndss.R
import com.example.fyndss.adapters.ProductAdapter
import com.example.fyndss.utils.ProductRepository

class MyProductsActivity : AppCompatActivity() {
    
    private lateinit var rvProducts: RecyclerView
    private lateinit var tvEmpty: TextView
    private lateinit var productAdapter: ProductAdapter
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_my_products)
        
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "My Products"
        
        initViews()
        setupRecyclerView()
        loadProducts()
    }
    
    private fun initViews() {
        rvProducts = findViewById(R.id.rvProducts)
        tvEmpty = findViewById(R.id.tvEmpty)
    }
    
    private fun setupRecyclerView() {
        productAdapter = ProductAdapter(emptyList()) { product ->
            // Show product details
        }
        rvProducts.layoutManager = GridLayoutManager(this, 2)
        rvProducts.adapter = productAdapter
    }
    
    private fun loadProducts() {
        val products = ProductRepository.getAllProducts()
        if (products.isEmpty()) {
            tvEmpty.visibility = android.view.View.VISIBLE
            rvProducts.visibility = android.view.View.GONE
        } else {
            tvEmpty.visibility = android.view.View.GONE
            rvProducts.visibility = android.view.View.VISIBLE
            productAdapter = ProductAdapter(products) { product ->
                // Show product details
            }
            rvProducts.adapter = productAdapter
        }
    }
    
    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}
