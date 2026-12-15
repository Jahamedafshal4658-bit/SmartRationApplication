package com.example.smartration.models

data class Order(
    var orderId: String = "",
    var userId: String = "",
    var products: List<Product> = listOf(),
    var totalAmount: Double = 0.0,
    var dateTime: Long = System.currentTimeMillis()
)