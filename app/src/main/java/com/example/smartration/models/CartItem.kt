package com.example.smartration.models

import java.io.Serializable

data class CartItem(
    val product: Product,
    val quantitySelected: Int
) : Serializable