package org.insbaixcamp.appfitnessa.ui.screen

import android.util.Patterns
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import org.insbaixcamp.appfitnessa.R
import org.insbaixcamp.appfitnessa.ui.components.CalendariPicker
import org.insbaixcamp.appfitnessa.ui.components.MenuDesplegable

@Composable
fun EditProfileScreen(
    nom: String,
    email: String,
    dataNaixement: Long,
    genere: String,
    alçada: Int,
    pes: Double,
    pesObjectiu: Double,
    objectiu: String,
    nivellActivitat: String,
    guardar: (String, String, Long, String, Int, Double, Double, String, String) -> Unit,
    cancelar: () -> Unit = {}
) {
    var nomNou: String by rememberSaveable { mutableStateOf(nom) }
    var emailNou: String by rememberSaveable { mutableStateOf(email) }
    var dataNaixementNou: Long by rememberSaveable { mutableLongStateOf(dataNaixement) }
    var genereNou: String by rememberSaveable { mutableStateOf(genere) }
    var alçadaNou: String by rememberSaveable { mutableStateOf(alçada.toString()) }
    var pesNou: String by rememberSaveable { mutableStateOf(pes.toString()) }
    var pesObjectiuNou: String by rememberSaveable { mutableStateOf(pesObjectiu.toString()) }
    var objectiuNou: String by rememberSaveable { mutableStateOf(objectiu) }
    var nivellActivitatNou: String by rememberSaveable { mutableStateOf(nivellActivitat) }
    var errorText by rememberSaveable { mutableStateOf<String?>(null) }

    val opcionsGenere = listOf("Masculí", "Femení", "Prefereixo no dir-ho")
    val opcionsObjectiu = listOf("Guanyar massa muscular", "Reduir pes", "Mantenir el meu pes")
    val opcionsNivellActivitat = listOf("Sedentari", "Lleuger", "Moderat", "Alt")

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .verticalScroll(rememberScrollState())
            .imePadding()
            .padding(16.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Image(
                painter = painterResource(id = R.drawable.ic_launcher_foreground),
                contentDescription = "Foto de perfil",
                modifier = Modifier
                    .size(88.dp)
                    .clip(CircleShape)
                    .background(Color.Black)
            )
            Text("Edita el teu perfil", modifier = Modifier.padding(start = 16.dp))
        }

        Text("Dades personals", modifier = Modifier.padding(top = 16.dp, bottom = 4.dp))
        OutlinedTextField(
            value = nomNou,
            onValueChange = { nomNou = it; errorText = null },
            label = { Text("Nom complet") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = emailNou,
            onValueChange = { emailNou = it; errorText = null },
            label = { Text("Email") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        CalendariPicker(
            label = "Data de naixement",
            selectedDateMillis = dataNaixementNou,
            onDateSelected = { dataNaixementNou = it },
            modifier = Modifier.fillMaxWidth()
        )
        MenuDesplegable(
            label = "Gènere",
            opcions = opcionsGenere,
            valorSeleccionat = genereNou,
            onValorSeleccionat = { genereNou = it },
            modifier = Modifier.fillMaxWidth()
        )

        Text("Dades físiques", modifier = Modifier.padding(top = 16.dp, bottom = 4.dp))
        OutlinedTextField(
            value = alçadaNou,
            onValueChange = { alçadaNou = it; errorText = null },
            label = { Text("Alçada (cm)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = pesNou,
            onValueChange = { pesNou = it; errorText = null },
            label = { Text("Pes actual (kg)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = pesObjectiuNou,
            onValueChange = { pesObjectiuNou = it; errorText = null },
            label = { Text("Pes objectiu (kg)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Text("Objectiu principal", modifier = Modifier.padding(top = 16.dp, bottom = 4.dp))
        MenuDesplegable(
            label = "Objectiu",
            opcions = opcionsObjectiu,
            valorSeleccionat = objectiuNou,
            onValorSeleccionat = { objectiuNou = it },
            modifier = Modifier.fillMaxWidth()
        )
        MenuDesplegable(
            label = "Nivell d'activitat",
            opcions = opcionsNivellActivitat,
            valorSeleccionat = nivellActivitatNou,
            onValorSeleccionat = { nivellActivitatNou = it },
            modifier = Modifier.fillMaxWidth()
        )

        errorText?.let {
            Text(it, color = MaterialTheme.colorScheme.error)
        }
        Row(
            modifier = Modifier.fillMaxWidth().padding(top = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            TextButton(onClick = cancelar, modifier = Modifier.weight(1f)) {
                Text("Cancel·lar")
            }
            Button(
                onClick = {
                    val alçadaValidada = alçadaNou.toIntOrNull()?.takeIf { it in 80..250 }
                    val pesValidat = pesNou.toDoubleOrNullCatalan()?.takeIf { it in 1.0..500.0 }
                    val pesObjectiuValidat = pesObjectiuNou.toDoubleOrNullCatalan()
                        ?.takeIf { it in 1.0..500.0 }

                    errorText = when {
                        nomNou.isBlank() -> "Escriu el teu nom."
                        !Patterns.EMAIL_ADDRESS.matcher(emailNou.trim()).matches() -> "Escriu un correu vàlid."
                        dataNaixementNou !in 1..System.currentTimeMillis() -> "Tria una data de naixement vàlida."
                        alçadaValidada == null -> "L'alçada ha d'estar entre 80 i 250 cm."
                        pesValidat == null -> "El pes ha d'estar entre 1 i 500 kg."
                        pesObjectiuValidat == null -> "El pes objectiu ha d'estar entre 1 i 500 kg."
                        else -> null
                    }

                    if (errorText == null) {
                        guardar(
                            nomNou.trim(), emailNou.trim(), dataNaixementNou, genereNou,
                            alçadaValidada!!, pesValidat!!, pesObjectiuValidat!!,
                            objectiuNou, nivellActivitatNou
                        )
                    }
                },
                modifier = Modifier.weight(1f)
            ) {
                Text("Guardar dades")
            }
        }
    }
}

private fun String.toDoubleOrNullCatalan(): Double? = trim().replace(',', '.').toDoubleOrNull()
