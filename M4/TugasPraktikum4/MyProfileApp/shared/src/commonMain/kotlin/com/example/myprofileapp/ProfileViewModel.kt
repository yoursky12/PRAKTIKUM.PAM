package com.example.myprofileapp

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class ProfileViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(ProfileUiState())
    val uiState = _uiState.asStateFlow()

    fun setDarkMode(enabled: Boolean) {
        _uiState.update { it.copy(isDarkMode = enabled) }
    }

    fun editProfile() {
        _uiState.update { it.copy(draft = it.profile) }
    }

    fun updateDraft(draft: ProfileData) {
        _uiState.update { if (it.draft != null) it.copy(draft = draft) else it }
    }

    fun saveProfile() {
        _uiState.update { state ->
            val draft = state.draft
            if (draft == null || draft.name.isBlank()) state
            else state.copy(profile = draft, draft = null)
        }
    }

    fun cancelEdit() {
        _uiState.update { it.copy(draft = null) }
    }
}
