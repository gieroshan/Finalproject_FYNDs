package com.example.fyndss.activities

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.fyndss.R
import com.example.fyndss.adapters.ProductAdapter

class MyOrdersActivity : AppCompatActivity() {
    
    private lateinit var rvOrders: RecyclerView
    private lateinit var tvEmpty: TextView
    private lateinit var productAdapter: ProductAdapter
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_my_orders)
        
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "My Orders"
        
        initViews()
        setupRecyclerView()
        loadOrders()
    }
    
    private fun initViews() {
        rvOrders = findViewById(R.id.rvOrders)
        tvEmpty = findViewById(R.id.tvEmpty)
    }
    
    private fun setupRecyclerView() {
        productAdapter = ProductAdapter(emptyList()) { product ->
            // Show order details
        }
        rvOrders.layoutManager = LinearLayoutManager(this)
        rvOrders.adapter = productAdapter
    }
    
    private fun loadOrders() {
        // For now, show empty orders
        tvEmpty.visibility = android.view.View.VISIBLE
        rvOrders.visibility = android.view.View.GONE
    }
    
    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}
