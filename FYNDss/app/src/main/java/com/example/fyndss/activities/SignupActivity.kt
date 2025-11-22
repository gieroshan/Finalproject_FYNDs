package com.example.fyndss.activities

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.fyndss.MainActivity
import com.example.fyndss.R
import com.example.fyndss.utils.Constants
import com.google.android.material.textfield.TextInputEditText

class SignupActivity : AppCompatActivity() {
    
    private lateinit var etName: TextInputEditText
    private lateinit var etUsername: TextInputEditText
    private lateinit var etEmail: TextInputEditText
    private lateinit var etPhone: TextInputEditText
    private lateinit var etAddress: TextInputEditText
    private lateinit var etPassword: TextInputEditText
    private lateinit var btnSignup: Button
    private lateinit var tvLoginLink: TextView
    private lateinit var sharedPreferences: SharedPreferences
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_signup)
        
        sharedPreferences = getSharedPreferences(Constants.SHARED_PREFS_NAME, MODE_PRIVATE)
        
        initViews()
        setupClickListeners()
    }
    
    private fun initViews() {
        etName = findViewById(R.id.etName)
        etUsername = findViewById(R.id.etUsername)
        etEmail = findViewById(R.id.etEmail)
        etPhone = findViewById(R.id.etPhone)
        etAddress = findViewById(R.id.etAddress)
        etPassword = findViewById(R.id.etPassword)
        btnSignup = findViewById(R.id.btnSignup)
        tvLoginLink = findViewById(R.id.tvLoginLink)
    }
    
    private fun setupClickListeners() {
        btnSignup.setOnClickListener {
            val name = etName.text?.toString()?.trim() ?: ""
            val username = etUsername.text?.toString()?.trim() ?: ""
            val email = etEmail.text?.toString()?.trim() ?: ""
            val phone = etPhone.text?.toString()?.trim() ?: ""
            val address = etAddress.text?.toString()?.trim() ?: ""
            val password = etPassword.text?.toString()?.trim() ?: ""
            
            if (name.isEmpty() || username.isEmpty() || email.isEmpty() || phone.isEmpty() || address.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, getString(R.string.error), Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            
            // Mock signup - in real app, register with backend
            performSignup(name, username, email, phone, address, password)
        }
        
        tvLoginLink.setOnClickListener {
            finish()
        }
    }
    
    private fun performSignup(name: String, username: String, email: String, phone: String, address: String, password: String) {
        // Mock registration
        sharedPreferences.edit().apply {
            putBoolean(Constants.KEY_IS_LOGGED_IN, true)
            putString(Constants.KEY_USERNAME, username)
            putString(Constants.KEY_USER_ID, "user_${System.currentTimeMillis()}")
            apply()
        }
        
        Toast.makeText(this, getString(R.string.signup_successful), Toast.LENGTH_SHORT).show()
        
        val intent = Intent(this, MainActivity::class.java)
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK)
        startActivity(intent)
        finish()
    }
}

