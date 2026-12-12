package org.insbaixcamp.appfitnessa

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.compose.ui.test.performTextClearance
import androidx.compose.ui.test.performTextInput
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.insbaixcamp.appfitnessa.ui.theme.AppFitnessATheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class ProfileEditIntegrationTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun editarPerfil_actualitzaElNomIFluixDeGuardat() {
        composeTestRule.setContent {
            AppFitnessATheme {
                FitnessApp()
            }
        }

        // Verificar el nom inicial
        composeTestRule.onNodeWithText("Laia Soler").assertIsDisplayed()

        // Clic a l'icona d'editar perfil
        composeTestRule.onNodeWithContentDescription("Editar perfil").performClick()

        // Comprovar que estem a la pantalla d'edició
        composeTestRule.onNodeWithText("Dades personals").assertIsDisplayed()

        // Canviar el nom
        composeTestRule.onNodeWithText("Nom complet").performTextClearance()
        composeTestRule.onNodeWithText("Nom complet").performTextInput("Marta Garcia")

        // Guardar dades
        composeTestRule.onNodeWithText("Guardar dades").performScrollTo().performClick()

        // Verificar que hem tornat al perfil i el nom s'ha actualitzat
        composeTestRule.onNodeWithText("Marta Garcia").assertIsDisplayed()
    }
}
