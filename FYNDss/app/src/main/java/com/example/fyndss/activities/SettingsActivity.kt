package com.example.fyndss.activities

import android.content.SharedPreferences
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.appcompat.widget.SwitchCompat
import com.example.fyndss.R
import com.example.fyndss.utils.Constants

class SettingsActivity : AppCompatActivity() {
    
    private lateinit var tvEditProfile: TextView
    private lateinit var switchDarkMode: SwitchCompat
    private lateinit var sharedPreferences: SharedPreferences
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_settings)
        
        sharedPreferences = getSharedPreferences(Constants.SHARED_PREFS_NAME, MODE_PRIVATE)
        
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Settings"
        
        initViews()
        setupClickListeners()
        loadSettings()
    }
    
    private fun initViews() {
        tvEditProfile = findViewById(R.id.tvEditProfile)
        switchDarkMode = findViewById(R.id.switchDarkMode)
    }
    
    private fun loadSettings() {
        val isDarkMode = sharedPreferences.getBoolean(Constants.KEY_DARK_MODE, false)
        switchDarkMode.isChecked = isDarkMode
        applyDarkMode(isDarkMode)
    }
    
    private fun setupClickListeners() {
        tvEditProfile.setOnClickListener {
            val intent = android.content.Intent(this, EditProfileActivity::class.java)
            startActivity(intent)
        }
        
        switchDarkMode.setOnCheckedChangeListener { _, isChecked ->
            sharedPreferences.edit().putBoolean(Constants.KEY_DARK_MODE, isChecked).apply()
            applyDarkMode(isChecked)
        }
    }
    
    private fun applyDarkMode(isDarkMode: Boolean) {
        if (isDarkMode) {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
        } else {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
        }
    }
    
    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}
