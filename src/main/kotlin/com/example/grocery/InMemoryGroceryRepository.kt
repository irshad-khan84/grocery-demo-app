package com.example.grocery

import java.util.LinkedHashMap
import java.util.UUID

class InMemoryGroceryRepository(
    initialItems: Iterable<GroceryItem> = emptyList(),
) : GroceryRepository {
    private val items = LinkedHashMap<String, GroceryItem>().apply {
        initialItems.forEach { put(it.id, it) }
    }

    override fun findAll(): List<GroceryItem> = items.values.toList()

    override fun findById(id: String): GroceryItem? = items[id]

    override fun save(request: CreateGroceryItemRequest): GroceryItem {
        val item = GroceryItem(
            id = UUID.randomUUID().toString(),
            name = request.name,
            quantity = request.quantity,
            category = request.category,
        )
        items[item.id] = item
        return item
    }

    companion object {
        fun seeded() = InMemoryGroceryRepository(
            listOf(
                GroceryItem(
                    id = "item-1",
                    name = "Milk",
                    quantity = 1,
                    category = "Dairy",
                ),
                GroceryItem(
                    id = "item-2",
                    name = "Apples",
                    quantity = 6,
                    category = "Produce",
                ),
            ),
        )
    }
}
