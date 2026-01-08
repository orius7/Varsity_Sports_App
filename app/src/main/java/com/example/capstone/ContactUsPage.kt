package com.example.capstone

import android.app.Activity
import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.capstone.ui.theme.CapstoneTheme
import androidx.core.net.toUri

/**
 * Screen where users can send us a message via their mail app.
 * Once they return, we show a confirmation toast.
 */
class ContactUsPage : ComponentActivity() {
    // Tracks if we've launched the email intent so we can show a toast later
    private var emailLaunched: Boolean = false

    // Called by the UI to let us know the user tapped "Send"
    private fun markEmailLaunched() {
        emailLaunched = true
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Draw under system bars for a full-screen feel
        enableEdgeToEdge()
        setContent {
            CapstoneTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Color(0xFF002868)
                ) {
                    // Provide callback so UI can inform us when email starts
                    ContactUsBody(onEmailLaunched = { markEmailLaunched() })
                }
            }
        }
    }

    override fun onResume() {
        super.onResume()
        // If we come back from the mail app after sending, show a quick toast
        if (emailLaunched) {
            Toast.makeText(
                this,
                "Message sent! We will respond back soon.",
                Toast.LENGTH_SHORT
            ).show()
            emailLaunched = false
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ContactUsBody(
    // Callback to notify the Activity when Send is tapped
    onEmailLaunched: () -> Unit
) {
    // Hold the subject text
    val subjectState = remember { mutableStateOf(TextFieldValue()) }
    // Hold the message body text
    val messageState = remember { mutableStateOf(TextFieldValue()) }

    val context = LocalContext.current

    Column(modifier = Modifier.fillMaxSize()) {
        // Top app bar with centered title and a back button
        TopAppBar(
            title = {
                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "Contact Us",
                        color = Color(0xFFFFCA39),
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            },
            navigationIcon = {
                IconButton(
                    onClick = { (context as? Activity)?.finish() }
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                        contentDescription = "Back",
                        tint = Color.White
                    )
                }
            },
            actions = { Spacer(modifier = Modifier.size(48.dp)) },
            colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFF002868))
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp)
                .padding(top = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Subject input field
            RequiredField(
                label = "Subject",
                placeholder = "Subject",
                textState = subjectState
            )

            // Message input field allows multiple lines
            RequiredField(
                label = "Message",
                placeholder = "Your Message",
                singleLine = false,
                maxLines = 4,
                textState = messageState
            )

            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "* fields marked with an asterisk must be filled",
                color = Color.White.copy(alpha = 0.7f),
                fontSize = 12.sp,
                modifier = Modifier.align(Alignment.Start)
            )
            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = {
                    // Let Activity know we’re about to launch the email app
                    onEmailLaunched()

                    // Build a mailto: URI with recipient, subject, and body
                    val recipient = "abir2@asu.edu"
                    val subject = subjectState.value.text
                    val body = messageState.value.text
                    val mailUri = ("mailto:$recipient" +
                            "?subject=${Uri.encode(subject)}" +
                            "&body=${Uri.encode(body)}").toUri()
                    val emailIntent = Intent(Intent.ACTION_SENDTO, mailUri)

                    try {
                        context.startActivity(emailIntent)
                    } catch (e: ActivityNotFoundException) {
                        // No email app installed
                        Toast.makeText(
                            context,
                            "No email app found on device.",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                },
                modifier = Modifier.width(160.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFCA39))
            ) {
                Text(text = "Send", color = Color.Black, fontSize = 16.sp)
            }

            Spacer(modifier = Modifier.height(32.dp))

            Text(
                text = "You can also reach out to us on our social media pages!",
                color = Color.White,
                fontSize = 14.sp
            )
            Spacer(modifier = Modifier.height(16.dp))

            // Row of social icons that open links when tapped
            Row(horizontalArrangement = Arrangement.spacedBy(24.dp)) {
                Icon(
                    painter = painterResource(id = R.drawable.twitter_icon),
                    contentDescription = "Twitter",
                    tint = Color.White,
                    modifier = Modifier
                        .size(32.dp)
                        .clickable {
                            context.startActivity(
                                Intent(Intent.ACTION_VIEW, "https://x.com/VarsityShow".toUri())
                            )
                        }
                )
                Icon(
                    painter = painterResource(id = R.drawable.youtube_icon),
                    contentDescription = "YouTube",
                    tint = Color.Unspecified,
                    modifier = Modifier
                        .size(32.dp)
                        .clickable {
                            context.startActivity(
                                Intent(
                                    Intent.ACTION_VIEW,
                                    "https://www.youtube.com/@varsitysportsshow".toUri()
                                )
                            )
                        }
                )
                Icon(
                    painter = painterResource(id = R.drawable.website_icon),
                    contentDescription = "Website",
                    tint = Color.White,
                    modifier = Modifier
                        .size(32.dp)
                        .clickable {
                            context.startActivity(
                                Intent(Intent.ACTION_VIEW, "https://salmon-glacier-08dca301e.6.azurestaticapps.net/".toUri())
                            )
                        }
                )
                Icon(
                    painter = painterResource(id = R.drawable.facebook_icon),
                    contentDescription = "Facebook",
                    tint = Color.Unspecified,
                    modifier = Modifier
                        .size(32.dp)
                        .clickable {
                            context.startActivity(
                                Intent(Intent.ACTION_VIEW, "https://www.facebook.com/varsitysportsshow/".toUri())
                            )
                        }
                )
            }
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

/**
 * A labeled text field with a placeholder, marking required fields with an asterisk.
 * @param label      Text shown above the input.
 * @param placeholder Hint text when the field is empty.
 * @param textState  Mutable state of the text value.
 * @param singleLine True for single-line input.
 * @param maxLines   Maximum visible lines.
 */
@Composable
fun RequiredField(
    label: String,
    placeholder: String,
    textState: MutableState<TextFieldValue>,
    singleLine: Boolean = true,
    maxLines: Int = 1
) {
    Text(
        text = "$label *",
        color = Color.White,
        fontSize = 14.sp,
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 4.dp)
    )
    OutlinedTextField(
        value = textState.value,
        onValueChange = { textState.value = it },
        placeholder = { Text(text = placeholder, color = Color.Gray, fontSize = 14.sp) },
        textStyle = TextStyle(color = Color.White),
        singleLine = singleLine,
        maxLines = maxLines,
        modifier = Modifier.fillMaxWidth(),
        colors = TextFieldDefaults.colors(
            unfocusedContainerColor = Color.Transparent,
            focusedContainerColor = Color.Transparent,
            unfocusedIndicatorColor = Color.White.copy(alpha = 0.5f),
            focusedIndicatorColor = Color(0xFFFFCA39),
            cursorColor = Color(0xFFFFCA39)
        )
    )
    Spacer(modifier = Modifier.height(16.dp))
}

@Preview(showSystemUi = true)
@Composable
fun ContactUsPreview() {
    CapstoneTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = Color(0xFF002868)
        ) {
            ContactUsBody(onEmailLaunched = {})
        }
    }
}
