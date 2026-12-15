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

class HomeActivity : AppCompatActivity() {

    private lateinit var db: FirebaseFirestore
    private lateinit var recyclerView: RecyclerView
    private lateinit var viewCartBtn: Button
    private val productList = ArrayList<Product>()
    private val selectedProducts = ArrayList<Product>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        db = FirebaseFirestore.getInstance()
        recyclerView = findViewById(R.id.recyclerView)
        viewCartBtn = findViewById(R.id.viewCartBtn)
        
        recyclerView.layoutManager = LinearLayoutManager(this)

        loadProducts()

        viewCartBtn.setOnClickListener {
            if (selectedProducts.isNotEmpty()) {
                val intent = Intent(this, CartActivity::class.java)
                intent.putExtra("SELECTED_PRODUCTS", selectedProducts as Serializable)
                startActivity(intent)
            } else {
                Toast.makeText(this, "Your cart is empty!", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun loadProducts() {
        db.collection("products")
            .get()
            .addOnSuccessListener { result ->
                if (result.isEmpty) {
                    addSampleData()
                } else {
                    productList.clear()
                    for (doc in result) {
                        val product = doc.toObject(Product::class.java)
                        product.productId = doc.id
                        productList.add(product)
                    }
                    recyclerView.adapter = ProductAdapter(productList) { product ->
                        selectedProducts.add(product)
                        viewCartBtn.text = "View Cart (${selectedProducts.size} items)"
                    }
                }
            }
            .addOnFailureListener { e ->
                Toast.makeText(this, "Error: ${e.message}", Toast.LENGTH_LONG).show()
            }
    }

    private fun addSampleData() {
        // Updated sample data with Tamil names
        val samples = listOf(
            Product("", "Rice", "அரிசி", 55.0, 100),
            Product("", "Wheat Flour", "கோதுமை மாவு", 40.0, 50),
            Product("", "Sugar", "சர்க்கரை", 42.0, 80),
            Product("", "Cooking Oil", "சமையல் எண்ணெய்", 140.0, 30),
            Product("", "Dal", "பருப்பு", 110.0, 40)
        )

        val batch = db.batch()
        samples.forEach { product ->
            val docRef = db.collection("products").document()
            batch.set(docRef, product)
        }

        batch.commit().addOnSuccessListener {
            loadProducts()
        }
    }
}
