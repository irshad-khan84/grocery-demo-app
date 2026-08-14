package com.example.grocery

data class GroceryItem(
    val id: String,
    val name: String,
    val quantity: Int,
    val category: String,
    val checked: Boolean = false,
)

data class CreateGroceryItemRequest(
    val name: String,
    val quantity: Int,
    val category: String,
)

data class HealthResponse(val status: String)
