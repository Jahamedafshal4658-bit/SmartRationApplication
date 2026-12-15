package com.example.smartration.adapters

import android.view.*
import android.widget.*
import androidx.recyclerview.widget.RecyclerView
import com.example.smartration.R
import com.example.smartration.models.Product

class ProductAdapter(
    private val list: List<Product>,
    private val onAddToCart: (Product) -> Unit
) : RecyclerView.Adapter<ProductAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val name: TextView = view.findViewById(R.id.productName)
        val price: TextView = view.findViewById(R.id.productPrice)
        val qty: TextView = view.findViewById(R.id.availableQtyTv)
        val addBtn: Button = view.findViewById(R.id.addBtn)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_product, parent, false)
        return ViewHolder(view)
    }

    override fun getItemCount() = list.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val product = list[position]

        // Requirement: English name and Tamil name in bracket
        val displayName = if (product.nameTamil.isNotEmpty()) {
            "${product.name} (${product.nameTamil})"
        } else {
            product.name
        }

        holder.name.text = displayName
        holder.price.text = "₹${product.price}"
        holder.qty.text = "Available: ${product.quantity}"

        holder.addBtn.setOnClickListener {
            onAddToCart(product)
            Toast.makeText(holder.itemView.context, "${product.name} added to cart", Toast.LENGTH_SHORT).show()
        }
    }
}
