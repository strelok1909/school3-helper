package com.school3.helper.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.school3.helper.data.MathKnowledge
import com.school3.helper.data.RussianKnowledge
import com.school3.helper.ui.components.StudyCardItem

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FavoritesScreen(
    favorites: Set<String>,
    onToggleFavorite: (String) -> Unit
) {
    val allCards = remember(favorites) { MathKnowledge.cards + RussianKnowledge.cards }
    val favCards = allCards.filter { it.id in favorites }

    Scaffold(
        topBar = { TopAppBar(title = { Text("Избранное") }) }
    ) { innerPadding ->
        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            if (favCards.isEmpty()) {
                item {
                    Text("Пока пусто. Нажми на звёздочку на любой карточке, чтобы закрепить правило перед контрольной.")
                }
            } else {
                items(favCards, key = { it.id }) { card ->
                    StudyCardItem(
                        card = card,
                        isFavorite = true,
                        onToggleFavorite = { onToggleFavorite(card.id) }
                    )
                }
            }
        }
    }
}
