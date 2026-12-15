package com.example.billing.api

import io.micronaut.context.annotation.Property
import io.micronaut.context.annotation.Requires
import io.micronaut.core.async.publisher.Publishers
import io.micronaut.http.HttpRequest
import io.micronaut.http.MediaType
import io.micronaut.http.client.HttpClient
import io.micronaut.http.client.annotation.Client
//import io.micronaut.security.authentication.Authentication
//import io.micronaut.security.filters.AuthenticationFetcher
import io.micronaut.test.extensions.junit5.annotation.MicronautTest
import jakarta.inject.Singleton
import org.junit.jupiter.api.Assertions.assertDoesNotThrow
import org.junit.jupiter.api.function.ThrowingSupplier
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import org.reactivestreams.Publisher
import java.math.BigDecimal
import io.micronaut.http.HttpStatus
import com.example.billing.Specialty

//@Property(name = "spec.name", value = "PlanControllerAuthenticatedTest") 

@MicronautTest 
class BillAPITest(@Client("/") val httpClient: HttpClient) { 

    @Test
    fun `Controller Test`() {
        val request = HttpRequest.POST("/api/bill", BillRequest(specialty = Specialty.Ortho, yearsOfExp = 15, priorCompletedVisits = 3,  dob = "2000-01-01", age = 26))
        val response = httpClient.toBlocking().exchange(request, BillResponse::class.java)
        assertEquals(HttpStatus.OK, response.status)
        assertEquals(BigDecimal("800"), response.body()!!.fees)
        assertEquals(BigDecimal("869.12"), response.body()!!.total)
        assertEquals(BigDecimal("86.91"), response.body()!!.copay)
    }

}
