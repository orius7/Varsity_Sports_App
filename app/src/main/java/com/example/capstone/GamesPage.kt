package com.example.capstone

import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import com.example.capstone.models.LiveStreamResponse
import com.example.capstone.ui.theme.CapstoneTheme
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*

// Holds all the info we need to show a game card
data class Game(
    val id: String,
    val month: String,
    val dayYear: String,
    val gameType: String,
    val team1Name: String,
    val team2Name: String,
    val team1Score: String,
    val team2Score: String,
    val streamStatus: Int,
    val hlsUrl: String,
    val date: String
)

fun LiveStreamResponse.toGame(): Game {
    return Game(
        id = id,
        month = "",
        dayYear = "",
        gameType = when (eventType) {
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
        team1Name = homeTeam,
        team2Name = awayTeam,
        team1Score = homeScore.toString(),
        team2Score = awayScore.toString(),
        streamStatus = streamStatus,
        hlsUrl = hlsUrl,
        date = eventDate
    )
}

fun formatDateString(isoString: String): String {
    return try {
        val inputFormat = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.US)
        inputFormat.timeZone = TimeZone.getTimeZone("UTC")

        val outputFormat = SimpleDateFormat("MMM dd, yyyy • h:mm a", Locale.US)
        val date = inputFormat.parse(isoString)
        outputFormat.format(date!!)
    } catch (e: Exception) {
        "Invalid date"
    }
}

@Composable
fun GameCard(game: Game) {
    val context = LocalContext.current

    val formatted = formatDateString(game.date)
    Card(
        onClick = {
            val intent = Intent(context, LivePage::class.java).apply {
                putExtra("id", game.id)
            }
            context.startActivity(intent)
        },
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.15f))
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(text = formatted, color = Color.White.copy(alpha = 0.8f), fontSize = 12.sp)
                }
                Text(text = game.gameType, color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.Medium)
            }
            Spacer(modifier = Modifier.height(12.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.Bottom
            ) {
                Column(modifier = Modifier.weight(1f), horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(text = game.team1Name, color = Color.White, fontSize = 14.sp, textAlign = TextAlign.Center)
                    Text(text = game.team1Score, color = Color(0xFFFFCA39), fontSize = 28.sp, fontWeight = FontWeight.Bold)
                }
                Column(modifier = Modifier.weight(1f), horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(text = game.team2Name, color = Color.White, fontSize = 14.sp, textAlign = TextAlign.Center)
                    Text(text = game.team2Score, color = Color(0xFFFFCA39), fontSize = 28.sp, fontWeight = FontWeight.Bold)
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = when (game.streamStatus) {
                    0 -> "Not Started"
                    1 -> "Starting"
                    2 -> "Live"
                    3 -> "Ended"
                    else -> "Unknown"
                },
                color = Color.White,
                fontSize = 12.sp,
                modifier = Modifier.align(Alignment.End)
            )
        }
    }
}

class GamesPage : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val sportFilter = intent.getIntExtra("eventType", -1)
        setContent {
            CapstoneTheme {
                Surface(modifier = Modifier.fillMaxSize(), color = Color(0xff002868)) {
                    Column(modifier = Modifier.fillMaxSize()) {
                        Box(modifier = Modifier.weight(1f).fillMaxSize()) {
                            Column (
                                modifier = Modifier
                                    .fillMaxSize()
                                    .verticalScroll(rememberScrollState())
                            ){
                                Header()
                                SportsSelectionNavigationBar()
                                GamesPageBody(sportFilter)
                            }
                        }
                        BottomNavigationBar(selectedItem = "Games")
                    }
                }
            }
        }
    }
}

@Composable
fun GamesPageBody(sportFilter: Int) {
    val scope = rememberCoroutineScope()
    var allGames by remember { mutableStateOf<List<Game>>(emptyList()) }
    var visibleGames by remember { mutableStateOf<List<Game>>(emptyList()) }
    var currentIndex by remember { mutableIntStateOf(0) }
    val batchSize = 10

    fun loadNextBatch(filteredGames: List<Game>) {
        val nextIndex = (currentIndex + batchSize).coerceAtMost(filteredGames.size)
        visibleGames = filteredGames.subList(0, nextIndex)
        currentIndex = nextIndex
    }

    LaunchedEffect(Unit) {
        scope.launch {
            try {
                val response = RetrofitClient.api.getAllLiveStreams()
                if (response.isSuccessful) {
                    val liveStreams = response.body() ?: emptyList()
                    val filtered = liveStreams.map { it.toGame() }.filter {
                        sportFilter == -1 || it.gameType.equals(
                            when (sportFilter) {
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
                            ignoreCase = true
                        )
                    }
                    allGames = filtered
                    loadNextBatch(filtered)
                } else {
                    Log.e("GamesPage", "Failed: ${response.code()} ${response.message()}")
                }
            } catch (e: Exception) {
                Log.e("GamesPage", "Error: ${e.message}")
            }
        }
    }

    Column(
        modifier = Modifier
            .padding(horizontal = 16.dp)
    ) {
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "Games",
            color = Color(0xFFFFCA39),
            fontSize = 20.sp,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )
        Spacer(modifier = Modifier.height(16.dp))

        visibleGames.forEach { game ->
            GameCard(game)
        }

        if (currentIndex < allGames.size) {
            Button(
                onClick = { loadNextBatch(allGames) },
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .padding(vertical = 16.dp)
            ) {
                Text("Show More")
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun GamesPagePreview() {
    CapstoneTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = Color(0xFF002868)
        ) {
            Column(modifier = Modifier.fillMaxSize()) {
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxSize()
                ) {
                    Column {
                        Header()
                        SportsSelectionNavigationBar()
                        GamesPageBody(sportFilter = -1)
                    }
                }
                BottomNavigationBar(selectedItem = "Games")
            }
        }
    }
}
