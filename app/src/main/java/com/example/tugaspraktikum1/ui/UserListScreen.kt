package com.example.tugaspraktikum1.ui



import androidx.compose.foundation.layout.Column

// UserListScreen.kt
package com.example.tugaspraktikum.ui.screens

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import com.example.tugaspraktikum.data.UserRepository

@Composable
fun UserListScreen(userRepository: UserRepository) {
    val users = userRepository.getAllUsers()

    Column {
        users.forEach { user ->
            Text(user.username)
            // Tambahkan tombol untuk edit dan delete
        }
    }
}

