package org.insbaixcamp.appfitnessa

import org.insbaixcamp.appfitnessa.tools.ValidationUtils
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ValidationUtilsTest {

    @Test
    fun esPesTextValid_textNumeroPositiu_retornaTrue() {
        assertTrue(ValidationUtils.esPesTextValid("75.5"))
        assertTrue(ValidationUtils.esPesTextValid("60"))
    }

    @Test
    fun esPesTextValid_textInvalidONegatiu_retornaFalse() {
        assertFalse(ValidationUtils.esPesTextValid(null))
        assertFalse(ValidationUtils.esPesTextValid(""))
        assertFalse(ValidationUtils.esPesTextValid("abc"))
        assertFalse(ValidationUtils.esPesTextValid("-70.0"))
        assertFalse(ValidationUtils.esPesTextValid("0.0"))
    }

    @Test
    fun esPesValid_doublePositiu_retornaTrue() {
        assertTrue(ValidationUtils.esPesValid(70.5))
    }

    @Test
    fun esPesValid_doubleNullONegatiu_retornaFalse() {
        assertFalse(ValidationUtils.esPesValid(null as Double?))
        assertFalse(ValidationUtils.esPesValid(0.0))
        assertFalse(ValidationUtils.esPesValid(-10.0))
    }

    @Test
    fun esAlçadaValida_alçadaPositiva_retornaTrue() {
        assertTrue(ValidationUtils.esAlçadaValida(175))
    }

    @Test
    fun esAlçadaValida_alçadaNullOZeroONegativa_retornaFalse() {
        assertFalse(ValidationUtils.esAlçadaValida(null))
        assertFalse(ValidationUtils.esAlçadaValida(0))
        assertFalse(ValidationUtils.esAlçadaValida(-170))
    }

    @Test
    fun esEmailValid_emailCorrecte_retornaTrue() {
        assertTrue(ValidationUtils.esEmailValid("user@example.com"))
        assertTrue(ValidationUtils.esEmailValid("laia.soler@exemple.com"))
    }

    @Test
    fun esEmailValid_emailIncorrecte_retornaFalse() {
        assertFalse(ValidationUtils.esEmailValid(null))
        assertFalse(ValidationUtils.esEmailValid(""))
        assertFalse(ValidationUtils.esEmailValid("userexample.com"))
        assertFalse(ValidationUtils.esEmailValid("@example.com"))
        assertFalse(ValidationUtils.esEmailValid("user@example."))
    }
}
