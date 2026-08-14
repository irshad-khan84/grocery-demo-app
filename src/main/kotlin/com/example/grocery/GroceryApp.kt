package com.example.grocery

import org.http4k.core.Body
import org.http4k.core.HttpHandler
import org.http4k.core.Method
import org.http4k.core.Response
import org.http4k.core.Status
import org.http4k.core.then
import org.http4k.core.with
import org.http4k.filter.ServerFilters
import org.http4k.format.Jackson.auto
import org.http4k.routing.bind
import org.http4k.routing.path
import org.http4k.routing.routes

fun app(repository: GroceryRepository = InMemoryGroceryRepository.seeded()): HttpHandler {
    val createItemLens = Body.auto<CreateGroceryItemRequest>().toLens()
    val groceryItemLens = Body.auto<GroceryItem>().toLens()
    val groceryItemsLens = Body.auto<List<GroceryItem>>().toLens()
    val healthLens = Body.auto<HealthResponse>().toLens()

    val routes = routes(
        "/" bind Method.GET to {
            Response(Status.OK).body("Grocery demo app is running")
        },
        "/health" bind Method.GET to {
            Response(Status.OK).with(healthLens of HealthResponse("ok"))
        },
        "/api/items" bind Method.GET to {
            Response(Status.OK).with(groceryItemsLens of repository.findAll())
        },
        "/api/items/{id}" bind Method.GET to { request ->
            val itemId = request.path("id")
                ?: return@to Response(Status.BAD_REQUEST).body("Missing item id")

            val item = repository.findById(itemId)
                ?: return@to Response(Status.NOT_FOUND).body("Grocery item $itemId was not found")

            Response(Status.OK).with(groceryItemLens of item)
        },
        "/api/items" bind Method.POST to { request ->
            val created = repository.save(createItemLens(request))

            Response(Status.CREATED)
                .header("Location", "/api/items/${created.id}")
                .with(groceryItemLens of created)
        },
    )

    return ServerFilters.CatchLensFailure().then(routes)
}
