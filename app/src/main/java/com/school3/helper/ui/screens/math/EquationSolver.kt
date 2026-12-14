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
fun EquationSolver() {
    // 0: x + a = b, 1: x - a = b, 2: a - x = b, 3: x * a = b, 4: x : a = b, 5: a : x = b
    var mode by remember { mutableStateOf(0) }
    var a by remember { mutableStateOf("") }
    var b by remember { mutableStateOf("") }

    val labels = listOf("x + a = b", "x − a = b", "a − x = b", "x · a = b", "x : a = b", "a : x = b")

    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Решатель уравнений", style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(8.dp))

            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                labels.chunked(3).forEachIndexed { rowIdx, row ->
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        row.forEachIndexed { colIdx, lbl ->
                            val idx = rowIdx * 3 + colIdx
                            FilterChip(
                                selected = mode == idx,
                                onClick = { mode = idx },
                                label = { Text(lbl) }
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = a,
                onValueChange = { a = it },
                label = { Text("Число a") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = b,
                onValueChange = { b = it },
                label = { Text("Число b") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                modifier = Modifier.fillMaxWidth()
            )

            val av = a.replace(',', '.').toDoubleOrNull()
            val bv = b.replace(',', '.').toDoubleOrNull()
            if (av != null && bv != null) {
                val result = solveEquation(mode, av, bv)
                if (result != null) {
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
                            result.forEach { line ->
                                Text(
                                    text = line,
                                    style = MaterialTheme.typography.bodyLarge,
                                    fontWeight = if (line.startsWith("x =")) FontWeight.Bold else FontWeight.Normal,
                                    color = if (line.startsWith("x =")) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

private fun solveEquation(mode: Int, a: Double, b: Double): List<String>? {
    fun fmt(v: Double) = if (v % 1.0 == 0.0) v.toLong().toString() else "%.2f".format(v)
    return when (mode) {
        0 -> listOf(
            "x + ${fmt(a)} = ${fmt(b)}",
            "Правило: x = b − a",
            "x = ${fmt(b)} − ${fmt(a)}",
            "x = ${fmt(b - a)}",
            "Проверка: ${fmt(b - a)} + ${fmt(a)} = ${fmt(b)}"
        )
        1 -> listOf(
            "x − ${fmt(a)} = ${fmt(b)}",
            "Правило: x = b + a",
            "x = ${fmt(b)} + ${fmt(a)}",
            "x = ${fmt(b + a)}",
            "Проверка: ${fmt(b + a)} − ${fmt(a)} = ${fmt(b)}"
        )
        2 -> listOf(
            "${fmt(a)} − x = ${fmt(b)}",
            "Правило: x = a − b",
            "x = ${fmt(a)} − ${fmt(b)}",
            "x = ${fmt(a - b)}",
            "Проверка: ${fmt(a)} − ${fmt(a - b)} = ${fmt(b)}"
        )
        3 -> if (a != 0.0) listOf(
            "x · ${fmt(a)} = ${fmt(b)}",
            "Правило: x = b : a",
            "x = ${fmt(b)} : ${fmt(a)}",
            "x = ${fmt(b / a)}",
            "Проверка: ${fmt(b / a)} · ${fmt(a)} = ${fmt(b)}"
        ) else null
        4 -> listOf(
            "x : ${fmt(a)} = ${fmt(b)}",
            "Правило: x = b · a",
            "x = ${fmt(b)} · ${fmt(a)}",
            "x = ${fmt(b * a)}",
            "Проверка: ${fmt(b * a)} : ${fmt(a)} = ${fmt(b)}"
        )
        5 -> if (b != 0.0) listOf(
            "${fmt(a)} : x = ${fmt(b)}",
            "Правило: x = a : b",
            "x = ${fmt(a)} : ${fmt(b)}",
            "x = ${fmt(a / b)}",
            "Проверка: ${fmt(a)} : ${fmt(a / b)} = ${fmt(b)}"
        ) else null
        else -> null
    }
}
