package com.school3.helper.data

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(name = "favorites_prefs")

class FavoritesStore(private val context: Context) {
    private val key = stringSetPreferencesKey("favorite_card_ids")

    val favoriteIds: Flow<Set<String>> = context.dataStore.data.map { prefs ->
        prefs[key] ?: emptySet()
    }

    suspend fun toggle(cardId: String) {
        context.dataStore.edit { prefs ->
            val current = prefs[key]?.toMutableSet() ?: mutableSetOf()
            if (!current.add(cardId)) {
                current.remove(cardId)
            }
            prefs[key] = current
        }
    }
}
