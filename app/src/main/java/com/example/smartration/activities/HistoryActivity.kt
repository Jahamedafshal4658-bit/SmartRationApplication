package com.example.smartration.activities

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.smartration.R
import com.example.smartration.adapters.HistoryAdapter
import com.example.smartration.models.Order
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class HistoryActivity : AppCompatActivity() {

    private lateinit var db: FirebaseFirestore
    private val orderList = ArrayList<Order>()
    private lateinit var recyclerView: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_history)

        db = FirebaseFirestore.getInstance()
        recyclerView = findViewById(R.id.historyRecyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)

        loadOrders()
    }

    private fun loadOrders() {
        val user = FirebaseAuth.getInstance().currentUser
        if (user == null) return
        val userId = user.uid

        db.collection("orders")
            .whereEqualTo("userId", userId)
            .get()
            .addOnSuccessListener { result ->
                orderList.clear()
                for (doc in result) {
                    val order = doc.toObject(Order::class.java)
                    orderList.add(order)
                }
                recyclerView.adapter = HistoryAdapter(orderList)
            }
    }
}