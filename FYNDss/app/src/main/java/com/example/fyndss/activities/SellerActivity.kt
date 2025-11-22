package com.example.fyndss.activities

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.example.fyndss.R
import com.example.fyndss.utils.ProductRepository
import com.example.fyndss.viewmodels.SellerViewModel
import com.google.android.material.textfield.TextInputEditText

class SellerActivity : AppCompatActivity() {
    
    private lateinit var sellerViewModel: SellerViewModel
    private lateinit var ivProductImage: ImageView
    private lateinit var btnSelectImage: Button
    private lateinit var etItemName: TextInputEditText
    private lateinit var etItemPrice: TextInputEditText
    private lateinit var etItemCategory: TextInputEditText
    private lateinit var etItemDescription: TextInputEditText
    private lateinit var etSellerAddress: TextInputEditText
    private lateinit var etSellerMessage: TextInputEditText
    private lateinit var btnPublish: Button
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_seller)
        
        sellerViewModel = ViewModelProvider(this)[SellerViewModel::class.java]
        
        initViews()
        setupClickListeners()
    }
    
    private fun initViews() {
        ivProductImage = findViewById(R.id.ivProductImage)
        btnSelectImage = findViewById(R.id.btnSelectImage)
        etItemName = findViewById(R.id.etItemName)
        etItemPrice = findViewById(R.id.etItemPrice)
        etItemCategory = findViewById(R.id.etItemCategory)
        etItemDescription = findViewById(R.id.etItemDescription)
        etSellerAddress = findViewById(R.id.etSellerAddress)
        etSellerMessage = findViewById(R.id.etSellerMessage)
        btnPublish = findViewById(R.id.btnPublish)
    }
    
    private fun setupClickListeners() {
        btnSelectImage.setOnClickListener {
            // Image picker functionality - placeholder for now
            Toast.makeText(this, getString(R.string.select_image), Toast.LENGTH_SHORT).show()
        }
        
        btnPublish.setOnClickListener {
            val name = etItemName.text?.toString()?.trim() ?: ""
            val priceStr = etItemPrice.text?.toString()?.trim() ?: ""
            val category = etItemCategory.text?.toString()?.trim() ?: ""
            val description = etItemDescription.text?.toString()?.trim() ?: ""
            val sellerAddress = etSellerAddress.text?.toString()?.trim() ?: ""
            val sellerMessage = etSellerMessage.text?.toString()?.trim() ?: ""
            
            val validCategories = listOf("Clothing", "Bags", "Toys", "Shoes")
            
            if (name.isEmpty() || priceStr.isEmpty() || category.isEmpty() || description.isEmpty() || sellerAddress.isEmpty()) {
                Toast.makeText(this, getString(R.string.error), Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            
            if (!validCategories.contains(category)) {
                Toast.makeText(this, "Category must be: Clothing, Bags, Toys, or Shoes", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            
            val price = try {
                priceStr.toDouble()
            } catch (e: NumberFormatException) {
                Toast.makeText(this, getString(R.string.error), Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            
            if (price >= 1000) {
                Toast.makeText(this, "Price must be below 1000 pesos", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            
            val product = sellerViewModel.createProduct(name, price, description, category)
            ProductRepository.addProduct(product)
            
            Toast.makeText(this, getString(R.string.publish), Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}

