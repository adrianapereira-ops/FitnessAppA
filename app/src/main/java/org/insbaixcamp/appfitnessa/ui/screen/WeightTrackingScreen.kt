package org.insbaixcamp.appfitnessa.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.insbaixcamp.appfitnessa.model.WeightTracking
import org.insbaixcamp.appfitnessa.tools.CalcularIMC
import org.insbaixcamp.appfitnessa.ui.components.WeightTrackingItem
import org.insbaixcamp.appfitnessa.ui.theme.AppFitnessATheme
import java.util.Locale

@Composable
fun WeightTrackingScreen(
    pesActual: Double,
    pesObjectiu: Double,
    alçada: Int,
    weightTrackingList: List<WeightTracking>,
    onWeightAdded: (Double, WeightTracking) -> Unit
) {
    var pesNouText by rememberSaveable { mutableStateOf("") }
    var errorPes by remember { mutableStateOf<String?>(null) }
    val imc = CalcularIMC.calcularIMC(pesActual, alçada)
    val locale = LocalConfiguration.current.locales[0]

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        item {
            Row(modifier = Modifier.fillMaxWidth().padding(top = 12.dp)) {
                WeightSummaryCard(
                    label = "Pes actual",
                    value = pesActual.toDisplayWeight(locale),
                    modifier = Modifier.weight(1f),
                    valueModifier = Modifier.testTag("current_weight")
                )
                WeightSummaryCard("Pes objectiu", pesObjectiu.toDisplayWeight(locale), Modifier.weight(1f))
                WeightSummaryCard(
                    label = "IMC",
                    value = String.format(locale, "%.1f", imc),
                    modifier = Modifier.weight(1f),
                    valueModifier = Modifier.testTag("resultat_imc")
                )
            }
        }
        item {
            Column(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp)) {
                Text("Registra un nou pes", fontWeight = FontWeight.Bold)
                OutlinedTextField(
                    value = pesNouText,
                    onValueChange = { pesNouText = it; errorPes = null },
                    label = { Text("Pes en kg") },
                    isError = errorPes != null,
                    supportingText = { errorPes?.let { Text(it) } },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth().testTag("camp_pes")
                )
                Button(
                    onClick = {
                        val pesDouble = pesNouText.trim().replace(',', '.').toDoubleOrNull()
                        if (pesDouble != null && pesDouble in 1.0..500.0) {
                            val tracking = WeightTracking(System.currentTimeMillis(), pesDouble)
                            onWeightAdded(pesDouble, tracking)
                            pesNouText = ""
                            errorPes = null
                        } else {
                            errorPes = "Introdueix un pes entre 1 i 500 kg."
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    enabled = pesNouText.isNotBlank()
                ) {
                    Text("Guardar pes")
                }
            }
        }
        item {
            Card(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp),
                shape = RoundedCornerShape(12.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    val diff = pesActual - pesObjectiu
                    val diffText = when {
                        diff > 0 -> "Falten ${String.format(locale, "%.1f", diff)} kg per a l'objectiu"
                        diff < 0 -> "Estàs ${String.format(locale, "%.1f", -diff)} kg per sota de l'objectiu"
                        else -> "Has arribat al teu pes objectiu!"
                    }
                    Text("Evolució del pes", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                    Text(diffText, modifier = Modifier.padding(top = 4.dp), fontSize = 14.sp)
                    Text("Total de registres: ${weightTrackingList.size}", modifier = Modifier.padding(top = 4.dp), fontSize = 12.sp)
                }
            }
        }
        item {
            Text(
                text = "Últims registres",
                modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 4.dp),
                fontWeight = FontWeight.Bold
            )
        }
        if (weightTrackingList.isEmpty()) {
            item {
                Box(
                    modifier = Modifier.fillMaxWidth().padding(32.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "Encara no hi ha registres de pes.\nAfegeix-ne un amunt!",
                        textAlign = TextAlign.Center,
                        color = Color.Gray
                    )
                }
            }
        } else {
            items(
                items = weightTrackingList.asReversed(),
                key = { weightTracking -> weightTracking.data }
            ) { weightTracking ->
                WeightTrackingItem(weightTracking)
            }
        }
    }
}

@Composable
private fun WeightSummaryCard(
    label: String,
    value: String,
    modifier: Modifier = Modifier,
    valueModifier: Modifier = Modifier
) {
    Card(modifier = modifier.padding(horizontal = 4.dp, vertical = 4.dp)) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(vertical = 10.dp, horizontal = 4.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(label, textAlign = TextAlign.Center, fontSize = 12.sp)
            Text(value, modifier = valueModifier, textAlign = TextAlign.Center, fontWeight = FontWeight.Bold, fontSize = 16.sp)
        }
    }
}

private fun Double.toDisplayWeight(locale: Locale): String = String.format(locale, "%.1f kg", this)

@Preview(showBackground = true)
@Composable
fun WeightTrackingScreenPreview() {
    AppFitnessATheme {
        WeightTrackingScreen(
            pesActual = 75.0,
            pesObjectiu = 70.0,
            alçada = 175,
            weightTrackingList = listOf(WeightTracking(System.currentTimeMillis(), 75.0)),
            onWeightAdded = { _, _ -> }
        )
    }
}
