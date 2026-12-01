package com.example.nihongomaster.data

import android.content.Context
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class ProgressManager(context: Context) {
    private val prefs = context.getSharedPreferences("nihongo_master_prefs", Context.MODE_PRIVATE)
    private val KEY_MASTERED = "mastered_ids"
    private val _masteredIds = MutableStateFlow(loadMastered())
    val masteredIds: StateFlow<Set<String>> = _masteredIds.asStateFlow()
    private fun loadMastered(): Set<String> {
        return prefs.getStringSet(KEY_MASTERED, emptySet())?.toSet() ?: emptySet()
    }
    fun toggleMastered(id: String) {
        val updated = _masteredIds.value.toMutableSet()
        if (updated.contains(id)) {
            updated.remove(id)
        } else {
            updated.add(id)
        }
        save(updated)
    }
    fun markMastered(id: String) {
        val updated = _masteredIds.value.toMutableSet()
        if (updated.add(id)) {
            save(updated)
        }
    }
    fun resetAll() {
        save(emptySet())
    }
    private fun save(newSet: Set<String>) {
        prefs.edit().putStringSet(KEY_MASTERED, newSet).apply()
        _masteredIds.value = newSet
    }
}