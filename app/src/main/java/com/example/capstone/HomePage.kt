package com.example.capstone

import android.app.Activity
import android.content.Context
import android.content.ContextWrapper
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Archive
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.LiveTv
import androidx.compose.material.icons.rounded.MoreVert
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Sports
import androidx.compose.material.icons.rounded.SportsBaseball
import androidx.compose.material.icons.rounded.SportsBasketball
import androidx.compose.material.icons.rounded.SportsFootball
import androidx.compose.material.icons.rounded.SportsHockey
import androidx.compose.material.icons.rounded.SportsRugby
import androidx.compose.material.icons.rounded.SportsSoccer
import androidx.compose.material.icons.rounded.SportsTennis
import androidx.compose.material.icons.rounded.SportsVolleyball
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.net.toUri
import com.example.capstone.models.LiveStreamResponse
import com.example.capstone.ui.theme.CapstoneTheme
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone


// Extension function to retrieve the current Activity from a Context.
fun Context.findActivity(): Activity? = when (this) {
    is Activity -> this
    is ContextWrapper -> baseContext.findActivity()
    else -> null
}

// Main activity for the Home page.
class HomePage : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Enable edge-to-edge display.
        enableEdgeToEdge()
        setContent {
            CapstoneTheme {
                // Full-screen container with a navy background.
                Surface(modifier = Modifier.fillMaxSize(), color = Color(0xFF002868)) {
                    Column(modifier = Modifier.fillMaxSize()) {
                        // Main content area.
                        Box(modifier = Modifier.weight(1f).fillMaxWidth()) {
                            HomePageBody()
                        }
                        // Bottom navigation bar with "Home" selected.
                        BottomNavigationBar(selectedItem = "Home")
                    }
                }
            }
        }
    }
}

// Builds the main content of the Home page.
@Composable
fun HomePageBody() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        // Header with title, profile button.
        Header()
        //Section with sports selection.
        SportsSelectionNavigationBar()
        // Section with live match cards.
        LiveMatchesSection()
        // Section with the latest scores.
        LatestScoresSection()
        // Section for Varsity Live content.
        VarsityLiveSection()
    }
}

// Header section with the app title and profile button.
@Composable
fun Header(
    modifier: Modifier = Modifier
) {
    // top section with app title on the left and profile button on the right
    Box(
        modifier = modifier
            .fillMaxWidth()
            .padding(top = 48.dp, bottom = 16.dp),
        contentAlignment = Alignment.CenterStart
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // app title styling and positioning
            Text(
                text = "Varsity Sports Show",
                color = Color(0xFFFFCA39),
                fontSize = 24.sp,
                modifier = Modifier
                    .weight(1f)
                    .padding(start = 32.dp)
            )
            val context = LocalContext.current
            // profile icon opens the ProfilePage when tapped
            IconButton(
                onClick = {
                    val intent = Intent(context, ProfilePageActivity::class.java)
                    context.startActivity(intent)
                },
                modifier = Modifier.padding(end = 24.dp)
            ) {
                Icon(
                    imageVector = Icons.Rounded.Person,
                    contentDescription = "Profile",
                    tint = Color(0xFFFFCA39),
                    modifier = Modifier
                        .shadow(48.dp, shape = MaterialTheme.shapes.medium)
                )
            }
        }
    }
}

//  Composable for displaying section with sports selection
@Composable
fun SportsSelectionNavigationBar(
    modifier: Modifier = Modifier
) {
    val sports = listOf(
        "Football" to 0,
        "Basketball" to 1,
        "Baseball" to 2,
        "Softball" to 3,
        "Lacrosse" to 4,
        "Rugby" to 5,
        "Soccer" to 6,
        "Tennis" to 7,
        "Volleyball" to 8,
        "Hockey" to 9
    )

    Row(
        modifier = modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState())
            .padding(horizontal = 7.dp),
        horizontalArrangement = Arrangement.Center
    ) {
        sports.forEach { (name, eventType) ->
            SportsSelection(name, eventType)
        }
    }
}

@Composable
fun SportsSelection(sportName: String, eventType: Int) {
    val softballIcon: ImageVector = ImageVector.vectorResource(id = R.drawable.softball_icon_svg)
    val lacrosseIcon: ImageVector = ImageVector.vectorResource(id = R.drawable.lacrosse_icon_svg)

    val context = LocalContext.current
    val sportIcon = when (sportName) {
        "Football" -> Icons.Rounded.SportsFootball
        "Basketball" -> Icons.Rounded.SportsBasketball
        "Baseball" -> Icons.Rounded.SportsBaseball
        "Softball" -> softballIcon
        "Lacrosse" -> lacrosseIcon
        "Rugby" -> Icons.Rounded.SportsRugby
        "Soccer" -> Icons.Rounded.SportsSoccer
        "Tennis" -> Icons.Rounded.SportsTennis
        "Volleyball" -> Icons.Rounded.SportsVolleyball
        "Hockey" -> Icons.Rounded.SportsHockey
        else -> Icons.Rounded.Sports
    }

    Button(
        onClick = {
            val intent = Intent(context, GamesPage::class.java).apply {
                putExtra("eventType", eventType)
            }
            context.startActivity(intent)
        },
        colors = ButtonDefaults.buttonColors(containerColor = Color.White),
        modifier = Modifier
            .shadow(elevation = 4.dp, shape = MaterialTheme.shapes.medium)
            .padding(4.dp)
            .height(40.dp)
    ) {
        Icon(
            imageVector = sportIcon,
            contentDescription = sportName,
            tint = Color.Black,
            modifier = Modifier.fillMaxHeight().aspectRatio(1f)
        )
    }
}

// Section displaying live match cards.
@Composable
fun LiveMatchesSection() {
    val coroutineScope = rememberCoroutineScope()
    var liveStreams by remember { mutableStateOf<List<LiveStreamResponse>>(emptyList()) }

    LaunchedEffect(Unit) {
        coroutineScope.launch {
            try {
                val response = RetrofitClient.api.getAllLiveStreams()
                if (response.isSuccessful) {
                    val filtered = response.body()
                        ?.filter { it.streamStatus == 2 && !it.homeTeam.isNullOrBlank() && !it.awayTeam.isNullOrBlank() }
                        ?.take(1)
                    liveStreams = filtered ?: emptyList()
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    Column(modifier = Modifier.padding(top = 16.dp)) {
        Text(
            text = "Featured Live Games",
            color = Color(0xFFFFCA39),
            fontSize = 14.sp,
            modifier = Modifier.padding(start = 16.dp, bottom = 8.dp)
        )

        if (liveStreams.isEmpty()) {
            Text(
                text = "Currently no live streams available",
                color = Color.White,
                fontSize = 14.sp,
                modifier = Modifier.padding(start = 16.dp)
            )
        } else {
            Row(
                modifier = Modifier
                    .horizontalScroll(rememberScrollState())
                    .padding(horizontal = 8.dp)
            ) {
                liveStreams.forEach { stream ->
                    val matchTitle = "${stream.homeTeam} VS ${stream.awayTeam}"
                    //IMAGE: should be updated when game is POSTED, only using placeholder right now
                    LiveMatchCard(matchTitle = matchTitle, id = stream.id, thumbnailRes = R.drawable.ic_homepage_gamethumbnail)
                }
            }
        }
    }
}

@Composable
fun LiveMatchCard(matchTitle: String, id: String, thumbnailRes: Int) {
    val context = LocalContext.current
    Column(modifier = Modifier.padding(end = 8.dp)) {
        Button(
            onClick = {
                val intent = Intent(context, LivePage::class.java).apply {
                    putExtra("id", id)
                }
                context.startActivity(intent)
            },
            modifier = Modifier
                .shadow(elevation = 4.dp, shape = MaterialTheme.shapes.medium)
                .width(220.dp)
                .height(120.dp),
            shape = MaterialTheme.shapes.medium,
            colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent)
        ) {
            Box(modifier = Modifier.fillMaxSize()) {
                Image(
                    painter = painterResource(id = thumbnailRes),
                    contentDescription = "Thumbnail",
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(top = 4.dp),
                    contentScale = ContentScale.Crop
                )
                Icon(
                    imageVector = Icons.Rounded.PlayArrow,
                    contentDescription = "Play",
                    tint = Color.Red,
                    modifier = Modifier
                        .align(Alignment.Center)
                        .size(24.dp)
                )
            }
        }
        Text(
            text = matchTitle,
            style = MaterialTheme.typography.titleMedium,
            color = Color.White,
            fontSize = 14.sp,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier
                .width(220.dp)
                .padding(top = 4.dp)
                .align(Alignment.CenterHorizontally),
            textAlign = TextAlign.Center
        )
    }
}

fun parseDate(isoString: String): Date? {
    return try {
        SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.US).apply {
            timeZone = TimeZone.getTimeZone("UTC")
        }.parse(isoString)
    } catch (e: Exception) {
        null
    }
}

// Section for displaying the latest scores.
@Composable
fun LatestScoresSection() {
    val coroutineScope = rememberCoroutineScope()
    var liveStreams by remember { mutableStateOf<List<LiveStreamResponse>>(emptyList()) }
    val context = LocalContext.current

    LaunchedEffect(Unit) {
        coroutineScope.launch {
            try {
                val response = RetrofitClient.api.getAllLiveStreams()
                if (response.isSuccessful) {
                    val sorted = response.body()?.let { streams ->
                        streams.sortedByDescending { it.eventDate }.take(10)
                    }
                    liveStreams = sorted ?: emptyList()
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    Column(modifier = Modifier.padding(top = 16.dp)) {
        Text(
            text = "Latest Scores",
            color = Color(0xFFFFCA39),
            fontSize = 14.sp,
            modifier = Modifier.padding(start = 16.dp, bottom = 8.dp)
        )
        Row(
            modifier = Modifier
                .horizontalScroll(rememberScrollState())
                .padding(horizontal = 8.dp)
        ) {
            liveStreams.forEach { stream ->
                val date = parseDate(stream.eventDate)
                val formattedDate = date?.let {
                    SimpleDateFormat("MMM dd", Locale.US).format(it)
                } ?: "Unknown"
                ScoreboardCard(
                    date = formattedDate,
                    team1Name = stream.homeTeam,
                    team1Score = stream.homeScore.toString(),
                    team2Name = stream.awayTeam,
                    team2Score = stream.awayScore.toString(),
                    eventType = stream.eventType,
                    onClick = {
                        val intent = Intent(context, LivePage::class.java).apply {
                            putExtra("id", stream.id)
                        }
                        context.startActivity(intent)
                    }
                )
            }
        }
    }
}

@Composable
fun ScoreboardCard(
    date: String,
    team1Name: String,
    team1Score: String,
    team2Name: String,
    team2Score: String,
    eventType: Int,
    onClick: () -> Unit // New parameter
) {
    Column(
        modifier = Modifier
            .width(180.dp)
            .clickable(onClick = onClick) // Entire card is clickable
    ) {
        Card(
            modifier = Modifier
                .shadow(elevation = 4.dp, shape = MaterialTheme.shapes.medium)
                .padding(end = 8.dp)
                .height(120.dp),
            shape = MaterialTheme.shapes.medium,
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primary)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 8.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = team1Name,
                        color = Color.White,
                        fontSize = 14.sp,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f),
                        textAlign = TextAlign.End
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "vs",
                        color = Color.White,
                        fontSize = 12.sp
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = team2Name,
                        color = Color.White,
                        fontSize = 14.sp,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f),
                        textAlign = TextAlign.Start
                    )
                }

                Spacer(modifier = Modifier.height(4.dp))

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = team1Score,
                        color = Color.White,
                        fontSize = 18.sp,
                        modifier = Modifier.weight(1f),
                        textAlign = TextAlign.End
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(text = ":", color = Color.White, fontSize = 14.sp)
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = team2Score,
                        color = Color.White,
                        fontSize = 18.sp,
                        modifier = Modifier.weight(1f),
                        textAlign = TextAlign.Start
                    )
                }

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = date,
                    color = Color.White,
                    fontSize = 12.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center
                )
            }
        }

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = when (eventType) {
                0 -> "Football"
                1 -> "Basketball"
                2 -> "Baseball"
                3 -> "Softball"
                4 -> "Lacrosse"
                5 -> "Rugby"
                6 -> "Soccer"
                7 -> "Tennis"
                8 -> "Volleyball"
                9 -> "Hockey"
                else -> "Other"
            },
            color = Color.White,
            fontSize = 14.sp,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth().padding(horizontal = 4.dp)
        )
    }
}

// Section for Varsity Live content and sponsors.
@Composable
fun VarsityLiveSection() {
    val context = LocalContext.current
    Column(modifier = Modifier.padding(16.dp)) {
        Spacer(modifier = Modifier.height(16.dp))
        // Sponsors & Media Partners section.
        Text(
            text = "Our Sponsors & Media Partners",
            color = Color(0xFFFFCA39),
            fontSize = 14.sp,
            modifier = Modifier.padding(bottom = 8.dp, start = 16.dp)
        )
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(id = R.drawable.ic_sponsorbanner),
                contentDescription = "Sponsor Banner",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
                    .clickable {
                        context.startActivity(
                            Intent(
                                Intent.ACTION_VIEW,
                                Uri.parse("https://salmon-glacier-08dca301e.6.azurestaticapps.net/")
                            )
                        )
                    },
                contentScale = ContentScale.Crop
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Turn Your Passion Into Partnerships—Contact Us Today!",
                color = Color.White,
                fontSize = 14.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth().clickable {
                    val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://salmon-glacier-08dca301e.6.azurestaticapps.net/"))
                    context.startActivity(intent)
                }
            )
        }
        Spacer(modifier = Modifier.height(24.dp))


        Text(
            text = "Watch Pre/Post game interviews on our socials!",
            color = Color(0xFFFFCA39),
            fontSize = 14.sp,
            modifier = Modifier.padding(bottom = 8.dp, start = 16.dp)
        )
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp)
                .padding(top = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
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
        }
        Spacer(modifier = Modifier.height(24.dp))
    }
}

// Bottom navigation bar for the Home page.
@Composable
fun BottomNavigationBar(selectedItem: String) {
    val context = LocalContext.current
    NavigationBar(
        containerColor = Color(0xFF001B47),
        modifier = Modifier.fillMaxWidth().height(120.dp)
    ) {
        NavigationBarItem(
            selected = selectedItem == "Home",
            onClick = { context.startActivity(Intent(context, HomePage::class.java)) },
            icon = {
                Icon(imageVector = Icons.Rounded.Home, contentDescription = "Home", tint = Color(0xFFFFCA39))
            },
            label = { Text("Home", color = Color(0xFFFFCA39)) }
        )
        NavigationBarItem(
            selected = selectedItem == "Games",
            onClick = { context.startActivity(Intent(context, GamesPage::class.java)) },
            icon = {
                Icon(imageVector = Icons.Rounded.LiveTv, contentDescription = "Games", tint = Color(0xFFFFCA39))
            },
            label = { Text("Games", color = Color(0xFFFFCA39)) }
        )
        NavigationBarItem(
            selected = selectedItem == "Archive",
            onClick = { context.startActivity(Intent(context, ArchivePage::class.java)) },
            icon = {
                Icon(imageVector = Icons.Rounded.Archive, contentDescription = "Archive", tint = Color(0xFFFFCA39))
            },
            label = { Text("Archive", color = Color(0xFFFFCA39)) }
        )
        NavigationBarItem(
            selected = selectedItem == "More",
            onClick = { context.startActivity(Intent(context, MorePage::class.java)) },
            icon = {
                Icon(imageVector = Icons.Rounded.MoreVert, contentDescription = "More", tint = Color(0xFFFFCA39))
            },
            label = { Text("More", color = Color(0xFFFFCA39)) }
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun HomePagePreview() {
    CapstoneTheme {
        Surface(modifier = Modifier.fillMaxSize(), color = Color(0xFF002868)) {
            Column(modifier = Modifier.fillMaxSize()) {
                Box(modifier = Modifier.weight(1f).fillMaxWidth()) {
                    HomePageBody()
                }
                BottomNavigationBar(selectedItem = "Home")
            }
        }
    }
}