package com.app.antitheft.data.local

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(name = "anti_theft_prefs")

class DetectionPreferences(
    private val context: Context
) {

    companion object {
        private val KEY_POCKET = booleanPreferencesKey("pocket_enabled")
        private val KEY_CHARGER = booleanPreferencesKey("charger_enabled")
        private val KEY_MOTION = booleanPreferencesKey("motion_enabled")
    }

    val pocketEnabled: Flow<Boolean> = context.dataStore.data.map {
        it[KEY_POCKET] ?: false
    }

    val chargerEnabled: Flow<Boolean> = context.dataStore.data.map {
        it[KEY_CHARGER] ?: false
    }

    val motionEnabled: Flow<Boolean> = context.dataStore.data.map {
        it[KEY_MOTION] ?: false
    }

    suspend fun setPocketEnabled(value: Boolean) {
        context.dataStore.edit {
            it[KEY_POCKET] = value
        }
    }

    suspend fun setChargerEnabled(value: Boolean) {
        context.dataStore.edit {
            it[KEY_CHARGER] = value
        }
    }

    suspend fun setMotionEnabled(value: Boolean) {
        context.dataStore.edit {
            it[KEY_MOTION] = value
        }
    }
}