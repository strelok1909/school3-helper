package com.school3.helper.ui.screens.math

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

@Composable
fun OrderOfOpsSolver() {
    var expr by remember { mutableStateOf("24 + 18 : (6 - 3) * 2") }

    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Порядок действий в выражении", style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = expr,
                onValueChange = { expr = it },
                label = { Text("Введи выражение (+, −, *, :)") },
                modifier = Modifier.fillMaxWidth()
            )

            val analysis = analyzeExpression(expr)
            if (analysis.steps.isNotEmpty()) {
                Spacer(modifier = Modifier.height(12.dp))
                Surface(
                    color = MaterialTheme.colorScheme.primary.copy(alpha = 0.1f),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            text = "Порядок: ${analysis.annotated}",
                            style = MaterialTheme.typography.bodyLarge,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        analysis.steps.forEach { step ->
                            Text(
                                text = step,
                                style = MaterialTheme.typography.bodyLarge
                            )
                        }
                    }
                }
            } else if (expr.isNotBlank()) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Используй целые числа и знаки +, -, *, : и скобки ()",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

private data class ExprAnalysis(val annotated: String, val steps: List<String>)

private fun analyzeExpression(raw: String): ExprAnalysis {
    val tokens = tokenize(raw)
    if (tokens.isEmpty()) return ExprAnalysis("", emptyList())

    val depths = IntArray(tokens.size)
    var depth = 0
    for (i in tokens.indices) {
        if (tokens[i] == "(") depth++
        depths[i] = depth
        if (tokens[i] == ")") depth--
    }
    if (depth != 0) return ExprAnalysis("", emptyList())

    data class OpPos(val tokenIndex: Int, val priority: Int)
    val ops = mutableListOf<OpPos>()
    for (i in tokens.indices) {
        val t = tokens[i]
        if (t in listOf("+", "-", "*", ":")) {
            val prio = when {
                depths[i] > 0 && (t == "*" || t == ":") -> 1
                depths[i] > 0 -> 2
                t == "*" || t == ":" -> 3
                else -> 4
            }
            ops.add(OpPos(i, prio))
        }
    }

    val ordered = ops.sortedWith(compareBy<OpPos> { it.priority }.thenBy { it.tokenIndex })
    val orderMap = mutableMapOf<Int, Int>()
    ordered.forEachIndexed { idx, op -> orderMap[op.tokenIndex] = idx + 1 }

    val sb = StringBuilder()
    for (i in tokens.indices) {
        val t = tokens[i]
        sb.append(t)
        if (orderMap.containsKey(i)) {
            sb.append("[${orderMap[i]}]")
        }
        sb.append(" ")
    }

    val labels = listOf("скобки (· и :)", "скобки (+ и −)", "· и : слева направо", "+ и − слева направо")
    val steps = mutableListOf<String>()
    var currentLabel: String? = null
    var groupOps = mutableListOf<String>()
    ordered.forEach { op ->
        val lbl = labels[op.priority - 1]
        if (lbl != currentLabel) {
            if (groupOps.isNotEmpty() && currentLabel != null) {
                steps.add("$currentLabel: ${groupOps.joinToString(", ")}")
            }
            currentLabel = lbl
            groupOps = mutableListOf()
        }
        val left = tokens.getOrNull(op.tokenIndex - 1) ?: ""
        val right = tokens.getOrNull(op.tokenIndex + 1) ?: ""
        groupOps.add("$left ${op.tokenIndex.let { tokens[it] }} $right")
    }
    if (groupOps.isNotEmpty() && currentLabel != null) {
        steps.add("$currentLabel: ${groupOps.joinToString(", ")}")
    }

    return ExprAnalysis(sb.toString().trim(), steps)
}

private fun tokenize(input: String): List<String> {
    val normalized = input.replace("×", "*").replace("·", "*").replace("÷", ":").replace("−", "-")
    val result = mutableListOf<String>()
    var i = 0
    while (i < normalized.length) {
        val c = normalized[i]
        when {
            c.isWhitespace() -> i++
            c.isDigit() -> {
                val start = i
                while (i < normalized.length && normalized[i].isDigit()) i++
                result.add(normalized.substring(start, i))
            }
            c in listOf('+', '-', '*', ':', '(', ')') -> {
                result.add(c.toString())
                i++
            }
            else -> return emptyList()
        }
    }
    return result
}
