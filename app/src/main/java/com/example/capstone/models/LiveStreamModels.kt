package com.example.capstone.models

import java.util.Date


//for receiving list of game info
//hls url from this will be sent as input to /api/app/livestream/{id} below
typealias LiveStreamListResponse = List<LiveStreamResponse>

//for receiving one game's info, use for detail view of game. input is hlsUrl
data class LiveStreamResponse(
    val awayScore: Int,
    val awayTeam: String,
    val eventType: Int,
    val gameScore: String,
    val hlsUrl: String,
    val homeScore: Int,
    val homeTeam: String,
    val id: String,
    val streamStatus: Int,
    val eventDate: String
)