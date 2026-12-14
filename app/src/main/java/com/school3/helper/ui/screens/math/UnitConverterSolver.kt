package com.school3.helper.ui.screens.math

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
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
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

private enum class UnitCategory(val title: String, val units: List<Pair<String, Double>>) {
    LENGTH(
        "Длина",
        listOf("мм" to 1.0, "см" to 10.0, "дм" to 100.0, "м" to 1000.0, "км" to 1_000_000.0)
    ),
    MASS(
        "Масса",
        listOf("г" to 1.0, "кг" to 1000.0, "ц" to 100_000.0, "т" to 1_000_000.0)
    ),
    AREA(
        "Площадь",
        listOf("мм²" to 1.0, "см²" to 100.0, "дм²" to 10_000.0, "м²" to 1_000_000.0)
    ),
    TIME(
        "Время",
        listOf("с" to 1.0, "мин" to 60.0, "ч" to 3600.0, "сут" to 86_400.0)
    )
}

@Composable
fun UnitConverterSolver() {
    var selectedCat by remember { mutableStateOf(UnitCategory.LENGTH) }
    var selectedUnitIdx by remember { mutableStateOf(2) } // дм по умолчанию
    var input by remember { mutableStateOf("1") }

    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Конвертер величин", style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(8.dp))

            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                UnitCategory.entries.forEach { cat ->
                    FilterChip(
                        selected = selectedCat == cat,
                        onClick = {
                            selectedCat = cat
                            selectedUnitIdx = 0
                        },
                        label = { Text(cat.title) }
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                selectedCat.units.forEachIndexed { idx, (name, _) ->
                    FilterChip(
                        selected = selectedUnitIdx == idx,
                        onClick = { selectedUnitIdx = idx },
                        label = { Text(name) }
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = input,
                onValueChange = { input = it },
                label = { Text("Значение (${selectedCat.units[selectedUnitIdx].first})") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                modifier = Modifier.fillMaxWidth()
            )

            val v = input.replace(',', '.').toDoubleOrNull()
            if (v != null) {
                val baseValue = v * selectedCat.units[selectedUnitIdx].second
                Spacer(modifier = Modifier.height(12.dp))
                Surface(
                    color = MaterialTheme.colorScheme.primary.copy(alpha = 0.08f),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        selectedCat.units.forEach { (name, factor) ->
                            val converted = baseValue / factor
                            val formatted = if (converted % 1.0 == 0.0) {
                                converted.toLong().toString()
                            } else {
                                "%.4f".format(converted).trimEnd('0').trimEnd('.')
                            }
                            Text(
                                text = "$formatted $name",
                                style = MaterialTheme.typography.bodyLarge,
                                fontWeight = FontWeight.SemiBold,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                }
            }
        }
    }
}
