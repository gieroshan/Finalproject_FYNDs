package com.example.fyndss.activities

import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.fyndss.R
import com.example.fyndss.utils.Constants
import com.google.android.material.textfield.TextInputEditText

class EditProfileActivity : AppCompatActivity() {
    
    private lateinit var etName: TextInputEditText
    private lateinit var etUsername: TextInputEditText
    private lateinit var etEmail: TextInputEditText
    private lateinit var etPhone: TextInputEditText
    private lateinit var etAddress: TextInputEditText
    private lateinit var btnSave: Button
    private lateinit var sharedPreferences: SharedPreferences
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_edit_profile)
        
        sharedPreferences = getSharedPreferences(Constants.SHARED_PREFS_NAME, MODE_PRIVATE)
        
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Edit Profile"
        
        initViews()
        loadUserData()
        setupClickListeners()
    }
    
    private fun initViews() {
        etName = findViewById(R.id.etName)
        etUsername = findViewById(R.id.etUsername)
        etEmail = findViewById(R.id.etEmail)
        etPhone = findViewById(R.id.etPhone)
        etAddress = findViewById(R.id.etAddress)
        btnSave = findViewById(R.id.btnSave)
    }
    
    private fun loadUserData() {
        etName.setText(sharedPreferences.getString(Constants.KEY_USER_NAME, "") ?: "")
        etUsername.setText(sharedPreferences.getString(Constants.KEY_USERNAME, "") ?: "")
        etEmail.setText(sharedPreferences.getString(Constants.KEY_USER_EMAIL, "") ?: "")
        etPhone.setText(sharedPreferences.getString(Constants.KEY_USER_PHONE, "") ?: "")
        etAddress.setText(sharedPreferences.getString(Constants.KEY_USER_ADDRESS, "") ?: "")
    }
    
    private fun setupClickListeners() {
        btnSave.setOnClickListener {
            val name = etName.text?.toString()?.trim() ?: ""
            val username = etUsername.text?.toString()?.trim() ?: ""
            val email = etEmail.text?.toString()?.trim() ?: ""
            val phone = etPhone.text?.toString()?.trim() ?: ""
            val address = etAddress.text?.toString()?.trim() ?: ""
            
            if (name.isEmpty() || username.isEmpty() || email.isEmpty()) {
                Toast.makeText(this, "Name, Username, and Email are required", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            
            sharedPreferences.edit().apply {
                putString(Constants.KEY_USER_NAME, name)
                putString(Constants.KEY_USERNAME, username)
                putString(Constants.KEY_USER_EMAIL, email)
                putString(Constants.KEY_USER_PHONE, phone)
                putString(Constants.KEY_USER_ADDRESS, address)
                apply()
            }
            
            Toast.makeText(this, "Profile updated successfully", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
    
    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}

