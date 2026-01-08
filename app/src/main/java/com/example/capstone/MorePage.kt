package com.example.capstone

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ChevronRight
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.capstone.ui.theme.CapstoneTheme

/**
 * Hosts the “More” screen where users can adjust settings or view app info.
 */
class MorePage : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Allow content to draw edge-to-edge
        enableEdgeToEdge()
        setContent {
            CapstoneTheme {
                // Full‑screen navy background
                Surface(modifier = Modifier.fillMaxSize(), color = Color(0xFF002868)) {
                    Column(modifier = Modifier.fillMaxSize()) {
                        // Main scrollable body
                        Box(modifier = Modifier
                            .weight(1f)
                            .fillMaxWidth()
                        ) {
                            MorePageBody()
                        }
                        // Bottom nav with More selected
                        BottomNavigationBar(selectedItem = "More")
                    }
                }
            }
        }
    }
}

@Composable
fun MorePageBody() {
    val context = LocalContext.current

    // Scrollable column for list items
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        // Top header row with title and profile button
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 48.dp, bottom = 16.dp),
            contentAlignment = Alignment.CenterStart
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Varsity Sports Show",
                    color = Color(0xFFFFCA39),
                    fontSize = 24.sp,
                    modifier = Modifier
                        .weight(1f)
                        .padding(start = 32.dp)
                )
                IconButton(
                    onClick = {
                        val intent = Intent(context, ProfilePageActivity::class.java)
                        context.startActivity(intent)
                    },
                    modifier = Modifier.padding(end = 8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Person,
                        contentDescription = "Go to Profile",
                        tint = Color(0xFFFFCA39),
                        modifier = Modifier.padding(end = 16.dp)
                    )
                }
            }
        }

        // Each MoreListItem launches its feature
        MoreListItem("Notification Settings") {
            // Open Android’s notification settings for this app
            val intent = Intent(android.provider.Settings.ACTION_APP_NOTIFICATION_SETTINGS).apply {
                putExtra(android.provider.Settings.EXTRA_APP_PACKAGE, context.packageName)
            }
            context.startActivity(intent)
        }

        MoreListItem("Manage Subscription") {
            // Open our website in the browser
            val openURL = Intent(Intent.ACTION_VIEW, Uri.parse("https://salmon-glacier-08dca301e.6.azurestaticapps.net/"))
            context.startActivity(openURL)
        }

        MoreListItem("Privacy & Security") {
            context.startActivity(Intent(context, PrivacyAndSecurityPage::class.java))
        }

        MoreListItem("Subscription Terms") {
            context.startActivity(Intent(context, SubscriptionTermsPage::class.java))
        }

        MoreListItem("Terms Of Service") {
            context.startActivity(Intent(context, TermsOfServicePage::class.java))
        }

        MoreListItem("About Us") {
            context.startActivity(Intent(context, AboutUsPage::class.java))
        }
    }
}

/**
 * A single clickable row with a title and chevron for the More screen.
 *
 * @param title The label shown on this line.
 * @param onClick Called when tapped.
 */
@Composable
fun MoreListItem(title: String, onClick: () -> Unit = {}) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = title,
                color = Color.White,
                style = MaterialTheme.typography.bodyLarge,
                modifier = Modifier.weight(1f)
            )
            Icon(
                imageVector = Icons.Rounded.ChevronRight,
                contentDescription = null,
                tint = Color(0xFFFFCA39)
            )
        }
        HorizontalDivider(
            thickness = 1.dp,
            color = Color(0xFFFFCA39).copy(alpha = 0.2f)
        )
    }
}

@Preview(showSystemUi = true, showBackground = false)
@Composable
fun MorePagePreview() {
    // Preview layout for the More screen
    CapstoneTheme {
        Surface(modifier = Modifier.fillMaxSize(), color = Color(0xFF002868)) {
            Column(modifier = Modifier.fillMaxSize()) {
                Box(modifier = Modifier.weight(1f).fillMaxWidth()) {
                    MorePageBody()
                }
                BottomNavigationBar(selectedItem = "More")
            }
        }
    }
}