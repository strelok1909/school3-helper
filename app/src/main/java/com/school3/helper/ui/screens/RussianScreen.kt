package com.school3.helper.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.school3.helper.data.RussianKnowledge
import com.school3.helper.ui.components.StudyCardItem
import com.school3.helper.ui.screens.russian.CaseHelper
import com.school3.helper.ui.screens.russian.DictionaryScreen
import com.school3.helper.ui.screens.russian.MorphologyHelper

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RussianScreen(
    favorites: Set<String>,
    onToggleFavorite: (String) -> Unit
) {
    var tab by remember { mutableIntStateOf(0) } // 0 = Шпаргалка, 1 = Помощники, 2 = Словарные слова

    Scaffold(
        topBar = { TopAppBar(title = { Text("Русский язык · 3 класс") }) }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                FilterChip(
                    selected = tab == 0,
                    onClick = { tab = 0 },
                    label = { Text("Шпаргалка") }
                )
                FilterChip(
                    selected = tab == 1,
                    onClick = { tab = 1 },
                    label = { Text("Помощники") }
                )
                FilterChip(
                    selected = tab == 2,
                    onClick = { tab = 2 },
                    label = { Text("Словарные") }
                )
            }

            LazyColumn(
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                when (tab) {
                    0 -> items(RussianKnowledge.cards, key = { it.id }) { card ->
                        StudyCardItem(
                            card = card,
                            isFavorite = card.id in favorites,
                            onToggleFavorite = { onToggleFavorite(card.id) }
                        )
                    }
                    1 -> {
                        item { CaseHelper() }
                        item { MorphologyHelper() }
                    }
                    else -> {
                        item { DictionaryScreen() }
                    }
                }
            }
        }
    }
}
