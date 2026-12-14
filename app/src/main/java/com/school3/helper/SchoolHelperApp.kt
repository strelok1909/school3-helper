package com.school3.helper

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import com.school3.helper.data.FavoritesStore
import com.school3.helper.ui.screens.FavoritesScreen
import com.school3.helper.ui.screens.MathScreen
import com.school3.helper.ui.screens.RussianScreen
import com.school3.helper.ui.screens.SearchScreen
import com.school3.helper.ui.theme.School3HelperTheme
import kotlinx.coroutines.launch

@Composable
fun SchoolHelperApp() {
    val context = LocalContext.current
    val store = remember { FavoritesStore(context) }
    val favorites by store.favoriteIds.collectAsState(initial = emptySet())
    val scope = rememberCoroutineScope()

    var selectedTab by remember { mutableIntStateOf(0) }

    School3HelperTheme {
        Column(modifier = Modifier.fillMaxSize()) {
            val toggle: (String) -> Unit = { id ->
                scope.launch { store.toggle(id) }
            }
            androidx.compose.foundation.layout.Box(modifier = Modifier.weight(1f)) {
                when (selectedTab) {
                    0 -> MathScreen(
                        favorites = favorites,
                        onToggleFavorite = toggle
                    )
                    1 -> RussianScreen(
                        favorites = favorites,
                        onToggleFavorite = toggle
                    )
                    2 -> SearchScreen(
                        favorites = favorites,
                        onToggleFavorite = toggle
                    )
                    else -> FavoritesScreen(
                        favorites = favorites,
                        onToggleFavorite = toggle
                    )
                }
            }
            NavigationBar {
                NavigationBarItem(
                    selected = selectedTab == 0,
                    onClick = { selectedTab = 0 },
                    icon = { Icon(Icons.Filled.Calculate, contentDescription = "Математика") },
                    label = { Text("Математика") }
                )
                NavigationBarItem(
                    selected = selectedTab == 1,
                    onClick = { selectedTab = 1 },
                    icon = { Icon(Icons.Filled.MenuBook, contentDescription = "Русский") },
                    label = { Text("Русский") }
                )
                NavigationBarItem(
                    selected = selectedTab == 2,
                    onClick = { selectedTab = 2 },
                    icon = { Icon(Icons.Filled.Search, contentDescription = "Поиск") },
                    label = { Text("Поиск") }
                )
                NavigationBarItem(
                    selected = selectedTab == 3,
                    onClick = { selectedTab = 3 },
                    icon = { Icon(Icons.Filled.Star, contentDescription = "Избранное") },
                    label = { Text("Избранное") }
                )
            }
        }
    }
}
