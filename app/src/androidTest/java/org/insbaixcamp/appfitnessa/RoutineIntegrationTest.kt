package org.insbaixcamp.appfitnessa

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.insbaixcamp.appfitnessa.ui.screen.RoutineScreen
import org.insbaixcamp.appfitnessa.ui.theme.AppFitnessATheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class RoutineIntegrationTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun afegirIEliminarRutina_actualitzaLaLlista() {
        composeTestRule.setContent {
            AppFitnessATheme {
                RoutineScreen()
            }
        }
        val missatgeBuit = "Encara no tens cap rutina. Afegeix-ne una per començar."
        composeTestRule.onNodeWithText(missatgeBuit).assertIsDisplayed()

        // Afegir una rutina des del diàleg
        composeTestRule.onNodeWithText("Afegir rutina").performClick()
        composeTestRule.onNodeWithText("Nom de la rutina").performTextInput("Cardio")
        composeTestRule.onNodeWithText("Afegir").performClick()

        composeTestRule.onNodeWithText("Cardio").assertIsDisplayed()
        composeTestRule.onNodeWithText(missatgeBuit).assertDoesNotExist()

        // Eliminar-la
        composeTestRule.onNodeWithContentDescription("Eliminar rutina").performClick()

        composeTestRule.onNodeWithText("Cardio").assertDoesNotExist()
        composeTestRule.onNodeWithText(missatgeBuit).assertIsDisplayed()
    }
}
