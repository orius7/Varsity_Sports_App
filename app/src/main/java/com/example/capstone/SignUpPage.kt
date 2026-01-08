@file:OptIn(ExperimentalMaterial3Api::class)
package com.example.capstone

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.capstone.models.AccountRegister
import com.example.capstone.ui.theme.CapstoneTheme
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.json.JSONObject


// Activity that displays the Sign-Up screen.
class SignUpPage : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Enable full-screen, edge-to-edge mode.
        enableEdgeToEdge()
        setContent {
            CapstoneTheme {
                // Main container with a navy background.
                Surface(modifier = Modifier.fillMaxSize(), color = Color(0xFF002868)) {
                    SignUpScreen()
                }
            }
        }
    }
}

// Composable function that builds the Sign-Up screen UI.
@Composable
fun SignUpScreen() {
    val context = LocalContext.current
    // State variables to hold user input.
    var userName by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var reenterPassword by remember { mutableStateOf("") }

    var errorMessage by remember { mutableStateOf<String?>(null) }
    var passwordVisible by remember { mutableStateOf(false) }//eye icon for showing/hiding password
    var reenterPasswordVisible by remember { mutableStateOf(false) }


    // Scaffold provides a basic layout with an app bar.
    Scaffold(
        topBar = {
            TopAppBar(
                title = { /* No title text on the app bar */ },
                navigationIcon = {
                    // Back arrow button to return to the login screen.
                    IconButton(onClick = { context.startActivity(Intent(context, LogInPage::class.java)) }) {
                        Icon(imageVector = Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFF002868))
            )
        },
        containerColor = Color(0xFF002868)
    ) { innerPadding ->
        // Main content column that scrolls vertically.
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(innerPadding)
                .background(Color(0xFF002868))
                .padding(horizontal = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Top
        ) {
            Spacer(modifier = Modifier.height(24.dp))
            // Display the Varsity logo.
            Image(
                painter = painterResource(id = R.drawable.ic_varsitylogo),
                contentDescription = "Varsity Logo",
                modifier = Modifier.size(150.dp)
            )
            Spacer(modifier = Modifier.height(24.dp))
            // Input field for username.
            OutlinedTextField(
                value = userName,
                onValueChange = { userName = it },
                label = { Text("Username", color = Color.White) },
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

            // Input field for email.
            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("Email", color = Color.White) },
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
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
            // Input field for password.
            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                label = { Text("Password", color = Color.White) },
                singleLine = true,
                visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                textStyle = LocalTextStyle.current.copy(color = Color.White),
                trailingIcon = {
                    val image = if (passwordVisible)
                        Icons.Filled.Visibility
                    else Icons.Filled.VisibilityOff

                    val description = if (passwordVisible) "Hide password" else "Show password"

                    IconButton(onClick = { passwordVisible = !passwordVisible }) {
                        Icon(imageVector = image, contentDescription = description, tint = Color.White)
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

            Spacer(modifier = Modifier.height(16.dp))
            // Input field for re-entering the password.
            OutlinedTextField(
                value = reenterPassword,
                onValueChange = { reenterPassword = it },
                label = { Text("Re-enter Password", color = Color.White) },
                singleLine = true,
                visualTransformation = if (reenterPasswordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                textStyle = LocalTextStyle.current.copy(color = Color.White),
                trailingIcon = {
                    val image = if (reenterPasswordVisible)
                        Icons.Filled.Visibility
                    else Icons.Filled.VisibilityOff

                    val description = if (reenterPasswordVisible) "Hide password" else "Show password"

                    IconButton(onClick = { reenterPasswordVisible = !reenterPasswordVisible }) {
                        Icon(imageVector = image, contentDescription = description, tint = Color.White)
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

            Spacer(modifier = Modifier.height(24.dp))
            // Button to register and proceed to the Home page.
            Button(
                onClick = onClick@{
                    if (password != reenterPassword) {
                        errorMessage = "Passwords do not match"
                        return@onClick
                    }

                    val registerRequest = AccountRegister(
                        userName = userName,
                        emailAddress = email,
                        password = password,
                        appName = "VarsitySportsApp"
                    )

                    CoroutineScope(Dispatchers.IO).launch {
                        try {
                            val response = RetrofitClient.api.registerUser(registerRequest)
                            withContext(Dispatchers.Main) {
                                if (response.isSuccessful) {
                                    context.startActivity(Intent(context, LogInPage::class.java))
                                } else {
                                    // Extract and display the error message
                                    val errorBody = response.errorBody()?.string()
                                    errorBody?.let {
                                        try {
                                            val json = JSONObject(it)
                                            val message = json.getJSONObject("error").getString("message")
                                            errorMessage = message
                                        } catch (e: Exception) {
                                            errorMessage = "Registration failed. Please try again."
                                        }
                                    } ?: run {
                                        errorMessage = "Registration failed. Please try again."
                                    }
                                }
                            }
                        } catch (e: Exception) {
                            withContext(Dispatchers.Main) {
                                errorMessage = "Network error: ${e.localizedMessage}"
                            }
                        }
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFCA39)),
                modifier = Modifier.width(200.dp)
            ) {
                Text(text = "SIGN UP", color = Color.Black)
            }

// Show error message if any
            errorMessage?.let {
                Text(
                    text = it,
                    color = Color.Red,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }
            Spacer(modifier = Modifier.height(8.dp))

            // Text divider "OR".
            /*
            Text(text = "OR", color = Color.White, fontSize = 14.sp)
            Spacer(modifier = Modifier.height(8.dp))
            // Button for Google sign-in.
            Button(
                onClick = { /* TODO: Implement Google Sign-In */ },
                colors = ButtonDefaults.buttonColors(containerColor = Color.White),
                modifier = Modifier.width(220.dp)
            ) {
                Image(
                    painter = painterResource(id = R.drawable.ic_googlelogo),
                    contentDescription = "Google Logo",
                    modifier = Modifier.size(32.dp).padding(end = 8.dp)
                )
                Text(text = "Sign in with Google", color = Color.Black)
            }

             */
            Spacer(modifier = Modifier.height(32.dp))
            // Agreement text.
            Text(
                text = "By registering with us you agree to Varsity Sports Show’s Terms of Service and Privacy & Security Policy",
                color = Color.White,
                fontSize = 12.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(16.dp))
            // Clickable link to Privacy & Security Policy.
            Text(
                text = "Privacy & Security Policy",
                color = Color(0xFFFFCA39),
                fontSize = 12.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth().clickable {
                    context.startActivity(Intent(context, PrivacyAndSecurityPage::class.java))
                }
            )
            Spacer(modifier = Modifier.height(8.dp))
            // Clickable link to Terms of Service.
            Text(
                text = "Terms of Service",
                color = Color(0xFFFFCA39),
                fontSize = 12.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth().clickable {
                    context.startActivity(Intent(context, TermsOfServicePage::class.java))
                }
            )
            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}

// Preview for the Sign-Up page.
@Preview(showSystemUi = true, showBackground = true)
@Composable
fun SignUpPagePreview() {
    CapstoneTheme {
        Surface(modifier = Modifier.fillMaxSize(), color = Color(0xFF002868)) {
            SignUpScreen()
        }
    }
}
