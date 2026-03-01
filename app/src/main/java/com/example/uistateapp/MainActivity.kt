package com.example.uistateapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            UIStateApp()
        }
    }
}

@Composable
fun UIStateApp() {

    // structured UI state
    var isLoggedIn by remember {
        mutableStateOf(false)
    }

    var username by remember {
        mutableStateOf("")
    }

    if (isLoggedIn) {

        WelcomeScreen(
            username = username,
            onLogout = {
                isLoggedIn = false
                username = ""
            }
        )

    } else {

        LoginScreen(
            username = username,
            onUsernameChange = {
                username = it
            },
            onLoginClick = {
                if (username.isNotEmpty()) {
                    isLoggedIn = true
                }
            }
        )
    }
}

@Composable
fun LoginScreen(
    username: String,
    onUsernameChange: (String) -> Unit,
    onLoginClick: () -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),

        verticalArrangement = Arrangement.Center,

        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "Login Screen",
            fontSize = 26.sp
        )

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(

            value = username,

            onValueChange = onUsernameChange,

            label = {
                Text("Enter Username")
            }
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(onClick = onLoginClick) {

            Text("Login")

        }
    }
}

@Composable
fun WelcomeScreen(
    username: String,
    onLogout: () -> Unit
) {

    Column(
        modifier = Modifier.fillMaxSize(),

        verticalArrangement = Arrangement.Center,

        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "Welcome, $username!",
            fontSize = 28.sp
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(onClick = onLogout) {

            Text("Logout")

        }
    }
}