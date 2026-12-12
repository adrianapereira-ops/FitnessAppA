package org.insbaixcamp.appfitnessa.vm

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import org.insbaixcamp.appfitnessa.model.Exercise
import org.insbaixcamp.appfitnessa.model.ExerciseApiClient
import org.insbaixcamp.appfitnessa.model.ExerciseResponse
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class ExerciseViewModel : ViewModel() {

    var exercises by mutableStateOf<List<Exercise>>(
        emptyList()
    )
        private set

    var isLoading by mutableStateOf(false)
        private set

    var error by mutableStateOf<String?>(null)
        private set

    var hasNextPage by mutableStateOf(false)
        private set

    // Text que l'usuari escriu al cercador
    var cerca by mutableStateOf("")
        private set

    // Cerca que s'ha enviat a l'API
    private var cercaActiva = ""
    private var cercaJob: Job? = null

    // Indica si la llista són els exemples que es mostren quan falla l'API
    private var mostraExemples = false

    private var nextCursor: String? = null
    private var currentCall: Call<ExerciseResponse>? = null

    init {
        loadExercises()
    }

    // Cerca a l'API quan l'usuari deixa d'escriure
    fun canviarCerca(text: String) {
        cerca = text
        cercaJob?.cancel()
        cercaJob = viewModelScope.launch {
            delay(ESPERA_CERCA_MS)
            if (text.trim() != cercaActiva) loadExercises()
        }
    }

    // Torna a provar l'última petició que ha fallat
    fun reintentar() {
        if (exercises.isEmpty() || mostraExemples) loadExercises() else loadMore()
    }

    // Demana la primera pàgina
    fun loadExercises() {
        currentCall?.cancel()
        currentCall = null
        cercaActiva = cerca.trim()
        mostraExemples = false
        isLoading = false
        nextCursor = null
        hasNextPage = false
        error = null
        exercises = emptyList()
        requestExercises(null)
    }

    // Demana la pàgina següent
    fun loadMore() {
        Log.i("ExerciseViewModel", "loadMore")
        if (isLoading || !hasNextPage) return

        val cursor = nextCursor ?: return
        requestExercises(cursor)
    }

    private fun requestExercises(cursor: String?) {
        if (isLoading) return

        isLoading = true
        error = null

        val call = ExerciseApiClient.service
            .getExercises(after = cursor, name = cercaActiva.ifEmpty { null })

        currentCall = call

        call.enqueue(object : Callback<ExerciseResponse> {

            override fun onResponse(
                call: Call<ExerciseResponse>,
                response: Response<ExerciseResponse>
            ) {
                if (call !== currentCall) return

                isLoading = false
                currentCall = null

                val body = response.body()

                if (response.isSuccessful && body?.success == true) {
                    exercises = if (cursor == null) {
                        body.data
                    } else {
                        (exercises + body.data).distinctBy { it.exerciseId }
                    }

                    nextCursor = body.meta.nextCursor
                    hasNextPage = body.meta.hasNextPage && nextCursor != null
                } else {
                    Log.w("ExerciseViewModel", "API failed: HTTP ${response.code()}")
                    gestionarError()
                }
            }

            override fun onFailure(
                call: Call<ExerciseResponse>,
                t: Throwable
            ) {
                if (call !== currentCall) return

                isLoading = false
                currentCall = null

                Log.e("ExerciseViewModel", "Failure: ${t.message}", t)
                if (!call.isCanceled) gestionarError()
            }
        })
    }

    // Avisa de l'error i, si no hi ha res carregat, mostra els exercicis d'exemple
    private fun gestionarError() {
        if (exercises.isEmpty()) {
            mostraExemples = true
            exercises = getMockExercises().filter {
                it.name.contains(cercaActiva, ignoreCase = true)
            }
            error = "No s'han pogut carregar els exercicis. Es mostren exemples."
        } else {
            error = "No s'han pogut carregar més exercicis."
        }
    }

    private fun getMockExercises(): List<Exercise> {
        return listOf(
            Exercise(
                exerciseId = "1",
                name = "Flexions (Push-ups)",
                gifUrl = "https://images.unsplash.com/photo-1598971639058-fab3c3109a00?w=400",
                bodyParts = listOf("Pit", "Tríceps"),
                equipments = listOf("Pes corporal"),
                targetMuscles = listOf("Pectorals"),
                instructions = listOf("Col·loca't en posició de planxa", "Baixa el pit fins al terra", "Puja estirant els braços")
            ),
            Exercise(
                exerciseId = "2",
                name = "Esquatons (Squats)",
                gifUrl = "https://images.unsplash.com/photo-1574680096145-d05b474e2155?w=400",
                bodyParts = listOf("Cames", "Glutis"),
                equipments = listOf("Pes corporal"),
                targetMuscles = listOf("Quàdriceps"),
                instructions = listOf("Separa els peus a l'amplada de les espatlles", "Flexiona els genolls com si t'asseguessis", "Torna a la posició inicial")
            ),
            Exercise(
                exerciseId = "3",
                name = "Dominades (Pull-ups)",
                gifUrl = "https://images.unsplash.com/photo-1581009146145-b5ef050c2e1e?w=400",
                bodyParts = listOf("Esquena", "Bíceps"),
                equipments = listOf("Barra de dominades"),
                targetMuscles = listOf("Dorsals"),
                instructions = listOf("Penja'gat de la barra amb les mans orientades cap enfora", "Puja fins que la barbilla superi la barra", "Baixa controladament")
            ),
            Exercise(
                exerciseId = "4",
                name = "Planxa abdominal (Plank)",
                gifUrl = "https://images.unsplash.com/photo-1566241142559-40e1dab266c6?w=400",
                bodyParts = listOf("Core", "Abdomen"),
                equipments = listOf("Pes corporal"),
                targetMuscles = listOf("Abdominals"),
                instructions = listOf("Aguanta el cos recolzat sobre els avantbraços i les puntes dels peus", "Mantén el cos recte durant 30-60 segons")
            ),
            Exercise(
                exerciseId = "5",
                name = "Curl de bíceps amb mancuernes",
                gifUrl = "https://images.unsplash.com/photo-1581009146145-b5ef050c2e1e?w=400",
                bodyParts = listOf("Braços", "Bíceps"),
                equipments = listOf("Mancuernes"),
                targetMuscles = listOf("Bíceps braquial"),
                instructions = listOf("Agafa una mancuerna a cada mà", "Flexiona el colze aixecant el pes cap a les espatlles", "Baixa lentament")
            )
        )
    }

    override fun onCleared() {
        currentCall?.cancel()
        currentCall = null
    }

    private companion object {
        const val ESPERA_CERCA_MS = 400L
    }
}
