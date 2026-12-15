package com.example.smartration.models

data class RationCard(
    val rationId: String = "",
    val headOfFamily: String = "",
    val address: String = "",
    val members: List<String> = listOf(),
    val password: String? = null // New field for persistent login
)
