package com.example.fyndss.fragments

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager2.widget.ViewPager2
import com.example.fyndss.R
import com.example.fyndss.activities.ProductDetailsActivity
import com.example.fyndss.activities.SellerActivity
import com.example.fyndss.adapters.BannerAdapter
import com.example.fyndss.adapters.CategoryAdapter
import com.example.fyndss.adapters.ProductAdapter
import com.example.fyndss.viewmodels.HomeViewModel
import com.google.android.material.textfield.TextInputEditText
import android.widget.Button

class HomeFragment : Fragment() {
    
    private lateinit var viewModel: HomeViewModel
    private lateinit var viewPagerBanner: ViewPager2
    private lateinit var rvCategories: RecyclerView
    private lateinit var rvProducts: RecyclerView
    private lateinit var etSearch: TextInputEditText
    private lateinit var btnSellItems: Button
    
    private lateinit var bannerAdapter: BannerAdapter
    private lateinit var categoryAdapter: CategoryAdapter
    private lateinit var productAdapter: ProductAdapter
    
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_home, container, false)
    }
    
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        viewModel = ViewModelProvider(requireActivity())[HomeViewModel::class.java]
        
        initViews(view)
        setupRecyclerViews()
        setupObservers()
        setupClickListeners()
    }
    
    override fun onResume() {
        super.onResume()
        // Refresh products when returning from SellerActivity
        viewModel.loadData()
    }
    
    private fun initViews(view: View) {
        viewPagerBanner = view.findViewById(R.id.viewPagerBanner)
        rvCategories = view.findViewById(R.id.rvCategories)
        rvProducts = view.findViewById(R.id.rvProducts)
        etSearch = view.findViewById(R.id.etSearch)
        btnSellItems = view.findViewById(R.id.btnSellItems)
    }
    
    private fun setupRecyclerViews() {
        // Banner ViewPager
        bannerAdapter = BannerAdapter(emptyList())
        viewPagerBanner.adapter = bannerAdapter
        
        // Categories RecyclerView
        categoryAdapter = CategoryAdapter(emptyList()) { category ->
            viewModel.filterByCategory(category.name)
        }
        rvCategories.layoutManager = GridLayoutManager(requireContext(), 4)
        rvCategories.adapter = categoryAdapter
        
        // Products RecyclerView
        productAdapter = ProductAdapter(emptyList()) { product ->
            val intent = Intent(requireContext(), ProductDetailsActivity::class.java)
            intent.putExtra("product_id", product.id)
            intent.putExtra("product_name", product.name)
            intent.putExtra("product_price", product.price)
            intent.putExtra("product_description", product.description)
            intent.putExtra("product_category", product.category)
            intent.putExtra("seller_id", product.sellerId)
            startActivity(intent)
        }
        rvProducts.layoutManager = GridLayoutManager(requireContext(), 2)
        rvProducts.adapter = productAdapter
    }
    
    private fun setupObservers() {
        viewModel.banners.observe(viewLifecycleOwner) { banners ->
            bannerAdapter = BannerAdapter(banners)
            viewPagerBanner.adapter = bannerAdapter
        }
        
        viewModel.categories.observe(viewLifecycleOwner) { categories ->
            categoryAdapter = CategoryAdapter(categories) { category ->
                viewModel.filterByCategory(category.name)
            }
            rvCategories.adapter = categoryAdapter
        }
        
        viewModel.filteredProducts.observe(viewLifecycleOwner) { products ->
            productAdapter = ProductAdapter(products) { product ->
                val intent = Intent(requireContext(), ProductDetailsActivity::class.java)
                intent.putExtra("product_id", product.id)
                intent.putExtra("product_name", product.name)
                intent.putExtra("product_price", product.price)
                intent.putExtra("product_description", product.description)
                intent.putExtra("product_category", product.category)
                intent.putExtra("seller_id", product.sellerId)
                startActivity(intent)
            }
            rvProducts.adapter = productAdapter
        }
    }
    
    private fun setupClickListeners() {
        btnSellItems.setOnClickListener {
            val intent = Intent(requireContext(), SellerActivity::class.java)
            startActivity(intent)
        }
        
        etSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                viewModel.searchProducts(s?.toString() ?: "")
            }
        })
    }
}

