package org.insbaixcamp.appfitnessa

import org.insbaixcamp.appfitnessa.tools.DateUtils
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.util.Calendar

class DateUtilsTest {

    @Test
    fun calcularEdat_dataNaixementValida_retornaEdatPositiva() {
        // Data de naixement: 1 de Gener de 1990
        val cal = Calendar.getInstance().apply {
            set(1990, Calendar.JANUARY, 1, 0, 0, 0)
        }
        val edat = DateUtils.calcularEdat(cal.timeInMillis)
        assertTrue(edat >= 34)
    }

    @Test
    fun calcularEdat_dataZero_retornaZero() {
        val edat = DateUtils.calcularEdat(0L)
        assertEquals(0, edat)
    }

    @Test
    fun calcularEdat_dataNegativa_retornaZero() {
        val edat = DateUtils.calcularEdat(-1000L)
        assertEquals(0, edat)
    }

    @Test
    fun calcularEdat_dataFutura_retornaZero() {
        val calFutur = Calendar.getInstance().apply {
            add(Calendar.YEAR, 5)
        }
        val edat = DateUtils.calcularEdat(calFutur.timeInMillis)
        assertEquals(0, edat)
    }
}
