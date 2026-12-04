package com.example.myprofileapp

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun EditProfileForm(
    draft: ProfileData,
    onDraftChange: (ProfileData) -> Unit,
    onSave: () -> Unit,
    onCancel: () -> Unit,
) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        ProfileField("Nama", draft.name) { onDraftChange(draft.copy(name = it)) }
        ProfileField("Peran", draft.role) { onDraftChange(draft.copy(role = it)) }
        ProfileField("Email", draft.email) { onDraftChange(draft.copy(email = it)) }
        ProfileField("Nomor Telepon", draft.phone) { onDraftChange(draft.copy(phone = it)) }
        ProfileField("Lokasi", draft.location) { onDraftChange(draft.copy(location = it)) }

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = onSave, enabled = draft.name.isNotBlank()) { Text("Simpan") }
            OutlinedButton(onClick = onCancel) { Text("Batal") }
        }
    }
}

@Composable
private fun ProfileField(label: String, value: String, onValueChange: (String) -> Unit) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = Modifier.fillMaxWidth(),
        label = { Text(label) },
        singleLine = true,
    )
}
