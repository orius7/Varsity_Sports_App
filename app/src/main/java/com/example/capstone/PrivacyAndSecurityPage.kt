package com.example.capstone

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.LocalActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.capstone.ui.theme.CapstoneTheme

// Main activity for the Privacy & Security page.
class PrivacyAndSecurityPage : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Enable edge-to-edge display.
        enableEdgeToEdge()
        setContent {
            CapstoneTheme {
                // Full-screen container with a navy background.
                Surface(modifier = Modifier.fillMaxSize(), color = Color(0xFF002868)) {
                    // Build the Privacy & Security screen.
                    PrivacyAndSecurityBody()
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PrivacyAndSecurityBody() {
    Column(modifier = Modifier.fillMaxSize()) {
        // Top app bar with title and a back button.
        TopAppBar(
            title = {
                Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                    Text(
                        text = "Privacy & Security",
                        color = Color(0xFFFFCA39),
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            },
            navigationIcon = {
                val activity = LocalActivity.current
                IconButton(onClick = { activity?.finish() }) {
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
        // Scrollable content area for the privacy policy.
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp)
                .padding(top = 16.dp)
                .padding(bottom = 40.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.Start
        ) {
            Text(
                text = "Last updated on Feb 20, 2025",
                color = Color(0xFFFFCA39),
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                modifier = Modifier.padding(bottom = 12.dp)
            )
            // Display the privacy policy text.
            PrivacyAndSecurityText()
        }
    }
}

@Composable
fun PrivacyAndSecurityText() {
    val policy = listOf(
        "At Varsity Sports, protecting your privacy and securing your data is our top priority. This Privacy and Security Policy explains how we collect, use, store, and safeguard your information when you use our Android app.",
        "1. Information Collection",
        "   • We may collect personal information such as your name, email address, subscription details, and payment information when you register or subscribe. We also gather non-personal data like device information, IP address, and usage statistics to help enhance your app experience.",
        "2. Use of Information",
        "   • Your information is used to provide personalized content, manage subscriptions, improve app functionality, and send important updates or promotional communications. We use your data solely for purposes that directly support our service.",
        "3. Data Sharing and Disclosure",
        "   • We do not sell your personal data. Your information may be shared with trusted third-party service providers (such as payment processors) solely for operational purposes or as required by law. All third parties are contractually obligated to maintain the confidentiality and security of your data.",
        "4. Data Security",
        "   • We employ industry-standard security measures—including encryption and secure server technology—to protect your data from unauthorized access or disclosure. Our systems are regularly monitored and updated to ensure the highest level of security.",
        "5. User Rights",
        "   • You have the right to access, update, or delete your personal information. For any questions or requests regarding your data, please contact our support team at info@varsitysportsshow.com.",
        "6. Policy Updates",
        "   • We may periodically update this policy to reflect changes in our practices or legal requirements. If updates are made, we will notify you via the app or through email. Continued use of the app constitutes your acceptance of the updated policy.",
        "7. Contact Us",
        "   • If you have any questions about this Privacy and Security Policy or our data practices, please reach out to us at info@varsitysportsshow.com.",
        "Please review these policies periodically, as they may be updated from time to time."
    )
    Column {
        for (section in policy) {
            Text(
                text = section,
                color = Color.White,
                fontSize = 14.sp,
                textAlign = if (section.contains("•")) TextAlign.Start else TextAlign.Justify,
                fontWeight = if (section.firstOrNull()?.isDigit() == true) FontWeight.Bold else FontWeight.Normal,
                modifier = Modifier.padding(bottom = 8.dp)
            )
        }
    }
}

@Preview(showSystemUi = true)
@Composable
fun PrivacyAndSecurityPreview() {
    CapstoneTheme {
        Surface(modifier = Modifier.fillMaxSize(), color = Color(0xFF002868)) {
            PrivacyAndSecurityBody()
        }
    }
}
