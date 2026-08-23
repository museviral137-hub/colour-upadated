package com.example.repository

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.model.NutritionGoal
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

private val Context.goalPreferencesDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "goal_prefs"
)

/**
 * Single source of truth for the user's currently selected nutrition goal.
 *
 * The in-memory [selectedGoal] StateFlow is what every screen observes, but
 * it is now backed by DataStore so the selection survives a full app/process
 * restart instead of resetting to the [NutritionGoal.WEIGHT_LOSS] default
 * every cold start.
 */
object GoalManager {
    private val _selectedGoal = MutableStateFlow(NutritionGoal.WEIGHT_LOSS)
    val selectedGoal: StateFlow<NutritionGoal> = _selectedGoal.asStateFlow()

    private val selectedGoalKey = stringPreferencesKey("selected_goal_id")
    private val persistScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    private var dataStore: DataStore<Preferences>? = null

    /**
     * Wires this manager to disk-backed storage. Call once (e.g. from
     * MainActivity.onCreate) before [restoreSavedGoal] is awaited.
     * Safe to call more than once; only the first call takes effect.
     */
    fun init(context: Context) {
        if (dataStore == null) {
            dataStore = context.applicationContext.goalPreferencesDataStore
        }
    }

    /**
     * Loads the previously saved goal (if any) from disk and applies it as
     * the current selection. Suspends until the read completes so a cold
     * start can wait for this before navigating to Home, avoiding a flash
     * of the wrong goal's Home screen. If nothing was ever saved (brand-new
     * user), the existing default goal is left untouched.
     */
    suspend fun restoreSavedGoal() {
        val store = dataStore ?: return
        val savedId = store.data.first()[selectedGoalKey]
        if (savedId != null) {
            _selectedGoal.value = NutritionGoal.fromString(savedId)
        }
    }

    fun setGoal(goal: NutritionGoal) {
        _selectedGoal.value = goal
        persist(goal)
    }

    fun setGoalByName(name: String) {
        setGoal(NutritionGoal.fromString(name))
    }

    fun getGoal(): NutritionGoal = _selectedGoal.value

    private fun persist(goal: NutritionGoal) {
        val store = dataStore ?: return
        persistScope.launch {
            store.edit { prefs -> prefs[selectedGoalKey] = goal.id }
        }
    }
}
