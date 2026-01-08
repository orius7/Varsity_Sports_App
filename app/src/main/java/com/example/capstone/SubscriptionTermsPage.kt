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

// Activity for the Subscription Terms page.
class SubscriptionTermsPage : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Enable edge-to-edge mode.
        enableEdgeToEdge()
        setContent {
            CapstoneTheme {
                // Full-screen container with a navy background.
                Surface(modifier = Modifier.fillMaxSize(), color = Color(0xFF002868)) {
                    SubscriptionTermsBody()
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SubscriptionTermsBody() {
    Column(modifier = Modifier.fillMaxSize()) {
        // Top app bar with title and back button.
        TopAppBar(
            title = {
                Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                    Text(
                        text = "Subscription Terms",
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
            actions = {
                Spacer(modifier = Modifier.size(48.dp))
            },
            colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFF002868))
        )
        // Scrollable area for the subscription terms.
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
            // Display the detailed subscription terms.
            SubscriptionTermsText()
        }
    }
}

@Composable
fun SubscriptionTermsText() {
    val terms = listOf(
        "Thank you for choosing the Varsity Sports app. By subscribing, you agree to the following terms:",
        "1. Subscription and Billing",
        "   • Recurring Charges: Your subscription grants you access to premium content and features, billed automatically on a monthly or annual basis according to your chosen plan.",
        "   • Payment Method: You authorize the app’s payment provider to charge your designated payment method for the subscription fees.",
        "2. Free Trial (If Applicable)",
        "   • Trial Period: Some subscriptions may offer a free trial. At the end of the trial, your subscription will automatically convert to a paid plan unless you cancel before the trial expires.",
        "   • Conversion Notice: You will be notified before your free trial converts into a paid subscription.",
        "3. Auto-Renewal and Cancellation",
        "   • Auto-Renewal: Subscriptions automatically renew at the end of each billing period.",
        "   • Cancellation: To cancel your subscription, follow the cancellation instructions within the app or via your account settings in the app store. Cancellation requests must be made at least 24 hours prior to the end of the current billing period to avoid the next charge.",
        "   • No Retroactive Refunds: Cancellation will prevent future charges but will not refund fees already incurred during the current period.",
        "4. Changes to Subscription Fees and Terms",
        "   • Modifications: We reserve the right to adjust subscription fees or modify these terms. If any changes occur, we will notify you via email or through the app, and continued use of the service will indicate your acceptance of the new terms.",
        "5. Refund Policy",
        "   • Non-Refundable Fees: Subscription fees are non-refundable except as required by law or as provided herein. If you experience issues with your subscription, please contact our support team for assistance.",
        "6. Limitation of Liability",
        "   • Service Availability: While we strive to deliver a seamless experience, the Varsity Sports app is provided “as-is” and we are not liable for interruptions, technical issues, or any errors that might affect your subscription experience.",
        "7. Contact Information",
        "   • Support: For any questions, concerns, or assistance with your subscription, please reach out to our support team at info@varsitysportsshow.com.",
        "By subscribing to our service, you acknowledge that you have read, understood, and agreed to these Subscription Terms.",
        "Please review these terms periodically, as they may be updated from time to time."
    )
    Column {
        for (term in terms) {
            Text(
                text = term,
                color = Color.White,
                fontSize = 14.sp,
                textAlign = TextAlign.Start,
                fontWeight = if (term.firstOrNull()?.isDigit() == true) FontWeight.Bold else FontWeight.Normal,
                modifier = Modifier.padding(bottom = 8.dp)
            )
        }
    }
}

@Preview(showSystemUi = true)
@Composable
fun SubscriptionTermsPreview() {
    CapstoneTheme {
        Surface(modifier = Modifier.fillMaxSize(), color = Color(0xFF002868)) {
            SubscriptionTermsBody()
        }
    }
}
