package com.example.ex_libris_server

import io.ktor.client.request.get
import io.ktor.http.HttpStatusCode
import io.ktor.server.testing.testApplication
import junit.framework.TestCase.assertEquals
import org.junit.Test

class ServerTest {

    @Test
    fun `test root endpoint`() = testApplication {
        // Install the routing configuration from the main application.
        application {
            configureRouting()
        }

        // Verify server root returns 200.
        val response = client.get("/")
        assertEquals(HttpStatusCode.OK, response.status)
    }
}
