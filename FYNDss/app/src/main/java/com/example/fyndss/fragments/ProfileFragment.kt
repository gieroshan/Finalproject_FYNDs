package com.example.fyndss.fragments

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.example.fyndss.R
import com.example.fyndss.activities.LoginActivity
import com.example.fyndss.activities.MyOrdersActivity
import com.example.fyndss.activities.MyProductsActivity
import com.example.fyndss.activities.SettingsActivity
import com.example.fyndss.utils.Constants

class ProfileFragment : Fragment() {
    
    private lateinit var tvUsername: TextView
    private lateinit var tvMyOrders: TextView
    private lateinit var tvMyProducts: TextView
    private lateinit var tvSettings: TextView
    private lateinit var btnLogout: Button
    private lateinit var sharedPreferences: SharedPreferences
    
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_profile, container, false)
    }
    
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        sharedPreferences = requireContext().getSharedPreferences(Constants.SHARED_PREFS_NAME, android.content.Context.MODE_PRIVATE)
        
        tvUsername = view.findViewById(R.id.tvUsername)
        tvMyOrders = view.findViewById(R.id.tvMyOrders)
        tvMyProducts = view.findViewById(R.id.tvMyProducts)
        tvSettings = view.findViewById(R.id.tvSettings)
        btnLogout = view.findViewById(R.id.btnLogout)
        
        val username = sharedPreferences.getString(Constants.KEY_USERNAME, "")
        tvUsername.text = username
        
        tvMyOrders.setOnClickListener {
            val intent = Intent(requireContext(), MyOrdersActivity::class.java)
            startActivity(intent)
        }
        
        tvMyProducts.setOnClickListener {
            val intent = Intent(requireContext(), MyProductsActivity::class.java)
            startActivity(intent)
        }
        
        tvSettings.setOnClickListener {
            val intent = Intent(requireContext(), SettingsActivity::class.java)
            startActivity(intent)
        }
        
        btnLogout.setOnClickListener {
            // Clear cart when logging out
            com.example.fyndss.utils.CartRepository.clearCart()
            
            sharedPreferences.edit().clear().apply()
            val intent = Intent(requireContext(), LoginActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            requireActivity().finish()
        }
    }
}

