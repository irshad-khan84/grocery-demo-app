package com.example.grocery

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue
import org.http4k.core.Body
import org.http4k.core.Method
import org.http4k.core.Request
import org.http4k.core.Status
import org.http4k.format.Jackson.auto

class GroceryAppTest {
    private val healthLens = Body.auto<HealthResponse>().toLens()
    private val createItemLens = Body.auto<CreateGroceryItemRequest>().toLens()
    private val groceryItemLens = Body.auto<GroceryItem>().toLens()
    private val groceryItemsLens = Body.auto<List<GroceryItem>>().toLens()

    @Test
    fun `returns the seeded grocery items`() {
        val response = app()(Request(Method.GET, "/api/items"))

        assertEquals(Status.OK, response.status)
        assertEquals(2, groceryItemsLens(response).size)
        assertTrue(response.bodyString().contains("Milk"))
    }

    @Test
    fun `creates a grocery item`() {
        val handler = app(InMemoryGroceryRepository())
        val createRequest = CreateGroceryItemRequest(
            name = "Brown Bread",
            quantity = 2,
            category = "Bakery",
        )

        val response = handler(
            createItemLens(
                createRequest,
                Request(Method.POST, "/api/items"),
            ),
        )

        assertEquals(Status.CREATED, response.status)
        assertTrue(response.header("Location")!!.startsWith("/api/items/"))
        assertEquals("Brown Bread", groceryItemLens(response).name)
    }

    @Test
    fun `reports service health`() {
        val response = app()(Request(Method.GET, "/health"))

        assertEquals(Status.OK, response.status)
        assertEquals("ok", healthLens(response).status)
    }
}
