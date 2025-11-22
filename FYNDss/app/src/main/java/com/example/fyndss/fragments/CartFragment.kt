package com.example.fyndss.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.fyndss.R
import com.example.fyndss.adapters.ProductAdapter
import com.example.fyndss.utils.CartRepository

class CartFragment : Fragment() {
    
    private lateinit var rvCartItems: RecyclerView
    private lateinit var tvEmptyCart: TextView
    private lateinit var tvTotal: TextView
    private lateinit var btnCheckout: Button
    private lateinit var llCartTotal: View
    private lateinit var productAdapter: ProductAdapter
    
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_cart, container, false)
    }
    
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        initViews(view)
        setupRecyclerView()
        loadCartItems()
        setupClickListeners()
    }
    
    private fun initViews(view: View) {
        rvCartItems = view.findViewById(R.id.rvCartItems)
        tvEmptyCart = view.findViewById(R.id.tvEmptyCart)
        tvTotal = view.findViewById(R.id.tvTotal)
        btnCheckout = view.findViewById(R.id.btnCheckout)
        llCartTotal = view.findViewById(R.id.llCartTotal)
    }
    
    private fun setupRecyclerView() {
        productAdapter = ProductAdapter(emptyList()) { product ->
            // Handle product click
        }
        rvCartItems.layoutManager = LinearLayoutManager(requireContext())
        rvCartItems.adapter = productAdapter
    }
    
    private fun loadCartItems() {
        val cartItems = CartRepository.getCartItems()
        if (cartItems.isEmpty()) {
            tvEmptyCart.visibility = View.VISIBLE
            rvCartItems.visibility = View.GONE
            llCartTotal.visibility = View.GONE
        } else {
            tvEmptyCart.visibility = View.GONE
            rvCartItems.visibility = View.VISIBLE
            llCartTotal.visibility = View.VISIBLE
            productAdapter = ProductAdapter(cartItems) { product ->
                // Handle product click
            }
            rvCartItems.adapter = productAdapter
            updateTotal()
        }
    }
    
    private fun updateTotal() {
        val total = CartRepository.getTotalPrice()
        tvTotal.text = String.format("₱%.2f", total)
    }
    
    private fun setupClickListeners() {
        btnCheckout.setOnClickListener {
            if (CartRepository.isCartEmpty()) {
                android.widget.Toast.makeText(requireContext(), "Cart is empty", android.widget.Toast.LENGTH_SHORT).show()
            } else {
                val intent = android.content.Intent(requireContext(), com.example.fyndss.activities.CheckoutActivity::class.java)
                startActivity(intent)
            }
        }
    }
    
    override fun onResume() {
        super.onResume()
        loadCartItems()
    }
}

