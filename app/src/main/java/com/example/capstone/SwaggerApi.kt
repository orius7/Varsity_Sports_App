package com.example.capstone

import com.example.capstone.models.*
import retrofit2.Response
import retrofit2.http.*

interface SwaggerApi {

    // Account APIs
    @POST("/api/account/register")
    suspend fun registerUser(@Body request: AccountRegister): Response<RegisterResponse>

    @POST("/api/account/send-password-reset-code")
    suspend fun sendPasswordResetCode(@Body request: PasswordResetCodeRequest): Response<Unit>

    @POST("/api/account/verify-password-reset-token")
    suspend fun verifyPasswordResetToken(@Body request: VerifyTokenRequest): Response<Boolean>

    @POST("/api/account/reset-password")
    suspend fun resetPassword(@Body request: ResetPasswordRequest): Response<Unit>


    // Login APIs
    @POST("/api/account/login")
    suspend fun loginUser(@Body loginRequest: LoginRequest): Response<AbpLoginResult>

    @POST("/api/account/check-password")
    suspend fun checkPassword(@Body request: LoginRequest): Response<AbpLoginResult>

    @GET("/api/account/logout")
    suspend fun logoutUser(): Response<Unit>


    // Livestream APIs
    @GET("/api/app/livestream")
    suspend fun getAllLiveStreams(): Response<List<LiveStreamResponse>>

    @GET("/api/app/livestream/{id}")
    suspend fun getLiveStreamDetails(@Path("id") id: String): Response<LiveStreamResponse>


    // Profile APIs
    @GET("/api/account/my-profile")
    suspend fun getProfile(): Response<AbpResponse<ProfileDto>>

    @PUT("/api/account/my-profile")
    suspend fun updateProfile(@Body dto: UpdateProfileDto): Response<AbpResponse<ProfileDto>>

    @POST("/api/account/my-profile/change-password")
    suspend fun changePassword(@Body input: ChangePasswordInput): Response<Unit>


    // Email APIs
    @POST("/api/setting-management/emailing/send-test-email")
    suspend fun sendEmail(@Body input: SendEmailDto): Response<Unit>


    // User APIs
    @GET("/api/identity/users/by-email/{email}")
    suspend fun getUserByEmail(@Path("email") email: String): Response<String>

    @GET("/api/identity/users/by-username/{username}")
    suspend fun getUserByUsername(@Path("username") username: String): Response<ProfileDto>

    @GET("/api/identity/roles/{id}")
    suspend fun getRoleById(@Path("id") id: String): Response<RoleDto>

    @GET("/api/identity/users/{id}")
    suspend fun getUserById(@Path("id") id: String): Response<ProfileDto>

    @DELETE("/api/identity/users/{id}")
    suspend fun deleteUser(@Path("id") id: String): Response<Unit>

}
