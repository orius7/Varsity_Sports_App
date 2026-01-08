package com.example.capstone

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.DismissDirection
import androidx.compose.material.DismissValue
import androidx.compose.material.ExperimentalMaterialApi
import androidx.compose.material.SwipeToDismiss
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.rememberDismissState
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.capstone.ui.theme.CapstoneTheme
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*

// Activity that displays all games the user has archived
class ArchivePage : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge() // let content draw behind system bars
        setContent {
            CapstoneTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Color(0xff002868)
                ) {
                    Column(modifier = Modifier.fillMaxSize()) {
                        // Main content area
                        Box(modifier = Modifier.weight(1f).fillMaxSize()) {
                            Column {
                                Header()            // app header with title/logo
                                ArchivePageBody()   // body with search and list
                            }
                        }
                        BottomNavigationBar(selectedItem = "Archive") // bottom nav
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterialApi::class)
@Composable
fun ArchivePageBody() {
    // used to launch background work for loading data
    val scope = rememberCoroutineScope()
    val context = LocalContext.current

    // list of archived games to display
    var archivedGameDetails by remember { mutableStateOf<List<ArchivedGameDetails>>(emptyList()) }
    // current text in the search field
    var searchInput by remember { mutableStateOf("") }
    // the text that's actually being used to filter the list
    var activeSearch by remember { mutableStateOf("") }

    // load archived game IDs and fetch matching game details once
    LaunchedEffect(Unit) {
        scope.launch {
            try {
                // read saved archived IDs
                val prefs = context.getSharedPreferences("archived_games", Context.MODE_PRIVATE)
                val archivedIds = prefs.getStringSet("archived_ids", emptySet()) ?: emptySet()

                // call backend to get all live streams
                val response = RetrofitClient.api.getAllLiveStreams()
                if (response.isSuccessful) {
                    val allGames = response.body() ?: emptyList()

                    // keep only those streams that the user archived
                    val archivedGames = allGames.filter {
                        it.id in archivedIds &&
                        it.homeTeam.isNotBlank() &&
                        it.awayTeam.isNotBlank()
                    }

                    // convert API model into a simpler data class for the UI
                    archivedGameDetails = archivedGames.map { game ->
                        ArchivedGameDetails(
                            id = game.id,
                            matchUp = "${game.homeTeam} vs ${game.awayTeam}",
                            score = "${game.homeScore} - ${game.awayScore}",
                            date = SimpleDateFormat("MMMM d, yyyy", Locale.US)
                                .format(
                                    SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.US)
                                        .parse(game.eventDate) ?: Date()
                                ),
                            sport = game.eventType
                        )
                    }
                }
            } catch (e: Exception) {
                e.printStackTrace() // log any errors
            }
        }
    }

    // filter list based on the active search query
    val filteredItems = if (activeSearch.isEmpty()) {
        archivedGameDetails
    } else {
        archivedGameDetails.filter {
            it.matchUp.contains(activeSearch, ignoreCase = true)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()) // allow scrolling
            .padding(horizontal = 16.dp)
    ) {
        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // text field for entering search terms
            ArchivedItemsSearchBar(
                searchText = searchInput,
                onSearchTextChange = { searchInput = it },
                onSearch = { activeSearch = searchInput }
            )
            Spacer(modifier = Modifier.width(8.dp))
            // button to trigger the search
            Button(
                onClick = { activeSearch = searchInput },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFCA39)),
                modifier = Modifier.height(60.dp)
            ) {
                Text(text = "Search", color = Color.Black)
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // show a friendly message if nothing matches
        if (filteredItems.isEmpty()) {
            Text(
                text = "No archived games available.",
                color = Color.White,
                fontSize = 14.sp,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center
            )
        }

        // display each archived game, allowing swipe-to-delete
        filteredItems.forEach { item ->
            val dismissState = rememberDismissState(
                confirmStateChange = { state ->
                    if (state == DismissValue.DismissedToStart) {
                        // remove this game's ID from preferences
                        val prefs = context.getSharedPreferences("archived_games", Context.MODE_PRIVATE)
                        val ids = prefs.getStringSet("archived_ids", emptySet())!!.toMutableSet()
                        ids.remove(item.id)
                        prefs.edit().putStringSet("archived_ids", ids).apply()

                        // update the list in memory
                        archivedGameDetails = archivedGameDetails.filter { it.id != item.id }
                        true
                    } else {
                        false
                    }
                }
            )

            SwipeToDismiss(
                state = dismissState,
                directions = setOf(DismissDirection.EndToStart),
                background = {
                    // red background and delete icon when swiped
                    val color = if (dismissState.targetValue == DismissValue.DismissedToStart) {
                        Color.Red
                    } else {
                        Color.Transparent
                    }
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(color)
                            .padding(end = 20.dp),
                        contentAlignment = Alignment.CenterEnd
                    ) {
                        Icon(
                            imageVector = Icons.Default.Delete,
                            contentDescription = "Delete",
                            tint = Color.White
                        )
                    }
                },
                dismissContent = {
                    // show the archived game card
                    ArchiveGameItem(archivedGameDetails = item)
                }
            )

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
fun ArchiveGameItem(archivedGameDetails: ArchivedGameDetails) {
    // each row holds one card with game details
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        ArchiveItemCard(
            matchUp = archivedGameDetails.matchUp,
            score = archivedGameDetails.score,
            date = archivedGameDetails.date,
            sport = when (archivedGameDetails.sport) {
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
    }
}

@Composable
fun ArchiveItemCard(matchUp: String, score: String, date: String, sport: String) {
    // styled box to display the game information
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFFFFCA39), shape = RoundedCornerShape(12.dp))
            .padding(16.dp)
    ) {
        Column {
            Text(text = matchUp, color = Color.Black, fontSize = 16.sp)
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = "Score: $score", color = Color.Black, fontSize = 14.sp)
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = "Date: $date", color = Color.Black, fontSize = 14.sp)
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = "Sport: $sport", color = Color.Black, fontSize = 14.sp)
        }
    }
}

@Composable
fun ArchivedItemsSearchBar(
    searchText: String,
    onSearchTextChange: (String) -> Unit,
    onSearch: () -> Unit
) {
    // input field with a built-in search icon
    OutlinedTextField(
        value = searchText,
        onValueChange = onSearchTextChange,
        placeholder = {
            Text(text = "Search Archived Games", color = Color.Gray, fontSize = 14.sp)
        },
        textStyle = TextStyle(color = Color.Black, fontSize = 14.sp),
        modifier = Modifier
            .fillMaxWidth()
            .height(60.dp)
            .background(Color.White, shape = RoundedCornerShape(16.dp))
            .padding(4.dp),
        trailingIcon = {
            IconButton(onClick = onSearch) {
                Icon(
                    imageVector = Icons.Rounded.Search,
                    contentDescription = "Search Icon",
                    tint = Color.Black
                )
            }
        },
        singleLine = true,
        colors = TextFieldDefaults.colors(
            unfocusedContainerColor = Color.Transparent,
            focusedContainerColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent,
            focusedIndicatorColor = Color.Transparent,
            cursorColor = Color.Black
        ),
        shape = RoundedCornerShape(16.dp)
    )
}

// simple data holder for each archived game's display information
data class ArchivedGameDetails(
    val id: String,
    val matchUp: String,
    val score: String,
    val date: String,
    val sport: Int
)

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun ArchivePagePreview() {
    // ArchivePage layout preview
    CapstoneTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = Color(0xff002868)
        ) {
            Column(modifier = Modifier.fillMaxSize()) {
                Box(modifier = Modifier.weight(1f).fillMaxSize()) {
                    Column {
                        Header()
                        ArchivePageBody()
                    }
                }
                BottomNavigationBar(selectedItem = "Archive")
            }
        }
    }
}
