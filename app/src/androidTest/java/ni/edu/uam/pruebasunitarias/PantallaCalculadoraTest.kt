package ni.edu.uam.pruebasunitarias

import androidx.compose.ui.test.assertTextEquals
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import ni.edu.uam.pruebasunitarias.ui.theme.PruebasUnitariasTheme
import org.junit.Rule
import org.junit.Test

class PantallaCalculadoraTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun verificarBotonSumarYResultado() {
        composeTestRule.setContent {
            PruebasUnitariasTheme {
                PantallaCalculadora()
            }
        }

        composeTestRule
            .onNodeWithTag("botonCalcular")
            .performClick()

        composeTestRule
            .onNodeWithTag("resultado")
            .assertTextEquals("8")
    }

    @Test
    fun verificarBotonRestarYResultado() {
        composeTestRule.setContent {
            PruebasUnitariasTheme {
                PantallaCalculadora()
            }
        }

        composeTestRule
            .onNodeWithTag("botonRestar")
            .performClick()

        composeTestRule
            .onNodeWithTag("resultado")
            .assertTextEquals("2")
    }
}