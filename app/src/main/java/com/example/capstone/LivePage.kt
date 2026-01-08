package com.example.capstone

import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.lifecycle.lifecycleScope
import androidx.media3.common.MediaItem
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.ui.PlayerView
import com.example.capstone.models.LiveStreamResponse
import com.example.capstone.ui.theme.CapstoneTheme
import kotlinx.coroutines.launch

// Activity that shows the details and player for a selected live stream
class LivePage : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge() // let content extend under system bars for a full-screen feel

        // retrieve the stream ID passed from the previous screen
        val livestreamId = intent.getStringExtra("id")

        if (livestreamId != null) {
            // fetch stream info in a background coroutine
            lifecycleScope.launch {
                try {
                    val response = RetrofitClient.api.getLiveStreamDetails(livestreamId)
                    val livestream = response.body()

                    if (livestream != null) {
                        // if we got valid data, show the live stream UI
                        setContent {
                            CapstoneTheme {
                                LivePageBody(livestream)
                            }
                        }
                    } else {
                        // no data found for this ID, show an error message
                        setContent {
                            CapstoneTheme {
                                ErrorUI("No livestream found.")
                            }
                        }
                    }
                } catch (e: Exception) {
                    e.printStackTrace()
                    // in case of network or parsing error, inform the user
                    setContent {
                        CapstoneTheme {
                            ErrorUI("Failed to load livestream.")
                        }
                    }
                }
            }
        } else {
            // if no ID was provided, show an error state immediately
            setContent {
                CapstoneTheme {
                    ErrorUI("No livestream ID provided.")
                }
            }
        }
    }
}

@SuppressLint("ContextCastToActivity")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LivePageBody(livestream: LiveStreamResponse) {
    val context = LocalContext.current // to show toasts and start activities

    // overall background and layout container
    Surface(modifier = Modifier.fillMaxSize(), color = Color(0xFF002868)) {
        Column(modifier = Modifier.fillMaxSize()) {
            Box(modifier = Modifier.weight(1f).fillMaxWidth()) {
                Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
                    // top app bar with a centered title and a back button
                    TopAppBar(
                        title = {
                            Box(
                                Modifier.fillMaxWidth(),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "Live",
                                    color = Color(0xFFFFCA39),
                                    fontSize = 24.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        },
                        navigationIcon = {
                            val activity = LocalContext.current as? ComponentActivity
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

                    Spacer(modifier = Modifier.height(16.dp))

                    // show the video player for the live stream URL
                    //http://20.3.254.14:8080/hls/FBF7E695-FEF4-4E31-835B-944FCFCED63C.m3u8 for testing purposes
                    LiveVideoFeed(hlsUrl = livestream.hlsUrl)

                    Spacer(modifier = Modifier.height(16.dp))

                    // display the current status of the stream (e.g., Live or Ended)
                    Box(
                        modifier = Modifier.fillMaxWidth(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = when (livestream.streamStatus) {
                                0 -> "Stream Hasn't Started"
                                1 -> "Stream Starting"
                                2 -> "Live"
                                3 -> "Stream Ended"
                                else -> "Unknown"
                            },
                            color = Color.Red
                        )
                    }

                    // convert the raw event date into a friendlier format
                    val formatted = formatDateString(livestream.eventDate)

                    // show the teams, scores, and basic game info
                    ScoreboardSection(
                        team1Name = livestream.homeTeam,
                        team2Name = livestream.awayTeam,
                        team1Score = livestream.homeScore.toString(),
                        team2Score = livestream.awayScore.toString(),
                        // Needs Updates!
                        startTime = formatted,
                        location = "N/A",
                        gameDetails = when (livestream.eventType) {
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
                        }
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    // header for extra broadcast options
                    Text(
                        text = "Game Broadcasts",
                        color = Color(0xFFFFCA39),
                        fontSize = 14.sp,
                        modifier = Modifier.padding(start = 32.dp, top = 16.dp, bottom = 8.dp)
                    )

                    // button to launch the first radio stream in a browser
                    RadioButton(
                        label = "Listen to our live365 Radio",
                        url = "https://live365.com/station/Varsity-Radio-a09522"
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    // button to launch the second radio stream
                    RadioButton(
                        label = "Listen to 1060 Saturday Morning Radio",
                        url = "https://live.kdus1060.com/listen/"
                    )

                    Spacer(modifier = Modifier.height(40.dp))

                    // archive button saves this game's ID so it shows up in the archive list
                    Box(
                        modifier = Modifier.fillMaxWidth(),
                        contentAlignment = Alignment.Center
                    ) {
                        Button(
                            onClick = {
                                val prefs = context.getSharedPreferences(
                                    "archived_games",
                                    Context.MODE_PRIVATE
                                )
                                val set = prefs.getStringSet("archived_ids", mutableSetOf())!!
                                    .toMutableSet()
                                set.add(livestream.id)
                                prefs.edit().putStringSet("archived_ids", set).apply()
                                Toast.makeText(context, "Game added to archive", Toast.LENGTH_SHORT)
                                    .show()
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFCA39))
                        ) {
                            Text(text = "Archive Game", color = Color.Black)
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))
                }
            }
        }
    }
}

// composable that sets up ExoPlayer for HLS streaming
@Composable
fun LiveVideoFeed(hlsUrl: String) {
    val context = LocalContext.current
    val exoPlayer = remember { ExoPlayer.Builder(context).build() }

    LaunchedEffect(hlsUrl) {
        // prepare and start playing the stream when the URL changes
        //http://20.3.254.14:8080/hls/FBF7E695-FEF4-4E31-835B-944FCFCED63C.m3u8 : sample id from nilay
        exoPlayer.setMediaItem(MediaItem.fromUri(hlsUrl))
        exoPlayer.prepare()
        exoPlayer.playWhenReady = true
    }

    DisposableEffect(exoPlayer) {
        // clean up the player when this composable leaves the composition
        onDispose { exoPlayer.release() }
    }

    // container for the Android PlayerView
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(200.dp)
    ) {
        AndroidView(factory = {
            PlayerView(it).apply {
                player = exoPlayer
                useController = true
            }
        })
    }
}

// composable showing the scores and game details in a styled card
@Composable
fun ScoreboardSection(
    team1Name: String,
    team2Name: String,
    team1Score: String,
    team2Score: String,
    startTime: String,
    location: String,
    gameDetails: String
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = "Scoreboard",
            color = Color(0xFFFFCA39),
            fontSize = 14.sp,
            modifier = Modifier.padding(start = 32.dp, top = 16.dp, bottom = 8.dp)
        )
        Box(
            modifier = Modifier
                .padding(horizontal = 24.dp)
                .fillMaxWidth()
                .clip(RoundedCornerShape(12.dp))
                .background(MaterialTheme.colorScheme.primary)
                .padding(16.dp)
        ) {
            Column {
                Row(
                    Modifier
                        .fillMaxWidth()
                        .height(IntrinsicSize.Min),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    ScoreBox(team1Name, team1Score)
                    Box(
                        Modifier
                            .width(1.dp)
                            .fillMaxHeight()
                            .background(Color.White)
                    )
                    ScoreBox(team2Name, team2Score)
                }
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "Start Time: $startTime\nLocation: $location\nGame Details: $gameDetails",
                    color = Color.White,
                    fontSize = 14.sp
                )
            }
        }
    }
}

// small reusable box showing a team's name and its current score
@Composable
fun ScoreBox(teamName: String, score: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(text = teamName, color = Color.White, fontSize = 14.sp)
        Spacer(modifier = Modifier.height(4.dp))
        Box(
            modifier = Modifier
                .size(60.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(Color.White),
            contentAlignment = Alignment.Center
        ) {
            Text(text = score, color = Color.Black, fontSize = 24.sp, fontWeight = FontWeight.Bold)
        }
    }
}

// button that opens a given URL in the device's web browser
@Composable
fun RadioButton(label: String, url: String) {
    val context = LocalContext.current
    Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
        Button(
            onClick = {
                context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
            },
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFCA39))
        ) {
            Text(text = label, color = Color.Black)
        }
    }
}

// simple UI shown when something goes wrong fetching or displaying the stream
@Composable
fun ErrorUI(message: String) {
    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text(text = message, color = Color.White, fontSize = 16.sp)
    }
}
