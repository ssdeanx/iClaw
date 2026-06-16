package com.example.iclaw.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "settings")

class AssetPreferences(private val context: Context) {

    companion object {
        val ASSET_PATH = stringPreferencesKey("asset_path")
    }

    val assetPath: Flow<String?> = context.dataStore.data
        .map { preferences ->
            preferences[ASSET_PATH]
        }

    suspend fun saveAssetPath(path: String) {
        context.dataStore.edit { preferences ->
            preferences[ASSET_PATH] = path
        }
    }

    suspend fun clearAssetPath() {
        context.dataStore.edit { preferences ->
            preferences.remove(ASSET_PATH)
        }
    }
}
