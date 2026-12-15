package com.example.billing

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import java.math.BigDecimal

class BillCalTest {

    @Test
    fun `fee on specialty and experience`() {
        assertEquals(BigDecimal("800"), consultationCharges(Specialty.Ortho, 15))
        assertEquals(BigDecimal("800"), consultationCharges(Specialty.Ortho, 19))
        assertEquals(BigDecimal("1000"), consultationCharges(Specialty.Ortho, 20))
        assertEquals(BigDecimal("1000"), consultationCharges(Specialty.Ortho, 29))
        assertEquals(BigDecimal("1500"), consultationCharges(Specialty.Ortho, 30))
        assertEquals(BigDecimal("2000"), consultationCharges(Specialty.Cardio, 35))
        assertEquals(BigDecimal("2000"), consultationCharges(Specialty.Cardio, 30))
        assertEquals(BigDecimal("1000"), consultationCharges(Specialty.Cardio, 19))

    }

    @Test
    fun `zero visits gives zero discount`() {
        val result = countvisit(0)
        assertEquals(0, result)
    }

    @Test
    fun `one visit gives one percent`() {
        val result = countvisit(1)
        assertEquals(1, result)
    }

    @Test
    fun `two visit gives two percent`() {
        val result = countvisit(2)
        assertEquals(2, result)
    }


    @Test
    fun `ten visit gives ten percent`() {
        val result = countvisit(10)
        assertEquals(10, result)
    }

    @Test
    fun `fourteen visit gives ten percent`() {
        val result = countvisit(14)
        assertEquals(10, result)
    }

    @Test
    fun `example from assignment`() {
        val bill = calculateBill(BigDecimal("800"), 3)

        assertEquals(BigDecimal("24.00"), bill.discount)
        assertEquals(BigDecimal("93.12"), bill.GST)
        assertEquals(BigDecimal("869.12"), bill.total)
        assertEquals(BigDecimal("782.21"), bill.insurance)
        assertEquals(BigDecimal("86.91"), bill.copay)
    }
    
    @Test
    fun `calculate age`() {
        val dob = java.time.LocalDate.of(2000, 1, 1)
        val age = calculateAge(dob, java.time.LocalDate.of(2024, 1, 1))
        assertEquals(24, age)           
    }

}
