package com.foodventors.personalfinancemktapp.data.model

/**
 * Data class representing a user in the Personal Finance Management App
 */
data class User(
    val id: String,
    val email: String,
    val displayName: String,
    val photoUrl: String? = null,
    val createdAt: Long = System.currentTimeMillis()
)