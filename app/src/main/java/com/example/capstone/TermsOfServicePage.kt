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

// Activity for the Terms of Service page.
class TermsOfServicePage : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Enable full-screen edge-to-edge display.
        enableEdgeToEdge()
        setContent {
            CapstoneTheme {
                // Full-screen container with a navy background.
                Surface(modifier = Modifier.fillMaxSize(), color = Color(0xFF002868)) {
                    // Build the Terms of Service screen.
                    TermsOfServiceBody()
                }
            }
        }
    }
}

// Composable that builds the Terms of Service UI.
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TermsOfServiceBody() {
    Column(modifier = Modifier.fillMaxSize()) {
        // Top app bar with centered title and back button.
        TopAppBar(
            title = {
                Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                    Text(
                        text = "Terms of Service",
                        color = Color(0xFFFFCA39),
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            },
            navigationIcon = {
                // Retrieve the current activity and finish on back press.
                val activity = LocalActivity.current
                IconButton(onClick = { activity?.finish() }) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                        contentDescription = "Back",
                        tint = Color.White
                    )
                }
            },
            actions = {
                // Spacer to ensure proper title alignment.
                Spacer(modifier = Modifier.size(48.dp))
            },
            colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFF002868))
        )
        // Scrollable content area for the terms.
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp)
                .padding(top = 16.dp)
                .padding(bottom = 40.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.Start
        ) {
            // Display the last updated date.
            Text(
                text = "Last updated on Feb 20, 2025",
                color = Color(0xFFFFCA39),
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                modifier = Modifier.padding(bottom = 12.dp)
            )
            // Display the detailed terms text.
            TermsOfServiceText()
        }
    }
}

@Composable
fun TermsOfServiceText() {
    // List of terms and conditions.
    val terms = listOf(
        "By accessing or using our App, you agree to be bound by these Terms of Service (“Terms”). If you do not agree with these Terms, please do not use our App.",
        "1. Acceptance of Terms",
        "   • By downloading, installing, or using the App, you acknowledge that you have read, understood, and agree to these Terms and our Privacy and Security Policy. If you disagree with any part of these Terms, please discontinue use immediately.",
        "2. Modifications to Terms",
        "   • We reserve the right to modify, update, or change these Terms at any time without prior notice. Your continued use of the App after such changes constitutes your acceptance of the new Terms. We encourage you to review the Terms periodically.",
        "3. Use of the App",
        "   • The App is provided for your personal, non-commercial use only. You agree to use the App in compliance with all applicable laws and regulations. You are responsible for maintaining the confidentiality of your account credentials and for all activities that occur under your account.",
        "4. Content and Intellectual Property",
        "   • All content provided on the App—including text, graphics, logos, images, and other materials—is the property of Varsity Sports or its content partners and is protected by applicable intellectual property laws. You agree not to reproduce, distribute, or create derivative works based on any content from the App without our express written consent.",
        "5. Subscription and Payment",
        "   • Certain features of the App may require a subscription. By subscribing, you agree to the terms outlined in our Subscription Terms. Subscription fees are billed on a recurring basis, and all fees are non-refundable, except where required by law or as otherwise stated.",
        "6. User-Generated Content",
        "   • If you contribute content (such as comments, reviews, or posts) to the App, you retain ownership of your content. However, by posting, you grant Varsity Sports a non-exclusive, royalty-free, worldwide license to use, display, reproduce, and distribute your content in connection with the App. You are solely responsible for the content you submit.",
        "7. Disclaimers and Limitation of Liability",
        "   • The App is provided on an “as-is” and “as available” basis. Varsity Sports makes no warranties, expressed or implied, regarding the App’s performance, reliability, or suitability for your needs. In no event shall Varsity Sports be liable for any indirect, incidental, special, or consequential damages arising out of or related to your use of the App.",
        "8. Indemnification",
        "   • You agree to indemnify, defend, and hold harmless Varsity Sports, its affiliates, and its employees from any claims, losses, liabilities, or expenses (including legal fees) arising from your use of the App or your violation of these Terms.",
        "9. Termination",
        "   • We reserve the right to suspend or terminate your access to the App at our sole discretion, without notice, for any conduct that we determine to be in violation of these Terms or detrimental to other users or the operation of the App.",
        "10. Governing Law and Dispute Resolution",
        "   • These Terms shall be governed by and construed in accordance with the laws of [Your Jurisdiction]. Any disputes arising out of these Terms or your use of the App shall be resolved through binding arbitration or in the courts of [Your Jurisdiction], as applicable.",
        "11. Contact Information",
        "   • If you have any questions or concerns regarding these Terms, please contact us at info@varsitysportsshow.com.",
        "By using the Varsity Sports Android App, you acknowledge that you have read, understood, and agree to these Terms of Service."
    )
    // Display each term in the list.
    Column {
        for (section in terms) {
            Text(
                text = section,
                color = Color.White,
                fontSize = 14.sp,
                textAlign = TextAlign.Start,
                fontWeight = if (section.firstOrNull()?.isDigit() == true) FontWeight.Bold else FontWeight.Normal,
                modifier = Modifier.padding(bottom = 8.dp)
            )
        }
    }
}

@Preview(showSystemUi = true)
@Composable
fun TermsOfServicePreview() {
    CapstoneTheme {
        Surface(modifier = Modifier.fillMaxSize(), color = Color(0xFF002868)) {
            TermsOfServiceBody()
        }
    }
}
