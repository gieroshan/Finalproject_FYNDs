package com.example.fyndss.activities

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.fyndss.R
import com.example.fyndss.activities.MessengerActivity
import com.example.fyndss.models.Product
import com.example.fyndss.utils.CartRepository

class ProductDetailsActivity : AppCompatActivity() {
    private lateinit var ivProductImage: ImageView
    private lateinit var tvProductTitle: TextView
    private lateinit var tvProductPrice: TextView
    private lateinit var tvProductCategory: TextView
    private lateinit var tvProductDescription: TextView
    private lateinit var btnMessageSeller: Button
    private lateinit var btnAddToCart: Button
    private lateinit var btnBuyNow: Button
    
    private var currentProduct: Product? = null
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_product_details)
        
        initViews()
        loadProductData()
        setupClickListeners()
    }
    
    private fun initViews() {
        ivProductImage = findViewById(R.id.ivProductImage)
        tvProductTitle = findViewById(R.id.tvProductTitle)
        tvProductPrice = findViewById(R.id.tvProductPrice)
        tvProductCategory = findViewById(R.id.tvProductCategory)
        tvProductDescription = findViewById(R.id.tvProductDescription)
        btnMessageSeller = findViewById(R.id.btnMessageSeller)
        btnAddToCart = findViewById(R.id.btnAddToCart)
        btnBuyNow = findViewById(R.id.btnBuyNow)
    }
    
    private fun loadProductData() {
        val productId = intent.getStringExtra("product_id") ?: ""
        val productName = intent.getStringExtra("product_name") ?: ""
        val productPrice = intent.getDoubleExtra("product_price", 0.0)
        val productDescription = intent.getStringExtra("product_description") ?: ""
        val productCategory = intent.getStringExtra("product_category") ?: ""
        val sellerId = intent.getStringExtra("seller_id") ?: "seller_1"
        
        currentProduct = Product(
            id = productId,
            name = productName,
            price = productPrice,
            description = productDescription,
            category = productCategory,
            sellerId = sellerId
        )
        
        tvProductTitle.text = productName
        tvProductPrice.text = String.format("₱%.2f", productPrice)
        tvProductCategory.text = productCategory
        tvProductDescription.text = productDescription
        ivProductImage.setImageResource(R.drawable.bg_product_image_placeholder)
    }
    
    private fun setupClickListeners() {
        btnMessageSeller.setOnClickListener {
            currentProduct?.let { product ->
                val intent = Intent(this, MessengerActivity::class.java)
                intent.putExtra("seller_id", product.sellerId)
                intent.putExtra("seller_name", "Seller")
                startActivity(intent)
            }
        }
        
        btnAddToCart.setOnClickListener {
            currentProduct?.let { product ->
                CartRepository.addToCart(product)
                Toast.makeText(this, "Added to cart", Toast.LENGTH_SHORT).show()
            }
        }
        
        btnBuyNow.setOnClickListener {
            currentProduct?.let { product ->
                CartRepository.addToCart(product)
                Toast.makeText(this, "Added to cart. Please proceed to checkout.", Toast.LENGTH_SHORT).show()
                finish()
            }
        }
    }
}

