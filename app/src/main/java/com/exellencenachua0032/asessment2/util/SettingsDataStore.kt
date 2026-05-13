package com.exellencenachua0032.asessment2.util

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

val Context.dataStore: DataStore<Preferences> by preferencesDataStore(
    name = "wishlist_settings"
)

class SettingsDataStore(private val context: Context) {
    private val dataStore = context.dataStore

    private val IS_LIST_LAYOUT_KEY = booleanPreferencesKey("is_list_layout")

    private val THEME_KEY = intPreferencesKey("theme_preference")

    val getLayout: Flow<Boolean> = dataStore.data.map { preferences ->
        preferences[IS_LIST_LAYOUT_KEY] ?: true
    }

    suspend fun saveLayout(isListLayout: Boolean) {
        dataStore.edit { preferences ->
            preferences[IS_LIST_LAYOUT_KEY] = isListLayout
        }
    }

    val getThemePreference: Flow<Int> = dataStore.data.map { preferences ->
        preferences[THEME_KEY] ?: 0
    }

    suspend fun saveThemePreference(themeMode: Int) {
        dataStore.edit { preferences ->
            preferences[THEME_KEY] = themeMode
        }
    }
}