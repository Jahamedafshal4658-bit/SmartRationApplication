package com.example.smartration.models

import com.google.firebase.firestore.Exclude
import java.io.Serializable

data class Product(
    @get:Exclude var productId: String = "",
    val name: String = "",
    val nameTamil: String = "",
    val price: Double = 0.0,
    val quantity: Int = 0
) : Serializable