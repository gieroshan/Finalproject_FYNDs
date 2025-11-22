package com.example.fyndss.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.fyndss.R
import com.example.fyndss.adapters.CategoryAdapter
import com.example.fyndss.viewmodels.HomeViewModel

class CategoriesFragment : Fragment() {
    
    private lateinit var viewModel: HomeViewModel
    private lateinit var rvCategories: RecyclerView
    private lateinit var categoryAdapter: CategoryAdapter
    
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_categories, container, false)
    }
    
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        viewModel = ViewModelProvider(requireActivity())[HomeViewModel::class.java]
        
        rvCategories = view.findViewById(R.id.rvCategories)
        
        categoryAdapter = CategoryAdapter(emptyList()) { category ->
            viewModel.filterByCategory(category.name)
        }
        rvCategories.layoutManager = GridLayoutManager(requireContext(), 4)
        rvCategories.adapter = categoryAdapter
        
        viewModel.categories.observe(viewLifecycleOwner) { categories ->
            categoryAdapter = CategoryAdapter(categories) { category ->
                viewModel.filterByCategory(category.name)
            }
            rvCategories.adapter = categoryAdapter
        }
    }
}

