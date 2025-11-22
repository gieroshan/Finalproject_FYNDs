package com.example.fyndss

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.example.fyndss.activities.LoginActivity
import com.example.fyndss.fragments.CartFragment
import com.example.fyndss.fragments.CategoriesFragment
import com.example.fyndss.fragments.HomeFragment
import com.example.fyndss.fragments.MessengerFragment
import com.example.fyndss.fragments.ProfileFragment
import com.example.fyndss.utils.Constants
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {
    
    private lateinit var bottomNavigation: BottomNavigationView
    private lateinit var sharedPreferences: SharedPreferences
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        
        sharedPreferences = getSharedPreferences(Constants.SHARED_PREFS_NAME, MODE_PRIVATE)
        
        // Check if logged in
        if (!sharedPreferences.getBoolean(Constants.KEY_IS_LOGGED_IN, false)) {
            navigateToLogin()
            return
        }
        
        // Initialize cart for current user (clears cart for new session)
        val userId = sharedPreferences.getString(Constants.KEY_USER_ID, "") ?: ""
        if (userId.isNotEmpty()) {
            com.example.fyndss.utils.CartRepository.initializeWithUser(this, userId)
        }
        
        initViews()
        setupBottomNavigation()
        
        // Load default fragment
        if (savedInstanceState == null) {
            loadFragment(HomeFragment())
        }
    }
    
    private fun initViews() {
        bottomNavigation = findViewById(R.id.bottomNavigation)
    }
    
    private fun setupBottomNavigation() {
        bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    loadFragment(HomeFragment())
                    true
                }
                R.id.nav_categories -> {
                    loadFragment(CategoriesFragment())
                    true
                }
                R.id.nav_cart -> {
                    loadFragment(CartFragment())
                    true
                }
                R.id.nav_messenger -> {
                    loadFragment(MessengerFragment())
                    true
                }
                R.id.nav_profile -> {
                    loadFragment(ProfileFragment())
                    true
                }
                else -> false
            }
        }
    }
    
    private fun loadFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, fragment)
            .commit()
    }
    
    private fun navigateToLogin() {
        val intent = Intent(this, LoginActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
        finish()
    }
}
