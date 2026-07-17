package com.example.ex_libris_server

import com.example.ex_libris_server.model.LibrarySnapshot
import io.ktor.server.application.*
import io.ktor.server.plugins.contentnegotiation.*
import io.ktor.serialization.kotlinx.json.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

// In-memory storage of the last backup snapshot.
// This is sufficient for demo/testing; a real implementation would use a database or files.
private var lastSnapshot: LibrarySnapshot? = null

fun Application.configureRouting() {

    // Install JSON content negotiation so LibrarySnapshot can be serialized/deserialized.
    install(ContentNegotiation) {
        json()
    }

    routing {
        get("/") {
            call.respondText("Hello, World!")
        }

        // Health check endpoint for monitoring and automated checks.
        get("/health") {
            call.respondText("OK")
        }

        // Return the last stored snapshot, or an empty one if none.
        get("/backup") {
            call.respond(lastSnapshot ?: LibrarySnapshot())
        }

        // Store a new snapshot from the request body.
        post("/backup") {
            val snapshot = call.receive<LibrarySnapshot>()
            lastSnapshot = snapshot
            call.respondText("Backup stored")
        }
    }
}