package com.example.raktarkezeloappp.view

import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.raktarkezeloappp.databinding.ItemProductBinding
import com.example.raktarkezeloappp.model.Product

class ProductAdapter(private val products: List<Product>) :
    RecyclerView.Adapter<ProductAdapter.ProductViewHolder>() {

    class ProductViewHolder(val binding: ItemProductBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
        val binding = ItemProductBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ProductViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
        val product = products[position]
        holder.binding.productNameTv.text = product.title
        holder.binding.productPriceTv.text = "${product.price} Lei"
        // Készlet és kategória megjelenítése egy sorban
        holder.binding.productQuantityTv.text = "Készlet: ${product.quantity} db | ${product.category}"

        holder.itemView.setOnClickListener {
            val intent = Intent(holder.itemView.context, EditProductActivity::class.java)
            intent.putExtra("PRODUCT_ID", product.id)
            intent.putExtra("PRODUCT_TITLE", product.title)
            intent.putExtra("PRODUCT_PRICE", product.price)
            intent.putExtra("PRODUCT_QUANTITY", product.quantity)
            intent.putExtra("PRODUCT_CATEGORY", product.category)
            holder.itemView.context.startActivity(intent)
        }
    }

    override fun getItemCount() = products.size
}