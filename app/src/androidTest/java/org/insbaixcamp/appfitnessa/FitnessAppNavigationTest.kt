package org.insbaixcamp.appfitnessa

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasClickAction
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextReplacement
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.insbaixcamp.appfitnessa.ui.theme.AppFitnessATheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class FitnessAppNavigationTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun navegarEntrePantalles_canviaElContingutCorrectament() {
        composeTestRule.setContent {
            AppFitnessATheme {
                FitnessApp()
            }
        }

        // Pantalla inicial: Perfil
        composeTestRule.onNodeWithText("Laia Soler").assertIsDisplayed()
        composeTestRule.onNodeWithText("laia.soler@exemple.com").assertIsDisplayed()

        // Navegar a Pes
        composeTestRule.onNode(hasText("Pes") and hasClickAction()).performClick()
        composeTestRule.onNodeWithText("Registra un nou pes").assertIsDisplayed()
        composeTestRule.onNodeWithText("Pes actual").assertIsDisplayed()

        // Navegar a Exercicis
        composeTestRule.onNode(hasText("Exercicis") and hasClickAction()).performClick()

        // Navegar a Rutina
        composeTestRule.onNode(hasText("Rutina") and hasClickAction()).performClick()

        // Tornar a Perfil
        composeTestRule.onNode(hasText("Perfil") and hasClickAction()).performClick()
        composeTestRule.onNodeWithText("Laia Soler").assertIsDisplayed()
    }

    @Test
    fun guardarPes_actualitzaElPesDelPerfil() {
        composeTestRule.setContent {
            AppFitnessATheme {
                FitnessApp()
            }
        }
        composeTestRule.onNodeWithText("60.0 kg").assertIsDisplayed()

        // Registrar un pes nou a la pantalla de Pes
        composeTestRule.onNode(hasText("Pes") and hasClickAction()).performClick()
        composeTestRule.onNodeWithTag("camp_pes").performTextReplacement("62.5")
        composeTestRule.onNodeWithText("Guardar pes").performClick()

        // El perfil ha de mostrar el mateix pes
        composeTestRule.onNode(hasText("Perfil") and hasClickAction()).performClick()
        composeTestRule.onNodeWithText("62.5 kg").assertIsDisplayed()
    }
}
