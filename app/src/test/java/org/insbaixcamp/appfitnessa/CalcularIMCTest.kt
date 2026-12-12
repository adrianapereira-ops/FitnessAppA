package org.insbaixcamp.appfitnessa

import org.insbaixcamp.appfitnessa.tools.CalcularIMC
import org.junit.Assert.assertEquals
import org.junit.Test

/**
 * Proves unitàries del càlcul de l'IMC: casos normals, casos límit i entrades no vàlides.
 */
class CalcularIMCTest {

    @Test
    fun calcularIMC_pes70Alçada170_retorna2422() {
        // Arrange
        val pes = 70.0
        val alçada = 170

        // Act
        val resultat = CalcularIMC.calcularIMC(pes, alçada)

        // Assert
        assertEquals(24.22, resultat, TOLERANCIA)
    }

    @Test
    fun calcularIMC_pes85Alçada180_retorna2623() {
        // Arrange
        val pes = 85.0
        val alçada = 180

        // Act
        val resultat = CalcularIMC.calcularIMC(pes, alçada)

        // Assert
        assertEquals(26.23, resultat, TOLERANCIA)
    }

    @Test
    fun calcularIMC_pes75Alçada175_retorna2449() {
        // Arrange
        val pes = 75.0
        val alçada = 175

        // Act
        val resultat = CalcularIMC.calcularIMC(pes, alçada)

        // Assert
        assertEquals(24.49, resultat, TOLERANCIA)
    }

    @Test
    fun calcularIMC_pesZero_retornaZero() {
        // Arrange
        val pes = 0.0
        val alçada = 170

        // Act
        val resultat = CalcularIMC.calcularIMC(pes, alçada)

        // Assert
        assertEquals(0.0, resultat, TOLERANCIA)
    }

    @Test
    fun calcularIMC_alçadaZero_retornaZero() {
        // Arrange
        val pes = 70.0
        val alçada = 0

        // Act
        val resultat = CalcularIMC.calcularIMC(pes, alçada)

        // Assert
        assertEquals(0.0, resultat, TOLERANCIA)
    }

    @Test
    fun calcularIMC_pesNegatiu_retornaZero() {
        // Arrange
        val pes = -70.0
        val alçada = 170

        // Act
        val resultat = CalcularIMC.calcularIMC(pes, alçada)

        // Assert
        assertEquals(0.0, resultat, TOLERANCIA)
    }

    @Test
    fun calcularIMC_alçadaNegativa_retornaZero() {
        // Arrange
        val pes = 70.0
        val alçada = -170

        // Act
        val resultat = CalcularIMC.calcularIMC(pes, alçada)

        // Assert
        assertEquals(0.0, resultat, TOLERANCIA)
    }

    @Test
    fun calcularIMC_pesNoNumeric_retornaZero() {
        // Arrange
        val pes = Double.NaN
        val alçada = 170

        // Act
        val resultat = CalcularIMC.calcularIMC(pes, alçada)

        // Assert
        assertEquals(0.0, resultat, TOLERANCIA)
    }

    private companion object {
        // El resultat s'arrodoneix a dos decimals
        const val TOLERANCIA = 0.001
    }
}
