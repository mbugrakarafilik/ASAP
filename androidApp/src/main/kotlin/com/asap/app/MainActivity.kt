package com.asap.app

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import com.asap.app.ui.home.HomeScreen
import com.asap.app.ui.login.LoginScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                var currentScreen by remember { mutableStateOf("login") }
                val context = LocalContext.current

                when (currentScreen) {
                    "login" -> {
                        LoginScreen(
                            onLoginSuccess = {
                                currentScreen = "home"
                            }
                        )
                    }
                    "home" -> {
                        BackHandler {
                            currentScreen = "login"
                        }
                        HomeScreen(
                            username = "mbk",
                            onModuleClick = { moduleId ->
                                Toast.makeText(context, "Seçilen modül: $moduleId", Toast.LENGTH_SHORT).show()
                            },
                            onLogoutClick = {
                                currentScreen = "login"
                            }
                        )
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MainPreview() {
    MaterialTheme {
        LoginScreen()
    }
}
