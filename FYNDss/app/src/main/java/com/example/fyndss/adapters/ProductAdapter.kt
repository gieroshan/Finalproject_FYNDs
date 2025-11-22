package com.example.fyndss.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.fyndss.R
import com.example.fyndss.models.Product

class ProductAdapter(
    private val products: List<Product>,
    private val onProductClick: (Product) -> Unit
) : RecyclerView.Adapter<ProductAdapter.ProductViewHolder>() {
    
    inner class ProductViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imageView: ImageView = itemView.findViewById(R.id.ivProductImage)
        val titleView: TextView = itemView.findViewById(R.id.tvProductTitle)
        val priceView: TextView = itemView.findViewById(R.id.tvProductPrice)
    }
    
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_product, parent, false)
        return ProductViewHolder(view)
    }
    
    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
        val product = products[position]
        holder.imageView.setImageResource(R.drawable.bg_product_image_placeholder)
        holder.titleView.text = product.name
        holder.priceView.text = String.format("₱%.2f", product.price)
        holder.itemView.setOnClickListener {
            onProductClick(product)
        }
    }
    
    override fun getItemCount() = products.size
}

