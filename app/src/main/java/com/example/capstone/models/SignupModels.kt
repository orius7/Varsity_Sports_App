package com.example.capstone.models

data class AccountRegister(
    val userName: String,
    val emailAddress: String,
    val password: String,
    val appName: String
)

data class RegisterResponse(
    val id: String,
    val userName: String,
    val email: String,
    val emailConfirmed: Boolean,
    val isActive: Boolean
    //add more fields from the response as needed
)

