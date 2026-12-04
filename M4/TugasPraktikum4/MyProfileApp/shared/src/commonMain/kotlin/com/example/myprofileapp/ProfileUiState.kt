package com.example.myprofileapp

data class ProfileData(
    val name: String = "Frichintia Niken Gita Natasyah",
    val role: String = "Mahasiswa Teknik Informatika ITERA",
    val email: String = "frichintia.124140106@student.itera.ac.id",
    val phone: String = "+62 812-3456-7890",
    val location: String = "Bandar Lampung, Indonesia",
)

data class ProfileUiState(
    val profile: ProfileData = ProfileData(),
    val draft: ProfileData? = null,
    val isDarkMode: Boolean = false,
)
