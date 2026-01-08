package com.example.capstone.models


data class ProfileDto(
    val extraProperties: Map<String, Any>? = null,
    val id: String? = null,
    val userName: String? = null,
    val email: String? = null,
    val firstName: String? = null,
    val lastName: String? = null,
    val phoneNumber: String? = null,
    val isExternal: Boolean? = null,
    val hasPassword: Boolean? = null,
    val concurrencyStamp: String? = null
)

data class UpdateProfileDto(
    val userName: String? = null,
    val firstName: String,
    val lastName: String,
    val email: String,
    val phoneNumber: String? = null,
    val concurrencyStamp: String? = null
)

data class ChangePasswordInput(
    val currentPassword: String?,
    val newPassword: String
)

data class RoleDto(
    val id: String?,
    val name: String?,
    val normalizedName: String?,
    val concurrencyStamp: String?
)
