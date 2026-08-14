package com.example.grocery

interface GroceryRepository {
    fun findAll(): List<GroceryItem>
    fun findById(id: String): GroceryItem?
    fun save(request: CreateGroceryItemRequest): GroceryItem
}
