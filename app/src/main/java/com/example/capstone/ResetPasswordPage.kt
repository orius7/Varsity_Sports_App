package com.example.capstone

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.capstone.models.PasswordResetCodeRequest
import com.example.capstone.ui.theme.CapstoneTheme
import kotlinx.coroutines.*

class ResetPasswordPage : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // allow content to draw behind system bars for an immersive look
        enableEdgeToEdge()
        // launch Compose UI with our app's theme
        setContent {
            CapstoneTheme {
                // full-screen container with our brand color
                Surface(modifier = Modifier.fillMaxSize(), color = Color(0xFF002868)) {
                    ResetPasswordScreen()
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ResetPasswordScreen() {
    // get the current Android context for Toasts and navigation
    val context = LocalContext.current
    // track the text entered into the email field
    var email by remember { mutableStateOf("") }

    Scaffold(
        // app bar with a back button and title
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text("Reset Password", color = Color(0xFFFFCA39), fontSize = 24.sp)
                },
                navigationIcon = {
                    IconButton(onClick = { (context as ComponentActivity).finish() }) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = null, tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = Color(0xFF002868))
            )
        },
        containerColor = Color(0xFF002868) // match the app background
    ) { padding ->
        // main content column: scrollable and centered
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(padding)
                .padding(32.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.height(24.dp))

            // instruction for the user
            Text(
                "Enter your email to receive a password reset link",
                color = Color.White,
                textAlign = TextAlign.Center
            )

            Spacer(Modifier.height(24.dp))

            // input field for the user's email address
            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("Email", color = Color.White) },
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color(0xFFFFCA39),
                    unfocusedBorderColor = Color.White,
                    cursorColor = Color(0xFFFFCA39),
                    focusedLabelColor = Color(0xFFFFCA39),
                    unfocusedLabelColor = Color.White
                ),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(24.dp))

            // button to trigger the password reset request
            Button(
                onClick = {
                    // if no email is provided, show a quick message
                    if (email.isBlank()) {
                        Toast.makeText(context, "Email cannot be empty", Toast.LENGTH_SHORT).show()
                        return@Button
                    }
                    // perform network operation off the main thread
                    CoroutineScope(Dispatchers.IO).launch {
                        val req = PasswordResetCodeRequest(
                            email = email,
                            appName = "MVC",
                            returnUrl = "",
                            returnUrlHash = ""
                        )
                        try {
                            // send the reset-code request
                            val resp = RetrofitClient.api.sendPasswordResetCode(req)
                            withContext(Dispatchers.Main) {
                                if (resp.isSuccessful) {
                                    // let the user know to check their inbox
                                    Toast.makeText(
                                        context,
                                        "The recovery link has been sent! Please check your inbox for the next steps.",
                                        Toast.LENGTH_LONG
                                    ).show()
                                    // go back to the login screen
                                    context.startActivity(Intent(context, LogInPage::class.java))
                                } else {
                                    // handle server-side errors
                                    Toast.makeText(context, "Error sending request", Toast.LENGTH_SHORT).show()
                                }
                            }
                        } catch (e: Exception) {
                            // handle network failures
                            withContext(Dispatchers.Main) {
                                Toast.makeText(context, "Network error", Toast.LENGTH_SHORT).show()
                            }
                        }
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFCA39))
            ) {
                Text("Request Recovery Link", color = Color.Black)
            }
        }
    }
}

@Preview(showSystemUi = true, showBackground = true)
@Composable
fun ResetPasswordPagePreview() {
    // preview the ResetPasswordScreen in Android Studio
    CapstoneTheme {
        Surface(modifier = Modifier.fillMaxSize(), color = Color(0xFF002868)) {
            ResetPasswordScreen()
        }
    }
}
