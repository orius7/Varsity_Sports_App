package com.example.capstone.models

data class LoginRequest(
    val userNameOrEmailAddress: String,
    val password: String,
    val rememberMe: Boolean
)

data class AbpLoginResult(
    val accessToken: String,
    val encryptedAccessToken: String,
    val expireInSeconds: Int,
    val userId: String,
    val requiresTwoFactorVerification: Boolean,
    val twoFactorAuthProviders: List<TwoFactorAuthProvider>,
    val returnUrl: String?
)

data class TwoFactorAuthProvider(
    val name: String,
    val provider: String
)

data class PasswordResetCodeRequest(
    val email: String,
    val appName: String,
    val returnUrl: String,
    val returnUrlHash: String
)

data class VerifyTokenRequest(
    val email: String,
    val token: String
)

data class ResetPasswordRequest(
    val email: String,
    val token: String,
    val newPassword: String
)