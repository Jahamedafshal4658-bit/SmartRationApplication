package com.example.smartration.adapters

import android.view.*
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.smartration.R
import com.example.smartration.models.Order
import java.text.SimpleDateFormat
import java.util.*

class HistoryAdapter(private val list: List<Order>) :
    RecyclerView.Adapter<HistoryAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val orderId: TextView = view.findViewById(R.id.orderId)
        val amount: TextView = view.findViewById(R.id.orderAmount)
        val date: TextView = view.findViewById(R.id.orderDate)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_order, parent, false)
        return ViewHolder(view)
    }

    override fun getItemCount() = list.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val order = list[position]
        holder.orderId.text = "Order ID: ${order.orderId}"
        holder.amount.text = "Total: ₹${order.totalAmount}"
        
        val date = Date(order.dateTime)
        val format = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault())
        holder.date.text = "Date: ${format.format(date)}"
    }
}