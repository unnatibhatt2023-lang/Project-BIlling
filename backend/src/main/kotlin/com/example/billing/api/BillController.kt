package com.example.billing.api

import com.example.billing.calculateBill
import com.example.billing.consultationCharges
import com.example.billing.Bill
import io.micronaut.serde.annotation.Serdeable
import java.math.BigDecimal
import com.example.billing.Specialty    
import io.micronaut.http.annotation.Controller
import io.micronaut.http.annotation.Post
import io.micronaut.http.annotation.Body

@Controller("/api/bill")
class BillController {
    @Post
    fun createBill(@Body billRequest: BillRequest): BillResponse {
        val fees = consultationCharges(billRequest.specialty, billRequest.yearsOfExp)
        return calculateBill(fees, billRequest.priorCompletedVisits).toResponse()
    }
}
