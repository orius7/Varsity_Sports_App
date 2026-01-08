package com.example.capstone

import androidx.compose.runtime.mutableStateOf

/**
 * Simple in-memory holder for user profile fields.
 */
object UserData {
    // URI of the profile picture (as a String)
    var userProfilePicture = mutableStateOf("")

    // starts with "@username" by default
    var userName = mutableStateOf("@username")

    // free-form bio text
    var userBio = mutableStateOf("")
}
