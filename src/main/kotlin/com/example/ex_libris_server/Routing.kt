package com.example.ex_libris_server

import io.ktor.server.application.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Application.configureRouting() {
    routing {
        get("/") {
            call.respondText("Hello, World!")
        }

        // Health check endpoint for monitoring and automated checks.
        get("/health") {
            call.respondText("OK")
        }
    }
}