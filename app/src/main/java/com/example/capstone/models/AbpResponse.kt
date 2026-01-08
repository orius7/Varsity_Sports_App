package com.example.capstone.models

import com.google.gson.annotations.SerializedName

/**
 * Generic wrapper for ABP API responses.
 * ABP always returns an envelope: { "result": { … }, "success": true, … }
 */
data class AbpResponse<T>(
    @SerializedName("result")
    val result: T
)
