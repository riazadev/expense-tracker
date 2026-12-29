package com.riazadev.expensetracker.domain

import java.math.BigDecimal
import java.math.RoundingMode
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale

object Formatters {

    private val MAX_AMOUNT = BigDecimal("9999999.99")

    private val dateFormatter = DateTimeFormatter.ofPattern("d MMM yyyy", Locale("es", "ES"))

    /**
     * Convierte céntimos a una cadena legible: 1234 -> "12,34 €"
     */
    fun formatCents(cents: Long): String {
        val euros = cents / 100
        val remainder = (cents % 100).toString().padStart(2, '0')
        return "$euros,$remainder €"
    }

    /**
     * Convierte céntimos al texto editable del formulario: 350 -> "3,50"
     */
    fun centsToInput(cents: Long): String =
        BigDecimal.valueOf(cents, 2).toPlainString().replace('.', ',')

    /**
     * Convierte el texto introducido por el usuario ("12,34" o "12.34") a céntimos.
     * Devuelve null si el formato no es válido.
     */
    fun parseAmountToCents(input: String): Long? {
        val normalized = input.trim().replace(',', '.')
        if (normalized.isEmpty()) return null
        val value = normalized.toBigDecimalOrNull() ?: return null
        if (value.signum() < 0 || value > MAX_AMOUNT) return null
        return value.setScale(2, RoundingMode.HALF_UP).movePointRight(2).toLong()
    }

    fun formatDate(epochDay: Long): String =
        LocalDate.ofEpochDay(epochDay).format(dateFormatter)
}
