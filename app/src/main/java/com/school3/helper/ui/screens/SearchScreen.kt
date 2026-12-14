package com.school3.helper.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.school3.helper.data.MathKnowledge
import com.school3.helper.data.RussianKnowledge
import com.school3.helper.ui.components.StudyCardItem

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchScreen(
    favorites: Set<String>,
    onToggleFavorite: (String) -> Unit
) {
    var query by remember { mutableStateOf("") }
    val allCards = remember { MathKnowledge.cards + RussianKnowledge.cards }

    val filtered = remember(query) {
        val q = query.trim().lowercase()
        if (q.isEmpty()) allCards
        else allCards.filter { card ->
            card.title.lowercase().contains(q) ||
                card.category.lowercase().contains(q) ||
                card.summary.lowercase().contains(q) ||
                card.bulletPoints.any { it.lowercase().contains(q) } ||
                card.formulas.any { it.label.lowercase().contains(q) || it.formula.lowercase().contains(q) }
        }
    }

    Scaffold(
        topBar = { TopAppBar(title = { Text("Поиск по правилам") }) }
    ) { innerPadding ->
        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            item {
                OutlinedTextField(
                    value = query,
                    onValueChange = { query = it },
                    label = { Text("Введи тему, формулу или правило") },
                    modifier = Modifier.fillMaxWidth()
                )
            }
            if (filtered.isEmpty()) {
                item {
                    Text("Ничего не найдено. Попробуй: «площадь», «падеж», «уравнение», «приставка».")
                }
            } else {
                items(filtered, key = { it.id }) { card ->
                    StudyCardItem(
                        card = card,
                        isFavorite = card.id in favorites,
                        onToggleFavorite = { onToggleFavorite(card.id) }
                    )
                }
            }
        }
    }
}
