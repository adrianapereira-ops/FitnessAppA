package org.insbaixcamp.appfitnessa

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableDoubleStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertTextEquals
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextClearance
import androidx.compose.ui.test.performTextInput
import androidx.compose.ui.test.performTextReplacement
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.insbaixcamp.appfitnessa.model.WeightTracking
import org.insbaixcamp.appfitnessa.ui.screen.WeightTrackingScreen
import org.insbaixcamp.appfitnessa.ui.theme.AppFitnessATheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import java.util.Locale

@RunWith(AndroidJUnit4::class)
class WeightTrackingIntegrationTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun afegirNouPes_actualitzaPesActualIAfagaUnRegistre() {
        mostrarPantallaDePes()

        // Comprovar pes actual inicial
        composeTestRule.onNodeWithTag("current_weight").assertTextEquals(pesFormatat(60.0))

        // Introduir un nou pes
        composeTestRule.onNodeWithText("Pes en kg").performTextClearance()
        composeTestRule.onNodeWithText("Pes en kg").performTextInput("62.5")

        // Fer clic al botó Guardar pes
        composeTestRule.onNodeWithText("Guardar pes").performClick()
        // Verificar que el pes actual s'ha actualitzat
        composeTestRule
            .onNodeWithTag("current_weight")
            .assertIsDisplayed()
            .assertTextEquals(pesFormatat(62.5))

        // Verificar que s'ha afegit un registre
        composeTestRule
            .onNodeWithTag("weight_history_item")
            .assertIsDisplayed()
            .assertTextEquals("62.5 kg")
    }

    @Test
    fun guardarPes_recalculaIMC() {
        mostrarPantallaDePes()
        // 60 kg i 170 cm: 60 / 1.70² = 20.76
        composeTestRule.onNodeWithTag("resultat_imc").assertTextEquals(decimal(20.8))

        composeTestRule.onNodeWithTag("camp_pes").performTextReplacement("80")
        composeTestRule.onNodeWithText("Guardar pes").performClick()

        // 80 kg i 170 cm: 80 / 1.70² = 27.68
        composeTestRule.onNodeWithTag("resultat_imc").assertTextEquals(decimal(27.7))
    }

    @Test
    fun guardarPesNoValid_mostraErrorINoCanviaElPes() {
        mostrarPantallaDePes()

        composeTestRule.onNodeWithTag("camp_pes").performTextReplacement("0")
        composeTestRule.onNodeWithText("Guardar pes").performClick()

        composeTestRule.onNodeWithText("Introdueix un pes entre 1 i 500 kg.").assertIsDisplayed()
        composeTestRule.onNodeWithTag("current_weight").assertTextEquals(pesFormatat(60.0))
        composeTestRule.onNodeWithTag("weight_history_item").assertDoesNotExist()
    }

    // Mostra la pantalla amb un estat inicial de 60 kg, 170 cm i cap registre
    private fun mostrarPantallaDePes() {
        composeTestRule.setContent {
            var pes by remember { mutableDoubleStateOf(60.0) }
            val registres = remember { mutableStateListOf<WeightTracking>() }
            AppFitnessATheme {
                WeightTrackingScreen(
                    pesActual = pes,
                    pesObjectiu = 58.0,
                    alçada = 170,
                    weightTrackingList = registres,
                    onWeightAdded = { nouPes, registre ->
                        pes = nouPes
                        registres.add(registre)
                    }
                )
            }
        }
    }

    // L'app mostra els decimals amb el format de l'idioma del dispositiu
    private fun decimal(valor: Double) = String.format(Locale.getDefault(), "%.1f", valor)

    private fun pesFormatat(pes: Double) = "${decimal(pes)} kg"
}
