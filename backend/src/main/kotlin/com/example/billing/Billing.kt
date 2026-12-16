package com.example.billing

import java.math.BigDecimal
import java.math.RoundingMode
import java.time.LocalDate
import java.time.Period

enum class Specialty { Ortho, Cardio, Dermatology, Rheumatology }

private val FEES: Map<Specialty, List<BigDecimal>> = mapOf(
    Specialty.Ortho to listOf("800", "1000", "1500").map { BigDecimal(it) },
    Specialty.Cardio to listOf("1000", "1500", "2000").map { BigDecimal(it) },
    Specialty.Dermatology to listOf("900", "1200", "1700").map { BigDecimal(it) },
    Specialty.Rheumatology to listOf("950", "1250", "1750").map { BigDecimal(it) },
)


fun consultationCharges(specialty: Specialty, yearsOfExp: Int): BigDecimal {
    val tier = when {
        yearsOfExp < 20 -> 0
        yearsOfExp < 30 -> 1
        else -> 2
    }
    return FEES.getValue(specialty)[tier]
}

fun countvisit(visits: Int): Int {
    return minOf(visits, 10)
}

data class Bill(
    val fees: BigDecimal,
    val discount: BigDecimal,
    val GST: BigDecimal,
    val total: BigDecimal,
    val insurance: BigDecimal,
    val copay: BigDecimal,
)


fun calculateBill(fees: BigDecimal, priorCompletedVisits: Int): Bill {
    val discountRate = BigDecimal(countvisit(priorCompletedVisits)).movePointLeft(2)    
    val discount = money(fees * discountRate)
    val taxvalue = fees - discount
    val tax = money(taxvalue * BigDecimal("0.12"))
    val total = taxvalue + tax
    val insuranceCovers = money(total * BigDecimal("0.90"))
    val copay = total - insuranceCovers

    return Bill(fees, discount, tax, total, insuranceCovers, copay)
}

private fun money(value: BigDecimal): BigDecimal {
    return value.setScale(2, RoundingMode.HALF_UP)
}
