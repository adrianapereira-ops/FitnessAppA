package org.insbaixcamp.appfitnessa.ui.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.insbaixcamp.appfitnessa.R
import java.util.Calendar
import java.util.TimeZone

@Composable
fun ProfileScreen(
    nom: String,
    email: String,
    dataNaixement: Long,
    genere: String,
    alçada: Int,
    pes: Double,
    objectiu: String,
    nivellActivitat: String,
    editar: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxWidth().verticalScroll(rememberScrollState()).padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(id = R.drawable.ic_launcher_foreground),
                contentDescription = "Foto de perfil",
                modifier = Modifier.size(88.dp).clip(CircleShape).background(Color.Black)
            )
            Column(modifier = Modifier.weight(1f).padding(horizontal = 12.dp)) {
                Text(nom, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                Text(email, fontSize = 14.sp, color = Color.Gray)
            }
            IconButton(onClick = editar) {
                Icon(Icons.Default.Edit, contentDescription = "Editar perfil")
            }
        }

        Card(
            modifier = Modifier.fillMaxWidth().padding(top = 16.dp),
            shape = RoundedCornerShape(16.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    ProfileValue(Modifier.weight(1f), "Edat", "${calcularEdat(dataNaixement)} anys")
                    ProfileValue(Modifier.weight(1f), "Gènere", genere)
                }
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    ProfileValue(Modifier.weight(1f), "Alçada", "$alçada cm")
                    ProfileValue(Modifier.weight(1f), "Pes", "$pes kg")
                }
            }
        }

        ProfileSection(title = "Objectiu", value = objectiu)
        ProfileSection(title = "Nivell d'activitat", value = nivellActivitat)
    }
}

@Composable
private fun ProfileValue(modifier: Modifier, label: String, value: String) {
    Column(modifier = modifier) {
        Text(label, color = Color.Gray)
        Text(value, fontWeight = FontWeight.Bold)
    }
}

@Composable
private fun ProfileSection(title: String, value: String) {
    Text(
        title,
        fontSize = 18.sp,
        fontWeight = FontWeight.Bold,
        modifier = Modifier.padding(start = 4.dp, top = 20.dp, bottom = 8.dp)
    )
    Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(16.dp)) {
        Text(value, Modifier.padding(16.dp))
    }
}

private fun calcularEdat(dataNaixement: Long): Int {
    if (dataNaixement <= 0L || dataNaixement > System.currentTimeMillis()) return 0
    val calNaixement = Calendar.getInstance(TimeZone.getTimeZone("UTC")).apply {
        timeInMillis = dataNaixement
    }
    val avui = Calendar.getInstance()
    var edat = avui.get(Calendar.YEAR) - calNaixement.get(Calendar.YEAR)
    val encaraNoEsAniversari = avui.get(Calendar.MONTH) < calNaixement.get(Calendar.MONTH) ||
        (avui.get(Calendar.MONTH) == calNaixement.get(Calendar.MONTH) &&
            avui.get(Calendar.DAY_OF_MONTH) < calNaixement.get(Calendar.DAY_OF_MONTH))
    if (encaraNoEsAniversari) edat--
    return edat.coerceAtLeast(0)
}
