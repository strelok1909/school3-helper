package com.school3.helper.ui.screens.russian

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

private data class MorphStep(val id: String, val title: String, val hint: String)

private val morphModes = listOf(
    "Существительное" to listOf(
        MorphStep("n1", "1. Часть речи и вопрос", "Имя существительное, отвечает на (кто? что? ...), обозначает предмет."),
        MorphStep("n2", "2. Начальная форма", "Поставь в И.п., ед. ч. (есть кто? что?)."),
        MorphStep("n3", "3. Собственное / нарицательное", "Имена, города, клички — собственное; остальные — нарицательное."),
        MorphStep("n4", "4. Одушевлённое / неодушевлённое", "Живое (кто?) — одушевлённое; неживое (что?) — неодушевлённое."),
        MorphStep("n5", "5. Род", "м.р. (он мой), ж.р. (она моя), ср.р. (оно моё)."),
        MorphStep("n6", "6. Число и падеж", "ед.ч. или мн.ч., и падеж (И.п., Р.п., Д.п., В.п., Т.п., П.п.)."),
        MorphStep("n7", "7. Роль в предложении", "Подлежащее (___), дополнение (- - -) или обстоятельство (·−·−).")
    ),
    "Прилагательное" to listOf(
        MorphStep("a1", "1. Часть речи и вопрос", "Имя прилагательное, отвечает на (какой? какая? ...), обозначает признак."),
        MorphStep("a2", "2. Начальная форма", "И.п., ед.ч., м.р. (какой?)."),
        MorphStep("a3", "3. Число", "ед.ч. или мн.ч. (смотри по существительному)."),
        MorphStep("a4", "4. Род (только в ед. ч.)", "Во мн. ч. род не определяется!"),
        MorphStep("a5", "5. Падеж", "Такой же, как у существительного."),
        MorphStep("a6", "6. Роль в предложении", "Чаще всего определение (~~~).")
    ),
    "Глагол" to listOf(
        MorphStep("v1", "1. Часть речи и вопрос", "Глагол, отвечает на (что делает? что делал? ...), обозначает действие."),
        MorphStep("v2", "2. Начальная форма", "Что делать? / Что сделать?"),
        MorphStep("v3", "3. Число", "ед.ч. или мн.ч."),
        MorphStep("v4", "4. Время (и род в прош. вр.)", "наст. / прош. / буд. Если прош. вр. и ед.ч. — укажи род (м.р./ж.р./ср.р.)."),
        MorphStep("v5", "5. Роль в предложении", "Чаще всего сказуемое (===).")
    )
)

@Composable
fun MorphologyHelper() {
    var selectedIdx by remember { mutableIntStateOf(0) }
    val checked = remember { mutableStateMapOf<String, Boolean>() }
    val (title, steps) = morphModes[selectedIdx]

    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Конструктор морфологического разбора", style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(8.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                morphModes.forEachIndexed { idx, (name, _) ->
                    FilterChip(
                        selected = selectedIdx == idx,
                        onClick = { selectedIdx = idx },
                        label = { Text(name) }
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Отмечай пункты по порядку для: $title",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(8.dp))

            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                steps.forEach { step ->
                    val isChecked = checked[step.id] == true
                    Row(
                        verticalAlignment = Alignment.Top,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Checkbox(
                            checked = isChecked,
                            onCheckedChange = { checked[step.id] = it }
                        )
                        Column(modifier = Modifier.padding(top = 8.dp)) {
                            Text(step.title, style = MaterialTheme.typography.labelLarge)
                            Text(
                                text = step.hint,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        }
    }
}
