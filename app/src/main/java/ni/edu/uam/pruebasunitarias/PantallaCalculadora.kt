package ni.edu.uam.pruebasunitarias

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.Spacer
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp

@Composable
fun PantallaCalculadora(modifier: Modifier = Modifier) {

    val calculadora = Calculadora()
    var resultado by remember { mutableStateOf("") }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Calculadora de prueba",
            style = MaterialTheme.typography.headlineSmall
        )

        Row(
            modifier = Modifier.padding(top = 16.dp)
        ) {
            Button(
                modifier = Modifier.testTag("botonCalcular"),
                onClick = {
                    resultado = calculadora.sumar(5, 3).toString()
                }
            ) {
                Text(text = "Sumar")
            }

            Spacer(modifier = Modifier.width(12.dp))

            Button(
                modifier = Modifier.testTag("botonRestar"),
                onClick = {
                    resultado = calculadora.restar(5, 3).toString()
                }
            ) {
                Text(text = "Restar")
            }
        }

        Text(
            text = resultado,
            modifier = Modifier
                .padding(top = 16.dp)
                .testTag("resultado"),
            style = MaterialTheme.typography.headlineMedium
        )
    }
}