package com.example.tugaspraktikum1.ui.theme.

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.tugaspraktikum.data.UserRepository
import com.example.tugaspraktikum.ui.theme.TugasPraktikumTheme
import com.example.tugaspraktikum1.data.UserRepository
import com.example.tugaspraktikum1.ui.screens.LoginScreen
import com.example.tugaspraktikum1.ui.screens.RegisterScreen
import com.example.tugaspraktikum1.ui.screens.UserListScreen
import com.example.tugaspraktikum1.ui.theme.YourAppTheme
class MainActivity : ComponentActivity() {
    private val userRepository = UserRepository()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            YourAppTheme {
                Surface(color = MaterialTheme.colorScheme.background) {
                    // Ganti dengan tampilan yang diinginkan
                    UserListScreen(userRepository)
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    TugasPraktikumTheme {
        Greeting("Android")
    }
}