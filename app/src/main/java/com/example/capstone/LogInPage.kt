@file:OptIn(ExperimentalMaterial3Api::class)
package com.example.capstone

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import android.content.Context
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.net.toUri
import com.example.capstone.ui.theme.CapstoneTheme
import com.example.capstone.models.LoginRequest
import com.example.capstone.models.AbpLoginResult
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

/**
 * Hosts the login screen and orchestrates user authentication.
 */
class LogInPage : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Draw content under the system bars for edge-to-edge design
        enableEdgeToEdge()
        setContent {
            CapstoneTheme {
                // Main surface with background color
                Surface(modifier = Modifier.fillMaxSize(), color = Color(0xFF002868)) {
                    LogInScreen()
                }
            }
        }
    }
}

@Composable
fun LogInScreen() {
    // Context for launching activities and showing toasts
    val context = LocalContext.current

    // State holders for user input and UI behavior
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }
    var isLoading by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF002868))
            .padding(horizontal = 32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Display the app logo at the top
        Image(
            painter = painterResource(id = R.drawable.ic_varsitylogo),
            contentDescription = "Varsity Sports Show logo",
            modifier = Modifier.size(150.dp)
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Screen title
        Text(text = "Login", color = Color.White, fontSize = 24.sp)

        Spacer(modifier = Modifier.height(32.dp))

        // Email input field
        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Email", color = Color.White) },
            leadingIcon = {
                Icon(imageVector = Icons.Default.Person, contentDescription = null, tint = Color.White)
            },
            singleLine = true,
            textStyle = LocalTextStyle.current.copy(color = Color.White),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color(0xFFFFCA39),
                unfocusedBorderColor = Color.White,
                cursorColor = Color(0xFFFFCA39),
                focusedLabelColor = Color(0xFFFFCA39),
                unfocusedLabelColor = Color.White
            ),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Password input field with visibility toggle
        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Password", color = Color.White) },
            singleLine = true,
            visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            textStyle = LocalTextStyle.current.copy(color = Color.White),
            trailingIcon = {
                IconButton(onClick = { passwordVisible = !passwordVisible }) {
                    val icon = if (passwordVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff
                    Icon(imageVector = icon, contentDescription = null, tint = Color.White)
                }
            },
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color(0xFFFFCA39),
                unfocusedBorderColor = Color.White,
                cursorColor = Color(0xFFFFCA39),
                focusedLabelColor = Color(0xFFFFCA39),
                unfocusedLabelColor = Color.White
            ),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Link to reset password screen
        Text(
            text = "Forgot Password?",
            color = Color(0xFFFFCA39),
            fontSize = 14.sp,
            modifier = Modifier.clickable {
                context.startActivity(Intent(context, ResetPasswordPage::class.java))
            }
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Login button triggers the API call
        Button(
            onClick = {
                // Show loading state
                isLoading = true
                val loginRequest = LoginRequest(
                    userNameOrEmailAddress = email,
                    password = password,
                    rememberMe = true
                )
                CoroutineScope(Dispatchers.IO).launch {
                    try {
                        val response = RetrofitClient.api.loginUser(loginRequest)
                        withContext(Dispatchers.Main) {
                            isLoading = false
                            val result = response.body()
                            if (response.isSuccessful && result != null) {
                                // Store tokens in SharedPreferences
                                val prefs = context.getSharedPreferences("app_prefs", Context.MODE_PRIVATE)
                                prefs.edit()
                                    .putString("ACCESS_TOKEN", result.accessToken)
                                    .putString("ENCRYPTED_ACCESS_TOKEN", result.encryptedAccessToken)
                                    .putLong("EXPIRE_IN_SECONDS", result.expireInSeconds.toLong())
                                    .putString("USER_ID", result.userId)
                                    .apply()

                                Toast.makeText(context, "Login successful", Toast.LENGTH_SHORT).show()
                                // Navigate to home screen
                                context.startActivity(Intent(context, HomePage::class.java))
                            } else {
                                Toast.makeText(context, "Login failed. Please try again.", Toast.LENGTH_SHORT).show()
                            }
                        }
                    } catch (e: Exception) {
                        withContext(Dispatchers.Main) {
                            isLoading = false
                            Toast.makeText(context, "Network error: ${e.localizedMessage}", Toast.LENGTH_SHORT).show()
                        }
                    }
                }
            },
            enabled = !isLoading,
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFCA39)),
            modifier = Modifier.width(160.dp)
        ) {
            Text(text = if (isLoading) "Logging in..." else "LOGIN", color = Color.Black)
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Prompt new users to sign up
        Text(text = "Don't have an account?", color = Color.White, fontSize = 14.sp)
        Spacer(modifier = Modifier.height(8.dp))
        Button(
            onClick = {
                // Open the sign-up page in a browser
                context.startActivity(
                    Intent(
                        Intent.ACTION_VIEW,
                        "https://vss-backend-api-fmbjgachhph9byce.westus2-01.azurewebsites.net/Account/Register?returnUrl=https%3A%2F%2Fsalmon-glacier-08dca301e.6.azurestaticapps.net%2Flanding".toUri()
                    )
                )
            },
            colors = ButtonDefaults.buttonColors(containerColor = Color.White),
            modifier = Modifier.width(180.dp)
        ) {
            Text(text = "Register / Sign Up", color = Color.Black)
        }

        Spacer(modifier = Modifier.height(64.dp))

        // Links to policy pages
        Text(
            text = "Privacy & Security Policy",
            color = Color(0xFFFFCA39),
            fontSize = 12.sp,
            modifier = Modifier.clickable {
                context.startActivity(Intent(context, PrivacyAndSecurityPage::class.java))
            }
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "Terms of Service",
            color = Color(0xFFFFCA39),
            fontSize = 12.sp,
            modifier = Modifier.clickable {
                context.startActivity(Intent(context, TermsOfServicePage::class.java))
            }
        )
    }
}

@Preview(showSystemUi = true)
@Composable
fun LogInPagePreview() {
    CapstoneTheme {
        Surface(modifier = Modifier.fillMaxSize(), color = Color(0xFF002868)) {
            LogInScreen()
        }
    }
}
