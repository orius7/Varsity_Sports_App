package com.example.capstone.models

// API for sending email
data class SendEmailDto(
    val senderEmailAddress: String,
    val targetEmailAddress: String,
    val subject: String,
    val body: String
)