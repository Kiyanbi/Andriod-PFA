package com.foodventors.personalfinancemktapp.data.repository

import com.foodventors.personalfinancemktapp.data.model.User
import kotlinx.coroutines.flow.Flow

/**
 * Interface for user data operations
 */
interface UserRepository {
    /**
     * Get the current authenticated user
     * @return Flow of User object or null if not authenticated
     */
    fun getCurrentUser(): Flow<User?>
    
    /**
     * Create a new user account
     * @param email User's email
     * @param password User's password
     * @param displayName User's display name
     * @return Result containing User on success or Exception on failure
     */
    suspend fun createUser(email: String, password: String, displayName: String): Result<User>
    
    /**
     * Sign in with email and password
     * @param email User's email
     * @param password User's password
     * @return Result containing User on success or Exception on failure
     */
    suspend fun signIn(email: String, password: String): Result<User>
    
    /**
     * Sign out the current user
     * @return Result indicating success or failure
     */
    suspend fun signOut(): Result<Unit>
    
    /**
     * Update user profile information
     * @param user Updated user object
     * @return Result containing updated User on success or Exception on failure
     */
    suspend fun updateUserProfile(user: User): Result<User>
}