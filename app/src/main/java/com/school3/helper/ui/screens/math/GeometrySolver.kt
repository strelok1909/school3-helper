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

@Composable
fun GeometrySolver() {
    var mode by remember { mutableStateOf(0) } // 0=Прямоугольник, 1=Квадрат, 2=Найти сторону
    var a by remember { mutableStateOf("") }
    var b by remember { mutableStateOf("") }
    var area by remember { mutableStateOf("") }

    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Периметр и площадь", style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(8.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilterChip(selected = mode == 0, onClick = { mode = 0 }, label = { Text("Прямоуг.") })
                FilterChip(selected = mode == 1, onClick = { mode = 1 }, label = { Text("Квадрат") })
                FilterChip(selected = mode == 2, onClick = { mode = 2 }, label = { Text("Сторона") })
            }

            Spacer(modifier = Modifier.height(12.dp))

            when (mode) {
                0 -> {
                    OutlinedTextField(
                        value = a,
                        onValueChange = { a = it },
                        label = { Text("Сторона a (см)") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(
                        value = b,
                        onValueChange = { b = it },
                        label = { Text("Сторона b (см)") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                        modifier = Modifier.fillMaxWidth()
                    )
                    val av = a.replace(',', '.').toDoubleOrNull()
                    val bv = b.replace(',', '.').toDoubleOrNull()
                    if (av != null && bv != null && av > 0 && bv > 0) {
                        val p = 2 * (av + bv)
                        val s = av * bv
                        ResultBox(
                            listOf(
                                "P = ($a + $b) · 2 = ${fmt(p)} см",
                                "S = $a · $b = ${fmt(s)} см²"
                            )
                        )
                    }
                }
                1 -> {
                    OutlinedTextField(
                        value = a,
                        onValueChange = { a = it },
                        label = { Text("Сторона a (см)") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                        modifier = Modifier.fillMaxWidth()
                    )
                    val av = a.replace(',', '.').toDoubleOrNull()
                    if (av != null && av > 0) {
                        val p = 4 * av
                        val s = av * av
                        ResultBox(
                            listOf(
                                "P = $a · 4 = ${fmt(p)} см",
                                "S = $a · $a = ${fmt(s)} см²"
                            )
                        )
                    }
                }
                else -> {
                    OutlinedTextField(
                        value = area,
                        onValueChange = { area = it },
                        label = { Text("Площадь S (см²)") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(
                        value = a,
                        onValueChange = { a = it },
                        label = { Text("Известная сторона a (см)") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                        modifier = Modifier.fillMaxWidth()
                    )
                    val sv = area.replace(',', '.').toDoubleOrNull()
                    val av = a.replace(',', '.').toDoubleOrNull()
                    if (sv != null && av != null && sv > 0 && av > 0) {
                        val bv = sv / av
                        val p = 2 * (av + bv)
                        ResultBox(
                            listOf(
                                "b = S : a = $area : $a = ${fmt(bv)} см",
                                "P = ($a + ${fmt(bv)}) · 2 = ${fmt(p)} см"
                            )
                        )
                    }
                }
            }
        }
    }
}

private fun fmt(v: Double): String {
    return if (v % 1.0 == 0.0) v.toLong().toString() else "%.2f".format(v)
}

@Composable
private fun ResultBox(lines: List<String>) {
    Spacer(modifier = Modifier.height(12.dp))
    Surface(
        color = MaterialTheme.colorScheme.primary.copy(alpha = 0.1f),
        shape = RoundedCornerShape(12.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            lines.forEach { line ->
                Text(
                    text = line,
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}
