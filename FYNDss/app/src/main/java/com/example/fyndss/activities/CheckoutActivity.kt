package com.example.fyndss.activities

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.content.SharedPreferences
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.telephony.SmsManager
import android.widget.Button
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.fyndss.R
import com.example.fyndss.adapters.ProductAdapter
import com.example.fyndss.utils.CartRepository
import com.example.fyndss.utils.Constants
import com.google.android.material.textfield.TextInputEditText

class CheckoutActivity : AppCompatActivity() {
    
    private lateinit var rvCheckoutItems: RecyclerView
    private lateinit var etAddress: TextInputEditText
    private lateinit var rgPaymentMethod: RadioGroup
    private lateinit var rbOnlinePayment: RadioButton
    private lateinit var rbCashOnDelivery: RadioButton
    private lateinit var tvTotal: TextView
    private lateinit var btnPlaceOrder: Button
    private lateinit var productAdapter: ProductAdapter
    private lateinit var sharedPreferences: SharedPreferences
    
    private val CHANNEL_ID = "checkout_notification"
    private val NOTIFICATION_ID = 1
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_checkout)
        
        sharedPreferences = getSharedPreferences(Constants.SHARED_PREFS_NAME, MODE_PRIVATE)
        
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Checkout"
        
        createNotificationChannel()
        
        initViews()
        setupRecyclerView()
        loadCheckoutData()
        setupClickListeners()
    }
    
    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val name = "Order Notifications"
            val descriptionText = "Notifications for order updates"
            val importance = NotificationManager.IMPORTANCE_DEFAULT
            val channel = NotificationChannel(CHANNEL_ID, name, importance).apply {
                description = descriptionText
            }
            val notificationManager: NotificationManager =
                getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            notificationManager.createNotificationChannel(channel)
        }
    }
    
    private fun initViews() {
        rvCheckoutItems = findViewById(R.id.rvCheckoutItems)
        etAddress = findViewById(R.id.etAddress)
        rgPaymentMethod = findViewById(R.id.rgPaymentMethod)
        rbOnlinePayment = findViewById(R.id.rbOnlinePayment)
        rbCashOnDelivery = findViewById(R.id.rbCashOnDelivery)
        tvTotal = findViewById(R.id.tvTotal)
        btnPlaceOrder = findViewById(R.id.btnPlaceOrder)
    }
    
    private fun setupRecyclerView() {
        productAdapter = ProductAdapter(emptyList()) { product ->
            // Product click handled in checkout
        }
        rvCheckoutItems.layoutManager = LinearLayoutManager(this)
        rvCheckoutItems.adapter = productAdapter
    }
    
    private fun loadCheckoutData() {
        val cartItems = CartRepository.getCartItems()
        if (cartItems.isEmpty()) {
            Toast.makeText(this, "Cart is empty", Toast.LENGTH_SHORT).show()
            finish()
            return
        }
        
        // Load saved address if available
        val savedAddress = sharedPreferences.getString(Constants.KEY_USER_ADDRESS, "")
        if (savedAddress != null && savedAddress.isNotEmpty()) {
            etAddress.setText(savedAddress)
        }
        
        productAdapter = ProductAdapter(cartItems) { product ->
            // Product click handled in checkout
        }
        rvCheckoutItems.adapter = productAdapter
        
        val total = CartRepository.getTotalPrice()
        tvTotal.text = String.format("₱%.2f", total)
        
        // Default to Cash on Delivery
        rbCashOnDelivery.isChecked = true
    }
    
    private fun setupClickListeners() {
        btnPlaceOrder.setOnClickListener {
            val address = etAddress.text?.toString()?.trim() ?: ""
            
            if (address.isEmpty()) {
                Toast.makeText(this, "Please enter your delivery address", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            
            val paymentMethod = if (rbOnlinePayment.isChecked) {
                "Online Payment"
            } else {
                "Cash on Delivery"
            }
            
            val total = CartRepository.getTotalPrice()
            val itemCount = CartRepository.getCartItems().size
            
            // Save address
            sharedPreferences.edit().putString(Constants.KEY_USER_ADDRESS, address).apply()
            
            // Show success dialog
            showCheckoutSuccessDialog(paymentMethod, total, itemCount, address)
            
            // Send SMS notification
            sendSMSNotification(paymentMethod, total)
            
            // Show push notification
            showNotification(paymentMethod, total, itemCount)
            
            // Clear cart
            CartRepository.clearCart()
        }
    }
    
    private fun showCheckoutSuccessDialog(paymentMethod: String, total: Double, itemCount: Int, address: String) {
        AlertDialog.Builder(this)
            .setTitle("Order Confirmed!")
            .setMessage("Your order has been placed successfully!\n\n" +
                    "Items: $itemCount\n" +
                    "Total: ₱${String.format("%.2f", total)}\n" +
                    "Payment: $paymentMethod\n" +
                    "Delivery Address: $address\n\n" +
                    "You will receive a confirmation message shortly.")
            .setPositiveButton("OK") { _, _ ->
                finish()
            }
            .setCancelable(false)
            .show()
    }
    
    private fun sendSMSNotification(paymentMethod: String, total: Double) {
        val phone = sharedPreferences.getString(Constants.KEY_USER_PHONE, "")
        if (phone.isNullOrEmpty()) {
            return
        }
        
        val message = "FYNDs Order Confirmation\n\n" +
                "Your order has been placed successfully!\n" +
                "Total: ₱${String.format("%.2f", total)}\n" +
                "Payment Method: $paymentMethod\n\n" +
                "Thank you for shopping with FYNDs!"
        
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.SEND_SMS) == PackageManager.PERMISSION_GRANTED) {
            try {
                val smsManager = SmsManager.getDefault()
                smsManager.sendTextMessage(phone, null, message, null, null)
            } catch (e: Exception) {
                // SMS sending failed, but continue with notification
            }
        } else {
            // Request SMS permission
            ActivityCompat.requestPermissions(this, arrayOf(Manifest.permission.SEND_SMS), 100)
        }
    }
    
    private fun showNotification(paymentMethod: String, total: Double, itemCount: Int) {
        val builder = NotificationCompat.Builder(this, CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_cart)
            .setContentTitle("Order Placed Successfully!")
            .setContentText("$itemCount item(s) - ₱${String.format("%.2f", total)} - $paymentMethod")
            .setStyle(NotificationCompat.BigTextStyle()
                .bigText("Your order has been confirmed. Total: ₱${String.format("%.2f", total)}\nPayment Method: $paymentMethod"))
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .setAutoCancel(true)
        
        with(NotificationManagerCompat.from(this)) {
            if (ActivityCompat.checkSelfPermission(this@CheckoutActivity, Manifest.permission.POST_NOTIFICATIONS) == PackageManager.PERMISSION_GRANTED) {
                notify(NOTIFICATION_ID, builder.build())
            } else {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                    ActivityCompat.requestPermissions(this@CheckoutActivity, arrayOf(Manifest.permission.POST_NOTIFICATIONS), 101)
                }
            }
        }
    }
    
    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}
