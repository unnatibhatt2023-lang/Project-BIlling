package com.example.billing.api

import com.example.billing.Bill
import io.micronaut.serde.annotation.Serdeable
import java.math.BigDecimal
import com.example.billing.Specialty


fun Bill.toResponse(): BillResponse {
    return BillResponse(
        fees = this.fees,
        discount = this.discount,
        GST = this.GST,
        total = this.total,
        insurance = this.insurance,
        copay = this.copay
    )
}


@Serdeable
data class BillRequest(
    val specialty: Specialty,
    val yearsOfExp: Int,
    val priorCompletedVisits: Int,
    val dob: String,
    val age: Int
)

@Serdeable
data class BillResponse(
    val fees: BigDecimal,
    val discount: BigDecimal,
    val GST: BigDecimal,
    val total: BigDecimal,
    val insurance: BigDecimal,
    val copay: BigDecimal
)
