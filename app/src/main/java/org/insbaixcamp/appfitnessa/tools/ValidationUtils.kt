package org.insbaixcamp.appfitnessa.tools

object ValidationUtils {
    /**
     * Valida si un text representa un pes vàlid (més gran que 0.0)
     */
    fun esPesTextValid(text: String?): Boolean {
        val valDouble = text?.toDoubleOrNull()
        return valDouble != null && valDouble > 0.0
    }

    /**
     * Valida si un valor numèric de pes és vàlid
     */
    fun esPesValid(pes: Double?): Boolean {
        return pes != null && pes > 0.0
    }

    /**
     * Valida si l'alçada en cm és vàlida
     */
    fun esAlçadaValida(alçada: Int?): Boolean {
        return alçada != null && alçada > 0
    }

    /**
     * Valida si una adreça d'email té un format bàsic vàlid
     */
    fun esEmailValid(email: String?): Boolean {
        if (email.isNullOrBlank()) return false
        return email.contains("@") && email.contains(".") && !email.startsWith("@") && !email.endsWith(".")
    }
}
