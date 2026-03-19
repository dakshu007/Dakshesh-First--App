package com.dakshesh.portfolio.adapter

import android.content.Intent
import android.net.Uri
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.dakshesh.portfolio.databinding.ItemProductBinding
import com.dakshesh.portfolio.model.Product

class ProductAdapter(private val products: List<Product>) :
    RecyclerView.Adapter<ProductAdapter.ProductViewHolder>() {

    inner class ProductViewHolder(val binding: ItemProductBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
        val binding = ItemProductBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ProductViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
        val product = products[position]
        with(holder.binding) {
            tvProductInitial.text = product.initial
            tvProductName.text = product.name
            tvProductTagline.text = product.tagline
            tvProductDescription.text = product.description
            tvProductCategory.text = product.category
            tvProductUsers.text = product.users
            tvProductNumber.text = (position + 1).toString().padStart(2, '0')

            val color = ContextCompat.getColor(root.context, product.colorRes)
            avatarBackground.setBackgroundColor(color)
            tvProductInitial.setTextColor(color)

            btnVisitSite.setOnClickListener {
                val intent = Intent(Intent.ACTION_VIEW, Uri.parse(product.url))
                root.context.startActivity(intent)
            }

            root.setOnClickListener {
                val intent = Intent(Intent.ACTION_VIEW, Uri.parse(product.url))
                root.context.startActivity(intent)
            }
        }
    }

    override fun getItemCount() = products.size
}
