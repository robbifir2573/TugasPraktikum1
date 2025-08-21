package com.example.tugaspraktikum1.ui

import com.example.tugaspraktikum.data.UserRepository

// LoginScreen.kt
package com.example.yourapp.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import com.example.tugaspraktikum1.data.UserRepository

@Composable
fun LoginScreen(userRepository: UserRepository) {
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Column {
        TextField(value = username, onValueChange = { username = it }, label = { Text("Username") })
        TextField(value = password, onValueChange = { password = it }, label = { Text("Password") })
        Button(onClick = {
            val user = userRepository.login(username, password)
            // Handle login result
        }) {
            Text("Login")
        }
    }
}
