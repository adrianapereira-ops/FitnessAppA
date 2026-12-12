package org.insbaixcamp.appfitnessa.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.style.TextOverflow
import coil.compose.AsyncImage
import org.insbaixcamp.appfitnessa.R
import org.insbaixcamp.appfitnessa.model.Exercise
import org.insbaixcamp.appfitnessa.ui.theme.AppFitnessATheme
import java.util.Locale
import java.util.Locale.getDefault
import androidx.compose.ui.platform.LocalLocale

@Composable
fun ExerciseItem(exercise: Exercise) {
    val locale = LocalLocale.current.platformLocale
    Card(Modifier
        .fillMaxWidth()
        .padding(horizontal = 16.dp, vertical = 4.dp)) {
        Row {
            AsyncImage(
                model = exercise.gifUrl,
                placeholder = painterResource(R.drawable.ic_launcher_foreground),
                contentDescription = exercise.name,
                error = painterResource(R.drawable.ic_launcher_foreground),
                contentScale = ContentScale.Crop,
                modifier = Modifier.padding(8.dp).size(88.dp)
            )

            Column(modifier = Modifier.padding(horizontal = 8.dp, vertical = 8.dp)) {
                Text(
                    text = exercise.name.replaceFirstChar {
                        if (it.isLowerCase()) {
                            it.titlecase(locale)
                        } else {
                            it.toString()
                        }
                    },
                    fontSize = 16.sp,
                    fontStyle = FontStyle.Italic,
                    fontWeight = FontWeight.Bold,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    exercise.bodyParts.joinToString(),
                    fontSize = 12.sp,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ExerciseItemPreview() {
    val exercise = Exercise(
        exerciseId = "1",
        name = "Pull-ups",
        gifUrl = "https://lorem.com/400/400",
        bodyParts = listOf("back"),
        equipments = listOf("bodyweight"),
        targetMuscles = listOf("lats"),
        instructions = listOf("Pull yourself up")
    )
    AppFitnessATheme {
        ExerciseItem(exercise)
    }
}
