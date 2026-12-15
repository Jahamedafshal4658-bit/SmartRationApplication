package com.example.smartration.adapters

import android.view.*
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.smartration.R
import com.example.smartration.models.CartItem

class CartAdapter(
    private val cartItems: List<CartItem>
) : RecyclerView.Adapter<CartAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val name: TextView = view.findViewById(R.id.cartItemName)
        val price: TextView = view.findViewById(R.id.cartItemPrice)
        val qty: TextView = view.findViewById(R.id.cartItemCount)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_cart, parent, false)
        return ViewHolder(view)
    }

    override fun getItemCount() = cartItems.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val cartItem = cartItems[position]
        val product = cartItem.product
        
        val displayName = if (product.nameTamil.isNotEmpty()) {
            "${product.name} (${product.nameTamil})"
        } else {
            product.name
        }

        holder.name.text = displayName
        holder.price.text = "₹${product.price * cartItem.quantitySelected}"
        holder.qty.text = "Qty: ${cartItem.quantitySelected}"
    }
}