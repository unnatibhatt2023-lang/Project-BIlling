package com.example.billing

import java.math.BigDecimal

enum class Specialty { Ortho, Cardio }

private val FEES: Map<Specialty, List<BigDecimal>> = mapOf(
	Specialty.Ortho to listOf("800", "1000", "1500").map { BigDecimal(it) },
	Specialty.Cardio to listOf("1000", "1500", "2000").map { BigDecimal(it) },
)


fun consultationCharges(specialty: Specialty, yearsOfExp: Int): BigDecimal{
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
