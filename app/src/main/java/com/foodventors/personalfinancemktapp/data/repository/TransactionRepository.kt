package com.foodventors.personalfinancemktapp.data.repository

import com.foodventors.personalfinancemktapp.data.model.Transaction
import com.foodventors.personalfinancemktapp.data.model.TransactionCategory
import com.foodventors.personalfinancemktapp.data.model.TransactionType
import kotlinx.coroutines.flow.Flow
import java.util.Date

/**
 * Interface for transaction data operations
 */
interface TransactionRepository {
    /**
     * Get all transactions for the current user
     * @return Flow of list of transactions
     */
    fun getAllTransactions(): Flow<List<Transaction>>
    
    /**
     * Get transactions filtered by type
     * @param type The transaction type to filter by
     * @return Flow of list of filtered transactions
     */
    fun getTransactionsByType(type: TransactionType): Flow<List<Transaction>>
    
    /**
     * Get transactions filtered by category
     * @param category The transaction category to filter by
     * @return Flow of list of filtered transactions
     */
    fun getTransactionsByCategory(category: TransactionCategory): Flow<List<Transaction>>
    
    /**
     * Get transactions within a date range
     * @param startDate Start date of the range
     * @param endDate End date of the range
     * @return Flow of list of filtered transactions
     */
    fun getTransactionsByDateRange(startDate: Long, endDate: Long): Flow<List<Transaction>>
    
    /**
     * Add a new transaction
     * @param transaction The transaction to add
     * @return Result containing the added transaction on success or Exception on failure
     */
    suspend fun addTransaction(transaction: Transaction): Result<Transaction>
    
    /**
     * Update an existing transaction
     * @param transaction The updated transaction
     * @return Result containing the updated transaction on success or Exception on failure
     */
    suspend fun updateTransaction(transaction: Transaction): Result<Transaction>
    
    /**
     * Delete a transaction
     * @param transactionId The ID of the transaction to delete
     * @return Result indicating success or failure
     */
    suspend fun deleteTransaction(transactionId: String): Result<Unit>
}