

package com.example.tugaspraktikum1.ui

import androidx.compose.foundation.layout.Column
import com.example.tugaspraktikum.data.User
import com.example.tugaspraktikum.data.UserRepository

// RegisterScreen.kt
package com.example.tugaspraktikum.ui.screens

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue

@Composable
fun RegisterScreen(userRepository: UserRepository) {
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Column {
        TextField(value = username, onValueChange = { username = it }, label = { Text("Username") })
        TextField(value = password, onValueChange = { password = it }, label = { Text("Password") })
        Button(onClick = {
            val newUser  = User(id = userRepository.getAllUsers().size + 1, username = username, password = password)
            userRepository.register(newUser )
            // Handle registration result
        }) {
            Text("Register")
        }
    }
}
