package com.example.capstone

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.rememberAsyncImagePainter
import com.example.capstone.ui.theme.CapstoneTheme

class ProfilePageActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CapstoneTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Color(0xFF002868)
                ) {
                    Column(modifier = Modifier.fillMaxSize()) {
                        Box(modifier = Modifier.weight(1f)) {
                            ProfilePageBody()
                        }
                        BottomNavigationBar(selectedItem = "Profile")
                    }
                }
            }
        }
    }
}

@Composable
fun ProfilePageBody() {
    val context = LocalContext.current

    // Launcher for picking an image from gallery
    val launcher = rememberLauncherForActivityResult(
        ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        uri?.let { UserData.userProfilePicture.value = it.toString() }
    }

    // State flags for edit modes
    var isEditingBio by remember { mutableStateOf(false) }
    var isEditingUsername by remember { mutableStateOf(false) }

    // Buffers to hold draft edits
    var bioText by remember { mutableStateOf(UserData.userBio.value) }
    var usernameText by remember {
        mutableStateOf(UserData.userName.value.removePrefix("@"))
    }

    Column(
        Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "PROFILE",
            color = Color(0xFFFFCA39),
            fontSize = 24.sp,
            modifier = Modifier.padding(top = 48.dp, bottom = 16.dp)
        )

        // Profile image or placeholder
        Box {
            if (UserData.userProfilePicture.value.isNotBlank()) {
                Image(
                    painter = rememberAsyncImagePainter(UserData.userProfilePicture.value),
                    contentDescription = null,
                    modifier = Modifier
                        .size(100.dp)
                        .clip(CircleShape),
                    contentScale = ContentScale.Crop
                )
            } else {
                Icon(
                    Icons.Rounded.Person,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier
                        .size(100.dp)
                        .background(Color.Gray, CircleShape)
                        .padding(16.dp)
                )
            }
            IconButton(
                onClick = { launcher.launch("image/*") },
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .size(28.dp)
                    .background(Color.Black.copy(alpha = 0.4f), CircleShape)
            ) {
                Icon(Icons.Filled.Add, contentDescription = "Add Photo", tint = Color.White)
            }
        }

        Spacer(Modifier.height(12.dp))

        // Username edit or display
        if (isEditingUsername) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                OutlinedTextField(
                    value = usernameText,
                    onValueChange = { usernameText = it },
                    placeholder = { Text("@username", color = Color.Gray) },
                    singleLine = true,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 32.dp),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
                    trailingIcon = {
                        IconButton(onClick = {
                            UserData.userName.value = "@${usernameText.trim()}"
                            isEditingUsername = false
                        }) {
                            Icon(Icons.Filled.Edit, contentDescription = "Save Username Edit", tint = Color.White)
                        }
                    }
                )
            }
            Button(
                onClick = {
                    UserData.userName.value = usernameText
                    isEditingUsername = false
                },
                modifier = Modifier.padding(top = 8.dp)
            ) {
                Text(text = "Save UserName", color = Color.Black)
            }
        } else {
            Text(
                text = UserData.userName.value.ifBlank { "@username" },
                color = Color.White,
                fontSize = 18.sp,
                modifier = Modifier
                    .padding(vertical = 8.dp)
                    .clickable {
                        usernameText = UserData.userName.value.removePrefix("@")
                        isEditingUsername = true
                    }
            )
        }

        Spacer(Modifier.height(16.dp))

        // Bio edit or display
        // ——— Bio section ———
        if (isEditingBio) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "Bio:",
                    color = Color.White,
                    fontSize = 14.sp,
                    modifier = Modifier.padding(end = 8.dp)
                )
                OutlinedTextField(
                    value = bioText,
                    onValueChange = { bioText = it },
                    modifier = Modifier.weight(1f),
                    textStyle = TextStyle(color = Color.White, fontSize = 14.sp),
                    placeholder = {
                        Text("Add your bio...", color = Color.LightGray, fontSize = 14.sp)
                    },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Color.White,
                        unfocusedBorderColor = Color.White,
                        disabledBorderColor = Color.White,
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White,
                        cursorColor = Color.White,
                        focusedPlaceholderColor = Color.LightGray,
                        unfocusedPlaceholderColor = Color.LightGray
                    )
                )
            }
            Button(
                onClick = {
                    UserData.userBio.value = bioText
                    isEditingBio = false
                },
                modifier = Modifier.padding(top = 8.dp)
            ) {
                Text(text = "Save Bio", color = Color.Black)
            }
        } else {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "Bio:",
                    color = Color.White,
                    fontSize = 14.sp,
                    modifier = Modifier.padding(end = 8.dp)
                )
                OutlinedTextField(
                    value = UserData.userBio.value,
                    onValueChange = {},
                    readOnly = true,
                    modifier = Modifier
                        .weight(1f)
                        .height(120.dp),
                    textStyle = TextStyle(color = Color.White, fontSize = 14.sp),
                    placeholder = {
                        Text("Add your bio...", color = Color.LightGray, fontSize = 14.sp)
                    },
                    trailingIcon = {
                        IconButton(onClick = { isEditingBio = true }) {
                            Icon(
                                imageVector = Icons.Rounded.Edit,
                                contentDescription = "Edit Bio",
                                tint = Color.White
                            )
                        }
                    },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Color.White,
                        unfocusedBorderColor = Color.White,
                        disabledBorderColor = Color.White,
                        disabledTextColor = Color.White,
                        disabledPlaceholderColor = Color.LightGray,
                        focusedPlaceholderColor = Color.LightGray,
                        unfocusedPlaceholderColor = Color.LightGray
                    )
                )
            }
        }

        Spacer(Modifier.height(24.dp))

        // Navigation buttons for profile actions
        ProfileButton("Change Password") {
            context.startActivity(Intent(context, ChangePasswordPage::class.java))
        }
        ProfileButton("Contact Us") {
            context.startActivity(Intent(context, ContactUsPage::class.java))
        }
        ProfileButton("Log Out") {
            context.startActivity(Intent(context, LogInPage::class.java))
        }

        Spacer(Modifier.height(32.dp))

        TextButton(onClick = { /* TODO: delete account */ }) {
            Text("Delete Account", color = Color.Red)
        }
    }
}

@Composable
fun ProfileButton(text: String, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .width(220.dp)
            .height(48.dp)
            .padding(vertical = 4.dp),
        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFCA39))
    ) {
        Text(text, color = Color.Black)
    }
}

@Preview(showSystemUi = true)
@Composable
fun ProfilePagePreview() {
    CapstoneTheme {
        Surface(Modifier.fillMaxSize(), color = Color(0xFF002868)) {
            Column(Modifier.fillMaxSize()) {
                Box(Modifier.weight(1f)) { ProfilePageBody() }
                BottomNavigationBar(selectedItem = "Profile")
            }
        }
    }
}
