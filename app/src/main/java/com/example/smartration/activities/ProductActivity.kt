package com.example.smartration.activities

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.smartration.R
import com.example.smartration.adapters.ProductAdapter
import com.example.smartration.models.Product
import com.google.firebase.firestore.FirebaseFirestore
import java.io.Serializable

class ProductActivity : AppCompatActivity() {

    private lateinit var db: FirebaseFirestore
    private lateinit var recyclerView: RecyclerView
    private lateinit var goToCartBtn: Button
    private val productList = ArrayList<Product>()
    private val selectedProducts = ArrayList<Product>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_product)

        db = FirebaseFirestore.getInstance()
        recyclerView = findViewById(R.id.productRecyclerView)
        goToCartBtn = findViewById(R.id.goToCartBtn)

        recyclerView.layoutManager = LinearLayoutManager(this)

        loadProducts()

        goToCartBtn.setOnClickListener {
            if (selectedProducts.isNotEmpty()) {
                val intent = Intent(this, CartActivity::class.java)
                intent.putExtra("SELECTED_PRODUCTS", selectedProducts as Serializable)
                startActivity(intent)
            } else {
                Toast.makeText(this, "Please select at least one item", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun loadProducts() {
        db.collection("products")
            .get()
            .addOnSuccessListener { result ->
                productList.clear()
                for (doc in result) {
                    val product = doc.toObject(Product::class.java)
                    product.productId = doc.id
                    productList.add(product)
                }
                
                recyclerView.adapter = ProductAdapter(productList) { product ->
                    // Allow adding multiple items of the same type
                    selectedProducts.add(product)
                    updateCartButton()
                }
            }
            .addOnFailureListener { e ->
                Toast.makeText(this, "Error loading products: ${e.message}", Toast.LENGTH_SHORT).show()
            }
    }

    private fun updateCartButton() {
        goToCartBtn.text = "Go to Cart (${selectedProducts.size} items)"
    }
}
