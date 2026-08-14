package com.example.grocery

import org.http4k.server.Undertow
import org.http4k.server.asServer

fun main() {
    val port = System.getenv("PORT")?.toIntOrNull() ?: 8080
    app().asServer(Undertow(port)).start()
    println("Grocery demo app started on http://localhost:$port")
}
