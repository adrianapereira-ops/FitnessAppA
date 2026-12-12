package org.insbaixcamp.appfitnessa.ui.screen

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import org.insbaixcamp.appfitnessa.model.Exercise
import org.insbaixcamp.appfitnessa.ui.components.ExerciseItem
import org.insbaixcamp.appfitnessa.ui.theme.AppFitnessATheme
import org.insbaixcamp.appfitnessa.vm.ExerciseViewModel

@Composable
fun ExerciseScreen(exerciseViewModel: ExerciseViewModel = viewModel()) {
    val isInInspectionMode = LocalInspectionMode.current

    var cercaTmp by rememberSaveable { mutableStateOf("") }

    val exercises = if (isInInspectionMode) {
        getPreviewExercises().filter { it.name.contains(cercaTmp, ignoreCase = true) }
    } else {
        exerciseViewModel.exercises.filter {
            it.name.contains(cercaTmp, ignoreCase = true)
        }
    }

    val listState = rememberLazyListState()
    val nearEnd by remember(listState, exerciseViewModel, isInInspectionMode) {
        derivedStateOf {
            if (isInInspectionMode) {
                false
            } else {
                val last = listState.layoutInfo.visibleItemsInfo
                    .lastOrNull()?.index ?: -1
                val total = exerciseViewModel.exercises.size
                total > 0 && last >= 0 && last >= total - 6
            }
        }
    }

    LaunchedEffect(nearEnd, isInInspectionMode) {
        if (!isInInspectionMode && nearEnd && !exerciseViewModel.isLoading && exerciseViewModel.error == null) {
            exerciseViewModel.loadMore()
        }
    }

    val isLoading = if (isInInspectionMode) false else exerciseViewModel.isLoading
    val error = if (isInInspectionMode) null else exerciseViewModel.error
    val onRetry: () -> Unit = if (isInInspectionMode) {
        {}
    } else {
        { exerciseViewModel.loadExercises() }
    }

    Column(
        modifier = Modifier.fillMaxSize(),
    ) {
        OutlinedTextField(
            label = { Text("Cerca") },
            value = cercaTmp,
            onValueChange = { cercaTmp = it },
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        )

        Text(
            text = "Dades d'exercicis: ExerciseDB · AscendAPI",
            modifier = Modifier.padding(start = 16.dp, end = 16.dp, bottom = 4.dp),
            color = Color.Gray
        )

        Box(modifier = Modifier.weight(1f).fillMaxWidth()) {
            when {
                isLoading && exercises.isEmpty() -> {
                    CircularProgressIndicator(
                        modifier = Modifier.align(Alignment.Center)
                    )
                }
                error != null && exercises.isEmpty() -> {
                    Column(
                        modifier = Modifier
                            .align(Alignment.Center)
                            .padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = error,
                            color = Color.Red
                        )
                        Button(
                            onClick = onRetry,
                            modifier = Modifier.padding(top = 8.dp)
                        ) {
                            Text("Reintentar")
                        }
                    }
                }
                exercises.isEmpty() -> {
                    Text(
                        text = "No s'han trobat exercicis",
                        modifier = Modifier
                            .align(Alignment.Center)
                            .padding(16.dp),
                        color = Color.Gray
                    )
                }
                else -> {
                    LazyColumn(state = listState, modifier = Modifier.fillMaxSize()) {
                        items(
                            items = exercises,
                            key = { it.exerciseId }
                        ) { exercise ->
                            ExerciseItem(exercise)
                        }
                    }
                }
            }
        }
    }
}

private fun getPreviewExercises(): List<Exercise> {
    return listOf(
        Exercise(
            exerciseId = "1",
            name = "Flexions (Push-ups)",
            gifUrl = "",
            bodyParts = listOf("Pit"),
            equipments = listOf("Pes corporal"),
            targetMuscles = listOf("Pectorals"),
            instructions = listOf("Baixa i puja")
        ),
        Exercise(
            exerciseId = "2",
            name = "Esquatons (Squats)",
            gifUrl = "",
            bodyParts = listOf("Cames"),
            equipments = listOf("Pes corporal"),
            targetMuscles = listOf("Quàdriceps"),
            instructions = listOf("Flexiona els genolls")
        )
    )
}

@Preview(showBackground = true)
@Composable
fun ExercisesScreenPreview() {
    AppFitnessATheme {
        ExerciseScreen()
    }
}
