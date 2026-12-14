package com.school3.helper.ui.screens.russian

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

private data class CaseInfo(
    val name: String,
    val short: String,
    val helperWord: String,
    val questions: String,
    val prepositions: Set<String>
)

private val cases = listOf(
    CaseInfo("Именительный", "И.п.", "есть", "Кто? Что?", emptySet()),
    CaseInfo("Родительный", "Р.п.", "нет", "Кого? Чего?", setOf("от", "до", "из", "без", "у", "для", "около", "с", "вокруг", "после")),
    CaseInfo("Дательный", "Д.п.", "дам", "Кому? Чему?", setOf("к", "по")),
    CaseInfo("Винительный", "В.п.", "вижу", "Кого? Что?", setOf("в", "во", "на", "за", "про", "через")),
    CaseInfo("Творительный", "Т.п.", "горжусь", "Кем? Чем?", setOf("с", "со", "за", "под", "над", "перед", "между")),
    CaseInfo("Предложный", "П.п.", "думаю", "О ком? О чём?", setOf("о", "об", "обо", "в", "на", "при"))
)

@Composable
fun CaseHelper() {
    var query by remember { mutableStateOf("") }
    val q = query.trim().lowercase()

    val matched = remember(q) {
        if (q.isEmpty()) {
            cases
        } else {
            cases.filter { info ->
                info.name.lowercase().contains(q) ||
                    info.short.lowercase().contains(q) ||
                    info.questions.lowercase().contains(q) ||
                    info.prepositions.any { it == q }
            }
        }
    }

    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Определитель падежа", style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = "Введи предлог (например: к, около, над, о) или вопрос (кому? кем?):",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = query,
                onValueChange = { query = it },
                label = { Text("Предлог или вопрос") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(12.dp))
            if (matched.isEmpty()) {
                Text(
                    text = "Совпадений не найдено. Попробуй ввести предлог или вопрос (кто? кого? кому? кем? о ком?).",
                    style = MaterialTheme.typography.bodyMedium
                )
            } else {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    matched.forEach { info ->
                        Surface(
                            color = MaterialTheme.colorScheme.secondary.copy(alpha = 0.1f),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Text(
                                    text = "${info.name} (${info.short})",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.secondary
                                )
                                Text(
                                    text = "Слово-помощник: «${info.helperWord}»  |  Вопросы: ${info.questions}",
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontWeight = FontWeight.Medium
                                )
                                if (info.prepositions.isNotEmpty()) {
                                    Text(
                                        text = "Предлоги: ${info.prepositions.joinToString(", ")}",
                                        style = MaterialTheme.typography.bodyMedium
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
