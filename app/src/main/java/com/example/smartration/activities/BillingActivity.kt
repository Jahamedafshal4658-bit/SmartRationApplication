package com.example.smartration.activities

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.smartration.R
import com.example.smartration.models.Product

class BillingActivity : AppCompatActivity() {
    private lateinit var txtTotal: TextView
    private var cartList = ArrayList<Product>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.payment_activity)

        txtTotal = findViewById(R.id.totalAmount) // Assuming ID based on common patterns

        val data = intent.getSerializableExtra("SELECTED_PRODUCTS")
        if (data is ArrayList<*>) {
            cartList = data.filterIsInstance<Product>() as ArrayList<Product>
        }

        var total = 0.0
        for (p in cartList) {
            total += p.price * p.quantity
        }

        txtTotal.text = "₹$total"
    }
}