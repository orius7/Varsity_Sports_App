package com.example.capstone

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Language
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.capstone.ui.theme.CapstoneTheme
import androidx.core.net.toUri

/**
 * Main activity for the About Us screen.
 * Shows a description of the app and its team members.
 */
class AboutUsPage : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Let the UI draw under status and navigation bars
        enableEdgeToEdge()
        setContent {
            CapstoneTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Color(0xFF002868)
                ) {
                    AboutUsBody()
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AboutUsBody() {
    Column(modifier = Modifier.fillMaxSize()) {
        // Top app bar with centered title and back navigation
        TopAppBar(
            title = {
                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "About Us",
                        color = Color(0xFFFFCA39),
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            },
            navigationIcon = {
                // Back button finishes the activity
                val activity = LocalContext.current.findActivity()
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

        // Scrollable content area with padding around edges
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp)
                .padding(top = 16.dp)
                .padding(bottom = 40.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // App logo displayed at the top
            Image(
                painter = painterResource(id = R.drawable.ic_varsitylogo),
                contentDescription = "Varsity Logo",
                modifier = Modifier
                    .size(160.dp)
                    .padding(bottom = 16.dp)
            )

            // Box containing the main About Us description text
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.primary)
                    .padding(16.dp)
            ) {
                Text(
                    text = "At Varsity Media Foundation, our passion is celebrating the heart and hustle of student-athletes across the nation. We bring you real-time live broadcasts, highlights, interviews, and exclusive behind-the-scenes stories that capture the spirit of competition from high school to college. You're always just a tap away from the latest plays, inspiring journeys, and community moments that define Varsity Media. Join us as we honor dedication, celebrate emerging talent, and keep the excitement of the game alive wherever you are.",
                    color = Color.White,
                    fontSize = 14.sp,
                    textAlign = TextAlign.Center
                )
            }
            Spacer(modifier = Modifier.height(24.dp))

            // Section header for the team profiles
            Text(
                text = "Our Team",
                color = Color(0xFFFFCA39),
                fontSize = 16.sp,
                modifier = Modifier.align(Alignment.Start)
            )
            Spacer(modifier = Modifier.height(8.dp))

            // List of team profiles separated by dividers
            TeamMemberProfile(name = "Andrea Reyes-David", position = "Broadcast")
            DividerLine()
            TeamMemberProfile(name = "Brady Hanson", position = "Broadcast")
            DividerLine()
            TeamMemberProfile(name = "Brooke Bastedo", position = "Field Correspondent")
            DividerLine()
            TeamMemberProfile(name = "Colby Miltenberger", position = "Broadcast")
            DividerLine()
            TeamMemberProfile(name = "Conner Palluck", position = "Broadcast")
            DividerLine()
            TeamMemberProfile(name = "Daniel Cadena", position = "Reporter")
            DividerLine()
            TeamMemberProfile(name = "Deron Orr Jr", position = "Broadcast")
            DividerLine()
            TeamMemberProfile(name = "Diego Iniguez", position = "Broadcast")
            DividerLine()
            TeamMemberProfile(name = "Dylan Kane", position = "Broadcast")
            DividerLine()
            TeamMemberProfile(name = "Elizabeth Landen", position = "Field Correspondent")
            DividerLine()
            TeamMemberProfile(name = "Ethan Hall", position = "Director")
            DividerLine()
            TeamMemberProfile(name = "Evan Rodriguez", position = "Broadcast")
            DividerLine()
            TeamMemberProfile(name = "Henry Buchan", position = "Broadcast")
            DividerLine()
            TeamMemberProfile(name = "Isabella Casey", position = "Broadcast")
            DividerLine()
            TeamMemberProfile(name = "James Copeland", position = "Broadcast")
            DividerLine()
            TeamMemberProfile(name = "Jessica Brown", position = "Social Media")
            DividerLine()
            TeamMemberProfile(name = "Jimmy Furcini", position = "Broadcast")
            DividerLine()
            TeamMemberProfile(name = "John Alter", position = "Director")
            DividerLine()
            TeamMemberProfile(name = "Jordyn Rivera", position = "Broadcast")
            DividerLine()
            TeamMemberProfile(name = "Jorge Montiel Jr.", position = "Broadcast")
            DividerLine()
            TeamMemberProfile(name = "Katelynn Thun", position = "Broadcast")
            DividerLine()
            TeamMemberProfile(name = "Krissy Harrison", position = "Broadcast")
            DividerLine()
            TeamMemberProfile(name = "Kristyn House", position = "Broadcast")
            DividerLine()
            TeamMemberProfile(name = "LeRone Wright", position = "Broadcast")
            DividerLine()
            TeamMemberProfile(name = "Maia Perez", position = "Broadcast")
            DividerLine()
            TeamMemberProfile(name = "Marshall Brown", position = "Broadcast")
            DividerLine()
            TeamMemberProfile(name = "Matt Ross", position = "Broadcast")
            DividerLine()
            TeamMemberProfile(name = "Matthew Singer", position = "Broadcast")
            DividerLine()
            TeamMemberProfile(name = "McKenna Kellams", position = "Broadcast")
            DividerLine()
            TeamMemberProfile(name = "Niah Jackson", position = "Broadcast")
            DividerLine()
            TeamMemberProfile(name = "Olin Lau", position = "Broadcast")
            DividerLine()
            TeamMemberProfile(name = "Om Jariwala", position = "Digital Marketing")
            DividerLine()
            TeamMemberProfile(name = "Raymond Moreno", position = "Broadcast")
            DividerLine()
            TeamMemberProfile(name = "Savannah Judnich", position = "Social Media")
            DividerLine()
            TeamMemberProfile(name = "Sebastian Kupis", position = "Broadcast")
            DividerLine()
            TeamMemberProfile(name = "Tyler Wargo", position = "Broadcast")
            DividerLine()
            TeamMemberProfile(name = "Will Case", position = "Broadcast")

            Spacer(modifier = Modifier.height(24.dp))

            // Invitation to join as an intern with a link to our site
            Text(
                text = "Want to intern with Varsity Sports Show? Apply below!",
                color = Color(0xFFFFCA39),
                fontSize = 14.sp,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(16.dp))

            // Button that opens the Varsity Sports Show intern form in a browser
            val context = LocalContext.current
            Button(
                onClick = {
                    val intent = Intent(Intent.ACTION_VIEW, "https://forms.gle/JnvHUPAWuRoaGKUd6".toUri())
                    context.startActivity(intent)
                },
                modifier = Modifier.width(160.dp),
                colors = ButtonDefaults.buttonColors(MaterialTheme.colorScheme.primary)
            ) {
                Icon(
                    imageVector = Icons.Rounded.Language,
                    contentDescription = "Website",
                    tint = Color.White,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Apply",
                    color = Color.White,
                    fontSize = 16.sp
                )
            }
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

/**
 * Displays a single team member with an icon, name, and position.
 */
@Composable
fun TeamMemberProfile(name: String, position: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Placeholder avatar icon
        Box(
            modifier = Modifier
                .size(48.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(Color.White),
            contentAlignment = Alignment.Center
        ) {
            Text(text = "👤", fontSize = 20.sp)
        }
        Spacer(modifier = Modifier.width(16.dp))
        Column {
            Text(
                text = "Name: $name",
                color = Color.White,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Position: $position",
                color = Color.White,
                fontSize = 14.sp
            )
        }
    }
}

/**
 * Draws a simple horizontal divider between items.
 */
@Composable
fun DividerLine() {
    HorizontalDivider(
        modifier = Modifier.padding(vertical = 4.dp),
        thickness = 1.dp,
        color = Color.White.copy(alpha = 0.5f)
    )
}

/**
 * Preview of the About Us screen in Android Studio.
 */
@Preview(showSystemUi = true)
@Composable
fun AboutUsPreview() {
    CapstoneTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = Color(0xFF002868)
        ) {
            AboutUsBody()
        }
    }
}
