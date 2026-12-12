package org.insbaixcamp.appfitnessa

import android.annotation.SuppressLint
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.EditCalendar
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material.icons.filled.MonitorWeight
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableDoubleStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.listSaver
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.runtime.toMutableStateList
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import com.google.firebase.FirebaseApp
import com.google.firebase.auth.FirebaseAuth
import org.insbaixcamp.appfitnessa.model.WeightTracking
import org.insbaixcamp.appfitnessa.ui.screen.EditProfileScreen
import org.insbaixcamp.appfitnessa.ui.screen.ExerciseScreen
import org.insbaixcamp.appfitnessa.ui.screen.ProfileScreen
import org.insbaixcamp.appfitnessa.ui.screen.RoutineScreen
import org.insbaixcamp.appfitnessa.ui.screen.WeightTrackingScreen
import org.insbaixcamp.appfitnessa.ui.theme.AppFitnessATheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        iniciarSessioAnonima()
        setContent {
            AppFitnessATheme {
                FitnessApp()
            }
        }
    }

    private fun iniciarSessioAnonima() {
        // Sense google-services.json Firebase no està configurat i getInstance() tancaria l'app
        if (FirebaseApp.getApps(this).isEmpty()) {
            Log.w(TAG, "Firebase no configurat: falta google-services.json")
            return
        }

        val auth = FirebaseAuth.getInstance()
        auth.signInAnonymously()
            .addOnCompleteListener(this) { task ->
                if (task.isSuccessful) {
                    // Sign in success, update UI with the signed-in user's information
                    Log.d(TAG, "signInAnonymously:success")
                } else {
                    // If sign in fails, display a message to the user.
                    Log.w(TAG, "signInAnonymously:failure", task.exception)
                    Toast.makeText(
                        baseContext,
                        "Authentication failed.",
                        Toast.LENGTH_SHORT,
                    ).show()
                }
            }
    }

    private companion object {
        const val TAG = "MainActivity"
    }
}

// Permeten conservar les llistes quan es gira la pantalla
private val weightTrackingListSaver = listSaver<SnapshotStateList<WeightTracking>, Any>(
    save = { llista -> llista.flatMap { listOf(it.data, it.pes) } },
    restore = { valors ->
        valors.chunked(2)
            .map { (data, pes) -> WeightTracking(data as Long, pes as Double) }
            .toMutableStateList()
    }
)

private val routineListSaver = listSaver<SnapshotStateList<String>, String>(
    save = { it.toList() },
    restore = { it.toMutableStateList() }
)

enum class Screen(val label: String, val icon: ImageVector) {
    PROFILE("Perfil", Icons.Default.Person),
    WEIGHT_TRACKING("Pes", Icons.Default.MonitorWeight),
    EXERCISE("Exercicis", Icons.Default.FitnessCenter),
    ROUTINE("Rutina", Icons.Default.EditCalendar)
}

@SuppressLint("ViewModelConstructorInComposable")
@Composable
fun FitnessApp() {
    var currentScreen by rememberSaveable { mutableStateOf(Screen.PROFILE) }

    var nom: String by rememberSaveable { mutableStateOf("Laia Soler") }
    var email: String by rememberSaveable { mutableStateOf("laia.soler@exemple.com") }
    var dataNaixement: Long by rememberSaveable { mutableLongStateOf(915148800000L) }
    var genere: String by rememberSaveable { mutableStateOf("Femení") }
    var alçada: Int by rememberSaveable { mutableIntStateOf(170) }
    var pes: Double by rememberSaveable { mutableDoubleStateOf(60.0) }
    var pesObjectiu: Double by rememberSaveable { mutableDoubleStateOf(60.0) }
    var objectiu: String by rememberSaveable { mutableStateOf("Guanyar massa muscular") }
    var nivellActivitat: String by rememberSaveable { mutableStateOf("Moderat") }
    var editant: Boolean by rememberSaveable { mutableStateOf(false) }

    val weightTrackingList = rememberSaveable(saver = weightTrackingListSaver) { mutableStateListOf() }
    val routineList = rememberSaveable(saver = routineListSaver) { mutableStateListOf() }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            NavigationBar {
                Screen.entries.forEach { screen ->
                    NavigationBarItem(
                        selected = currentScreen == screen,
                        onClick = { currentScreen = screen },
                        icon = { Icon(screen.icon, contentDescription = screen.label) },
                        label = { Text(screen.label) }
                    )
                }
            }
        }
    ) { innerPadding ->
        Box(modifier = Modifier.fillMaxSize().padding(innerPadding)) {
            when (currentScreen) {
                Screen.PROFILE -> {
                    if (editant) {
                        EditProfileScreen(
                            nom,
                            email,
                            dataNaixement,
                            genere,
                            alçada,
                            pes,
                            pesObjectiu,
                            objectiu,
                            nivellActivitat,
                            { nomN, emailN, dataNaixementN, genereN, alçadaN, pesN, pesObjectiuN, objectiuN, nivellActivitatN ->
                                nom = nomN
                                email = emailN
                                dataNaixement = dataNaixementN
                                genere = genereN
                                alçada = alçadaN
                                if (pes != pesN) {
                                    weightTrackingList.add(WeightTracking(System.currentTimeMillis(), pesN))
                                }
                                pes = pesN
                                pesObjectiu = pesObjectiuN
                                objectiu = objectiuN
                                nivellActivitat = nivellActivitatN
                                editant = false
                            },
                            cancelar = { editant = false }
                        )
                    } else {
                        ProfileScreen(
                            nom, email, dataNaixement, genere, alçada,
                            pes, objectiu, nivellActivitat,
                            { editant = true }
                        )
                    }
                }
                Screen.WEIGHT_TRACKING -> {
                    WeightTrackingScreen(
                        pesActual = pes,
                        pesObjectiu = pesObjectiu,
                        alçada = alçada,
                        weightTrackingList = weightTrackingList,
                        onWeightAdded = { newPes, tracking ->
                            pes = newPes
                            weightTrackingList.add(tracking)
                        }
                    )
                }
                Screen.EXERCISE -> {
                    ExerciseScreen()
                }
                Screen.ROUTINE -> {
                    RoutineScreen(routineList = routineList)
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    AppFitnessATheme {
        FitnessApp()
    }
}
