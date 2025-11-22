package com.example.fyndss.activities

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.fyndss.R
import com.example.fyndss.adapters.MessageAdapter
import com.example.fyndss.models.Message
import java.text.SimpleDateFormat
import java.util.*

class MessengerActivity : AppCompatActivity() {
    
    private lateinit var tvSellerName: TextView
    private lateinit var rvMessages: RecyclerView
    private lateinit var etMessage: EditText
    private lateinit var btnSend: Button
    private lateinit var messageAdapter: MessageAdapter
    private val messages = mutableListOf<Message>()
    private var sellerId: String = ""
    private var sellerName: String = ""
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_messenger)
        
        sellerId = intent.getStringExtra("seller_id") ?: ""
        sellerName = intent.getStringExtra("seller_name") ?: "Seller"
        
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = sellerName
        
        initViews()
        setupRecyclerView()
        setupClickListeners()
        loadMessages()
    }
    
    private fun initViews() {
        tvSellerName = findViewById(R.id.tvSellerName)
        rvMessages = findViewById(R.id.rvMessages)
        etMessage = findViewById(R.id.etMessage)
        btnSend = findViewById(R.id.btnSend)
        
        tvSellerName.text = sellerName
    }
    
    private fun setupRecyclerView() {
        messageAdapter = MessageAdapter(messages)
        rvMessages.layoutManager = LinearLayoutManager(this)
        rvMessages.adapter = messageAdapter
    }
    
    private fun setupClickListeners() {
        btnSend.setOnClickListener {
            val messageText = etMessage.text.toString().trim()
            if (messageText.isNotEmpty()) {
                val message = Message(
                    id = UUID.randomUUID().toString(),
                    senderId = "buyer",
                    receiverId = sellerId,
                    message = messageText,
                    timestamp = System.currentTimeMillis(),
                    isFromBuyer = true
                )
                messages.add(message)
                messageAdapter.notifyItemInserted(messages.size - 1)
                rvMessages.scrollToPosition(messages.size - 1)
                etMessage.text.clear()
            }
        }
    }
    
    private fun loadMessages() {
        // Load messages for this seller
        // For now, just show empty
    }
    
    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}
