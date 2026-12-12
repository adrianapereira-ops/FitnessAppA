package org.insbaixcamp.appfitnessa.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import org.insbaixcamp.appfitnessa.ui.theme.AppFitnessATheme

@Composable
fun RoutineScreen(routineList: MutableList<String> = remember { mutableStateListOf() }) {
    var mostraDialog by rememberSaveable { mutableStateOf(false) }
    var routineNova by rememberSaveable { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Les meves rutines")
        if (routineList.isEmpty()) {
            Text("Encara no tens cap rutina. Afegeix-ne una per començar.")
        } else {
            LazyColumn(modifier = Modifier.weight(1f)) {
                itemsIndexed(routineList, key = { index, name -> "$index-$name" }) { index, name ->
                    Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(start = 16.dp, end = 4.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(name, modifier = Modifier.weight(1f).padding(vertical = 12.dp))
                            IconButton(onClick = { routineList.removeAt(index) }) {
                                Icon(Icons.Default.Delete, contentDescription = "Eliminar rutina")
                            }
                        }
                    }
                }
            }
        }
        Button(onClick = { routineNova = ""; mostraDialog = true }, modifier = Modifier.fillMaxWidth()) {
            Text("Afegir rutina")
        }
    }

    if (mostraDialog) {
        AlertDialog(
            onDismissRequest = { mostraDialog = false },
            title = { Text("Nova rutina") },
            text = {
                OutlinedTextField(
                    value = routineNova,
                    onValueChange = { routineNova = it },
                    label = { Text("Nom de la rutina") },
                    singleLine = true
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        val nom = routineNova.trim()
                        if (nom.isNotEmpty()) {
                            routineList.add(nom)
                            mostraDialog = false
                        }
                    },
                    enabled = routineNova.isNotBlank()
                ) { Text("Afegir") }
            },
            dismissButton = {
                TextButton(onClick = { mostraDialog = false }) { Text("Cancel·lar") }
            }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun RoutineScreenPreview() {
    AppFitnessATheme {
        RoutineScreen(routineList = mutableListOf("Força", "Cardio"))
    }
}
