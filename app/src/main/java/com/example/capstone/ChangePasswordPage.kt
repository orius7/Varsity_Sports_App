package com.example.capstone

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.capstone.models.ChangePasswordInput
import com.example.capstone.models.LoginRequest
import com.example.capstone.ui.theme.CapstoneTheme
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

/**
 * Screen for handling user password changes.
 * User provides email, current password, and new password.
 * Verifies current password, updates it via API,
 * clears local session, and navigates back to login.
 */
class ChangePasswordPage : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Allow drawing under system bars for edge-to-edge experience
        enableEdgeToEdge()
        setContent {
            // Apply app theme
            CapstoneTheme {
                // Root surface with background color
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Color(0xFF002868)
                ) {
                    ChangePasswordScreen()
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChangePasswordScreen() {
    // Obtain Android context for Toasts and navigation
    val context = LocalContext.current
    // Get current activity to handle back navigation
    val activity = LocalContext.current.findActivity()
    // Scope for launching coroutines
    val scope = rememberCoroutineScope()

    // State holders for user input fields
    var email by remember { mutableStateOf("") }
    var currentPassword by remember { mutableStateOf("") }
    var newPassword by remember { mutableStateOf("") }

    // API client configured with auth header if available
    val api = remember(context) { ApiClient.service(context) }

    // Scaffold provides top app bar and content layout
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        text = "Change Password",
                        color = Color(0xFFFFCA39),
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold
                    )
                },
                navigationIcon = {
                    // Back arrow to close this screen
                    IconButton(onClick = { activity?.finish() }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                            contentDescription = "Back",
                            tint = Color.White
                        )
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = Color(0xFF002868)
                )
            )
        },
        containerColor = Color(0xFF002868)
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Top
        ) {
            Spacer(Modifier.height(24.dp))

            // Email input field
            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("Enter Your Email", color = Color.White) },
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

            Spacer(Modifier.height(16.dp))

            // Current password input field
            OutlinedTextField(
                value = currentPassword,
                onValueChange = { currentPassword = it },
                label = { Text("Current Password", color = Color.White) },
                singleLine = true,
                visualTransformation = PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color(0xFFFFCA39),
                    unfocusedBorderColor = Color.White,
                    cursorColor = Color(0xFFFFCA39),
                    focusedLabelColor = Color(0xFFFFCA39),
                    unfocusedLabelColor = Color.White
                ),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(16.dp))

            // New password input field
            OutlinedTextField(
                value = newPassword,
                onValueChange = { newPassword = it },
                label = { Text("New Password", color = Color.White) },
                singleLine = true,
                visualTransformation = PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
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

            // Save button triggers password change flow
            Button(
                onClick = {
                    scope.launch(Dispatchers.IO) {
                        try {
                            // Step 1: Verify current password via login API
                            val verifyReq = LoginRequest(
                                userNameOrEmailAddress = email,
                                password = currentPassword,
                                rememberMe = true
                            )
                            val verifyResp = api.checkPassword(verifyReq)
                            if (!verifyResp.isSuccessful) {
                                // Inform user if verification failed
                                withContext(Dispatchers.Main) {
                                    Toast.makeText(
                                        context,
                                        "Current password is incorrect",
                                        Toast.LENGTH_SHORT
                                    ).show()
                                }
                                return@launch
                            }

                            // Step 2: Call change-password API with verified credentials
                            val changeInput = ChangePasswordInput(
                                currentPassword = currentPassword,
                                newPassword = newPassword
                            )
                            val changeResp = api.changePassword(changeInput)

                            withContext(Dispatchers.Main) {
                                if (changeResp.isSuccessful) {
                                    // Step 3: Clear saved user session on success
                                    val prefs = context.getSharedPreferences(
                                        "user_prefs",
                                        Context.MODE_PRIVATE
                                    )
                                    prefs.edit().clear().apply()

                                    Toast.makeText(
                                        context,
                                        "Password changed successfully! Please log in again",
                                        Toast.LENGTH_SHORT
                                    ).show()

                                    // Step 4: Navigate to login page, clearing back stack
                                    context.startActivity(
                                        Intent(context, LogInPage::class.java).apply {
                                            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                                        }
                                    )
                                } else {
                                    // Show error code if change fails
                                    Toast.makeText(
                                        context,
                                        "Failed to change password (${changeResp.code()})",
                                        Toast.LENGTH_SHORT
                                    ).show()
                                }
                            }
                        } catch (e: Exception) {
                            // Catch and display any unexpected errors
                            withContext(Dispatchers.Main) {
                                Toast.makeText(
                                    context,
                                    "Error: ${e.localizedMessage}",
                                    Toast.LENGTH_SHORT
                                ).show()
                            }
                        }
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFCA39)),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
            ) {
                Text(text = "Save Password", color = Color.Black, fontSize = 16.sp)
            }
        }
    }
}

@Preview(showSystemUi = true, showBackground = true)
@Composable
fun ChangePasswordPagePreview() {
    // Preview screen
    CapstoneTheme {
        ChangePasswordScreen()
    }
}
