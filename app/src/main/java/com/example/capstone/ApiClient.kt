package com.example.capstone

import android.content.Context
import com.example.capstone.BuildConfig.BASE_URL
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

// Singleton object to configure and provide Retrofit service for API calls
object ApiClient {
    // Preferences file name to store user session data
    private const val PREFS_NAME = "user_prefs"
    // Key under which the JWT(JsonWebToken) access token is saved
    private const val KEY_ACCESS_TOKEN = "ACCESS_TOKEN"

    // Set up OkHttp client that automatically adds Authorization header when token exists
    private fun provideOkHttp(context: Context) = OkHttpClient.Builder()
        .addInterceptor { chain ->
            // Retrieve the stored token from shared preferences
            val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            val token = prefs.getString(KEY_ACCESS_TOKEN, null)
            // Build a new request, adding Bearer header if token is available
            val request = chain.request().newBuilder()
                .apply {
                    if (!token.isNullOrEmpty()) {
                        header("Authorization", "Bearer $token")
                    }
                }
                .build()
            // Proceed with the request
            chain.proceed(request)
        }
        .build()

    // Create and return the Retrofit service interface for our Swagger API definitions
    fun service(context: Context): SwaggerApi = Retrofit.Builder()
        // Base URL set from project BuildConfig
        .baseUrl(BASE_URL)
        // Use the OkHttp client with automatic token injection
        .client(provideOkHttp(context))
        // Convert JSON responses with Gson
        .addConverterFactory(GsonConverterFactory.create())
        // Build Retrofit instance and generate implementation of SwaggerApi
        .build()
        .create(SwaggerApi::class.java)
}
