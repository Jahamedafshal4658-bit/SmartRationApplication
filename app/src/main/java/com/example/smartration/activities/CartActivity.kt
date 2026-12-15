package com.example.smartration.activities

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.smartration.R
import com.example.smartration.adapters.CartAdapter
import com.example.smartration.models.CartItem
import com.example.smartration.models.Product

class CartActivity : AppCompatActivity() {

    private lateinit var totalAmountTv: TextView
    private lateinit var payBtn: Button
    private lateinit var cartRecyclerView: RecyclerView
    private lateinit var paymentOptionsRadioGroup: RadioGroup
    private var cartList = ArrayList<Product>()
    private var groupedCartItems = ArrayList<CartItem>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cart)

        totalAmountTv = findViewById(R.id.totalAmount)
        payBtn = findViewById(R.id.payBtn)
        cartRecyclerView = findViewById(R.id.cartRecyclerView)
        paymentOptionsRadioGroup = findViewById(R.id.paymentOptionsRadioGroup)

        cartRecyclerView.layoutManager = LinearLayoutManager(this)

        val data = intent.getSerializableExtra("SELECTED_PRODUCTS")
        if (data is ArrayList<*>) {
            cartList = data.filterIsInstance<Product>() as ArrayList<Product>
        }

        // Grouping items to show counts
        val countsMap = cartList.groupingBy { it.productId }.eachCount()
        val distinctItems = cartList.distinctBy { it.productId }
        
        groupedCartItems.clear()
        for (product in distinctItems) {
            groupedCartItems.add(CartItem(product, countsMap[product.productId] ?: 0))
        }

        // Updated adapter to show CartItem (Product + Count)
        cartRecyclerView.adapter = CartAdapter(groupedCartItems)

        val total = cartList.sumOf { it.price }
        totalAmountTv.text = "Total Amount: ₹$total"

        payBtn.setOnClickListener {
            val selectedId = paymentOptionsRadioGroup.checkedRadioButtonId
            if (selectedId == -1) {
                Toast.makeText(this, "Please select a payment method", Toast.LENGTH_SHORT).show()
            } else {
                val selectedMethod = findViewById<RadioButton>(selectedId).text.toString()
                processPayment(selectedMethod, total)
            }
        }
    }

    private fun processPayment(method: String, amount: Double) {
        Toast.makeText(this, "Order Placed Successfully via $method!", Toast.LENGTH_LONG).show()
        finish()
    }
}