package org.insbaixcamp.appfitnessa

import org.insbaixcamp.appfitnessa.tools.DateUtils
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.util.Calendar
import java.util.TimeZone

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

    @Test
    fun calcularEdat_aniversariAvui_comptaLAnyComplet() {
        // Arrange
        val dataNaixement = dataFaAnys(anys = 20, diesDeDiferencia = 0)

        // Act
        val edat = DateUtils.calcularEdat(dataNaixement)

        // Assert
        assertEquals(20, edat)
    }

    @Test
    fun calcularEdat_aniversariDema_encaraNoComptaLAny() {
        // Arrange
        val dataNaixement = dataFaAnys(anys = 20, diesDeDiferencia = 1)

        // Act
        val edat = DateUtils.calcularEdat(dataNaixement)

        // Assert
        assertEquals(19, edat)
    }

    // La data de naixement es desa a mitjanit UTC, igual que fa el calendari de l'app
    private fun dataFaAnys(anys: Int, diesDeDiferencia: Int): Long {
        val dia = Calendar.getInstance().apply {
            add(Calendar.DAY_OF_MONTH, diesDeDiferencia)
            add(Calendar.YEAR, -anys)
        }
        return Calendar.getInstance(TimeZone.getTimeZone("UTC")).apply {
            clear()
            set(dia.get(Calendar.YEAR), dia.get(Calendar.MONTH), dia.get(Calendar.DAY_OF_MONTH))
        }.timeInMillis
    }
}
