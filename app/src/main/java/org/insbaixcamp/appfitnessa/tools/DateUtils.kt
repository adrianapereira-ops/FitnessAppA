package org.insbaixcamp.appfitnessa.tools

import java.util.Calendar
import java.util.TimeZone

object DateUtils {
    /**
     * Funcio per calcular l'edat a partir de la data de naixement
     * @param dataNaixement Data de naixement en format millis
     */
    fun calcularEdat(dataNaixement: Long): Int {
        if (dataNaixement <= 0L) return 0
        return try {
            val calNaixement = Calendar.getInstance(TimeZone.getTimeZone("UTC")).apply {
                timeInMillis = dataNaixement
            }
            val avui = Calendar.getInstance()

            val anyActual = avui.get(Calendar.YEAR)
            val mesActual = avui.get(Calendar.MONTH)
            val diaActual = avui.get(Calendar.DAY_OF_MONTH)

            val anyNaixement = calNaixement.get(Calendar.YEAR)
            val mesNaixement = calNaixement.get(Calendar.MONTH)
            val diaNaixement = calNaixement.get(Calendar.DAY_OF_MONTH)

            var edat = anyActual - anyNaixement

            if (mesActual < mesNaixement || (mesActual == mesNaixement && diaActual < diaNaixement)) {
                edat--
            }

            if (edat < 0) 0 else edat
        } catch (_: Exception) {
            0
        }
    }
}
