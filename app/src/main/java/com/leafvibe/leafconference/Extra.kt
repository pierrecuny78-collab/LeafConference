package com.leafvibe.leafconference

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay

fun formatTimer(totalSeconds: Int): String {
    val s = totalSeconds.coerceAtLeast(0)
    return String.format("%02d:%02d", s / 60, s % 60)
}

/** Couleur du minuteur : vert large, orange bientôt fini, rouge dépassé. */
fun timerState(remaining: Int, total: Int): String = when {
    remaining < 0 -> "dépassé"
    total > 0 && remaining <= total / 10 -> "bientôt fini"
    else -> "en cours"
}

@Composable
fun ExtraPanel(items: List<LeafItem>, text: Color, muted: Color, accent: Color,
               update: (LeafItem) -> Unit, open: (LeafItem) -> Unit) {
    var total by remember { mutableIntStateOf(10 * 60) }
    var remaining by remember { mutableIntStateOf(10 * 60) }
    var running by remember { mutableStateOf(false) }
    var prompter by remember { mutableStateOf("") }
    var prompterOn by remember { mutableStateOf(false) }
    val scroll = rememberScrollState()
    LaunchedEffect(running) {
        while (running) { delay(1000); remaining-- }
    }
    LaunchedEffect(prompterOn) {
        while (prompterOn) { delay(60); scroll.scrollTo(scroll.value + 2) }
    }
    val state = timerState(remaining, total)
    val timerColor = when (state) {
        "dépassé" -> Color(0xFFE5484D)
        "bientôt fini" -> Color(0xFFF59E0B)
        else -> accent
    }
    val inProgram = items.filter { it.on }
    val programMinutes = inProgram.sumOf { it.value }.toInt()
    val toPrepare = items.count { it.status == "À préparer" }
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(formatTimer(kotlin.math.abs(remaining)), fontSize = 40.sp,
                fontWeight = FontWeight.Bold, color = timerColor)
            Spacer(Modifier.width(10.dp))
            Column {
                Text(if (remaining < 0) "Temps dépassé de ${formatTimer(-remaining)}"
                     else "restant sur ${formatTimer(total)}", color = muted, fontSize = 12.sp)
                Text("Mon programme : ${inProgram.size} session(s) · ${programMinutes} min · $toPrepare à préparer",
                    color = text, fontSize = 12.sp)
            }
        }
        if (total > 0) LinearProgressIndicator(
            progress = { (remaining.toFloat() / total).coerceIn(0f, 1f) },
            color = timerColor, modifier = Modifier.fillMaxWidth())
        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            listOf(3, 5, 10, 20, 45).forEach { min ->
                FilterChip(selected = total == min * 60 && !running,
                    onClick = { total = min * 60; remaining = min * 60; running = false },
                    label = { Text("$min min", fontSize = 12.sp) })
            }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = { running = !running },
                colors = ButtonDefaults.buttonColors(containerColor = accent)) {
                Text(if (running) "Pause" else "Démarrer")
            }
            OutlinedButton(onClick = { running = false; remaining = total }) { Text("Remettre à zéro") }
        }
        HorizontalDivider()
        Text("Prompteur — colle ton texte, il défile pendant que tu parles :", color = muted, fontSize = 12.sp)
        OutlinedTextField(prompter, { prompter = it }, Modifier.fillMaxWidth(),
            placeholder = { Text("Bonjour à toutes et à tous…") }, minLines = 2, maxLines = 3)
        if (prompter.isNotBlank()) {
            Box(Modifier.fillMaxWidth().height(110.dp).verticalScroll(scroll)) {
                Text(prompter, fontSize = 22.sp, color = text, lineHeight = 30.sp)
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(onClick = { prompterOn = !prompterOn },
                    colors = ButtonDefaults.buttonColors(containerColor = accent)) {
                    Text(if (prompterOn) "Arrêter le défilement" else "Faire défiler")
                }
                OutlinedButton(onClick = { prompterOn = false }) { Text("Stop") }
            }
        }
        ExtraMore(items, text, muted, accent, update, open)
    }
}

/** Découpage d'une présentation en 4 temps : accroche 10 %, problème 30 %,
 *  solution 40 %, conclusion 20 % (minutes, somme = durée totale). */
fun planSegments(totalMinutes: Int): List<Pair<String, Int>> {
    val total = totalMinutes.coerceAtLeast(1)
    val accroche = (total * 0.10).toInt().coerceAtLeast(1)
    val probleme = (total * 0.30).toInt()
    val solution = (total * 0.40).toInt()
    val conclusion = (total - accroche - probleme - solution).coerceAtLeast(0)
    return listOf("Accroche" to accroche, "Problème" to probleme,
        "Solution" to solution, "Conclusion" to conclusion)
}

val FLASH_QUESTIONS = listOf(
    "Quel est le point le plus important à retenir ?",
    "Qu'est-ce qui pourrait faire échouer cette idée ?",
    "Un exemple concret, s'il vous plaît ?",
    "Comment le sait-on ? Quelles sont les preuves ?",
    "Qu'est-ce qui change dès demain matin ?",
    "Qui est concerné en premier ?",
    "Quel est le coût, en temps et en argent ?",
    "Que répondriez-vous à votre principal contradicteur ?"
)

@Composable
fun ExtraMore(items: List<LeafItem>, text: Color, muted: Color, accent: Color,
              update: (LeafItem) -> Unit, open: (LeafItem) -> Unit) {
    var planMin by remember { mutableIntStateOf(20) }
    var flashIdx by remember { mutableIntStateOf(-1) }
    HorizontalDivider()
    Text("Plan de présentation en 4 temps :", color = text, fontSize = 13.sp, fontWeight = FontWeight.Bold)
    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
        listOf(5, 10, 20, 45).forEach { min ->
            FilterChip(selected = planMin == min, onClick = { planMin = min },
                label = { Text("$min min", fontSize = 12.sp) })
        }
    }
    Text(planSegments(planMin).joinToString(" · ") { "${it.first} ${it.second} min" },
        color = muted, fontSize = 12.sp)
    val program = items.filter { it.on }
    if (program.isNotEmpty()) {
        val done = program.count { it.status == "Terminé" }
        Text("Programme coché : $done/${program.size} terminé(s)", color = text, fontSize = 12.sp)
        LinearProgressIndicator(
            progress = { if (program.isEmpty()) 0f else done.toFloat() / program.size },
            color = accent, modifier = Modifier.fillMaxWidth())
        program.take(6).forEach { item ->
            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(checked = item.status == "Terminé",
                    onCheckedChange = { checked ->
                        update(item.copy(status = if (checked) "Terminé" else "Confirmé")) },
                    colors = CheckboxDefaults.colors(checkedColor = accent))
                TextButton(onClick = { open(item) }) {
                    Text(item.title + if (item.value > 0) " · ${item.value.toInt()} min" else "",
                        fontSize = 13.sp)
                }
            }
        }
    }
    HorizontalDivider()
    Text("Question flash — pour préparer les questions du public ou relancer un débat :",
        color = muted, fontSize = 12.sp)
    if (flashIdx >= 0)
        Text("« ${FLASH_QUESTIONS[flashIdx]} »", color = text, fontSize = 15.sp, fontWeight = FontWeight.Bold)
    OutlinedButton(onClick = { flashIdx = kotlin.random.Random.nextInt(FLASH_QUESTIONS.size) }) {
        Text("Tirer une question flash")
    }
}
