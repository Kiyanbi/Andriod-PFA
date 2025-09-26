package com.foodventors.personalfinancemktapp.data.repository

import com.foodventors.personalfinancemktapp.data.model.Transaction
import com.foodventors.personalfinancemktapp.data.model.TransactionCategory
import com.foodventors.personalfinancemktapp.data.model.TransactionType
import com.foodventors.personalfinancemktapp.data.service.TransactionService
import kotlinx.coroutines.flow.Flow

/**
 * Implementation of TransactionRepository that uses Firebase Firestore
 */
class FirebaseTransactionRepository(private val transactionService: TransactionService) : TransactionRepository {
    
    override fun getAllTransactions(): Flow<List<Transaction>> {
        return transactionService.getAllTransactions()
    }
    
    override fun getTransactionsByType(type: TransactionType): Flow<List<Transaction>> {
        return transactionService.getTransactionsByType(type)
    }
    
    override fun getTransactionsByCategory(category: TransactionCategory): Flow<List<Transaction>> {
        return transactionService.getTransactionsByCategory(category)
    }
    
    override fun getTransactionsByDateRange(startDate: Long, endDate: Long): Flow<List<Transaction>> {
        return transactionService.getTransactionsByDateRange(startDate, endDate)
    }
    
    override suspend fun addTransaction(transaction: Transaction): Result<Transaction> {
        return transactionService.addTransaction(transaction)
    }
    
    override suspend fun updateTransaction(transaction: Transaction): Result<Transaction> {
        return transactionService.updateTransaction(transaction)
    }
    
    override suspend fun deleteTransaction(transactionId: String): Result<Unit> {
        return transactionService.deleteTransaction(transactionId)
    }
}