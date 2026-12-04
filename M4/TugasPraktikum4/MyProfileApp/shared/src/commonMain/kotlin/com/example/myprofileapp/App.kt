package com.example.myprofileapp

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun App(vm: ProfileViewModel = viewModel { ProfileViewModel() }) {
    val state by vm.uiState.collectAsState()

    MaterialTheme(colorScheme = if (state.isDarkMode) darkColorScheme() else lightColorScheme()) {
        ProfileScreen(
            state = state,
            onDarkModeChange = vm::setDarkMode,
            onEdit = vm::editProfile,
            onDraftChange = vm::updateDraft,
            onSave = vm::saveProfile,
            onCancel = vm::cancelEdit,
        )
    }
}
