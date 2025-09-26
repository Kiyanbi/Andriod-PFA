package com.foodventors.personalfinancemktapp.data.service

import com.foodventors.personalfinancemktapp.data.model.Transaction
import com.foodventors.personalfinancemktapp.data.model.TransactionCategory
import com.foodventors.personalfinancemktapp.data.model.TransactionType
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await

/**
 * Service class for handling Firestore operations related to transactions
 */
class TransactionService {
    private val db = FirebaseFirestore.getInstance()
    private val auth = FirebaseAuth.getInstance()
    private val transactionsCollection = "transactions"
    
    /**
     * Get the current user ID or throw an exception if not logged in
     */
    private fun getCurrentUserId(): String {
        return auth.currentUser?.uid ?: throw IllegalStateException("User not logged in")
    }
    
    /**
     * Get all transactions for the current user
     */
    fun getAllTransactions(): Flow<List<Transaction>> = callbackFlow {
        val userId = getCurrentUserId()
        
        val listenerRegistration = db.collection(transactionsCollection)
            .whereEqualTo("userId", userId)
            .orderBy("date", Query.Direction.DESCENDING)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }
                
                val transactions = snapshot?.documents?.mapNotNull { document ->
                    document.toObject(Transaction::class.java)
                } ?: emptyList()
                
                trySend(transactions)
            }
        
        awaitClose { listenerRegistration.remove() }
    }
    
    /**
     * Get transactions filtered by type
     */
    fun getTransactionsByType(type: TransactionType): Flow<List<Transaction>> = callbackFlow {
        val userId = getCurrentUserId()
        
        val listenerRegistration = db.collection(transactionsCollection)
            .whereEqualTo("userId", userId)
            .whereEqualTo("type", type)
            .orderBy("date", Query.Direction.DESCENDING)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }
                
                val transactions = snapshot?.documents?.mapNotNull { document ->
                    document.toObject(Transaction::class.java)
                } ?: emptyList()
                
                trySend(transactions)
            }
        
        awaitClose { listenerRegistration.remove() }
    }
    
    /**
     * Get transactions filtered by category
     */
    fun getTransactionsByCategory(category: TransactionCategory): Flow<List<Transaction>> = callbackFlow {
        val userId = getCurrentUserId()
        
        val listenerRegistration = db.collection(transactionsCollection)
            .whereEqualTo("userId", userId)
            .whereEqualTo("category", category)
            .orderBy("date", Query.Direction.DESCENDING)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }
                
                val transactions = snapshot?.documents?.mapNotNull { document ->
                    document.toObject(Transaction::class.java)
                } ?: emptyList()
                
                trySend(transactions)
            }
        
        awaitClose { listenerRegistration.remove() }
    }
    
    /**
     * Get transactions within a date range
     */
    fun getTransactionsByDateRange(startDate: Long, endDate: Long): Flow<List<Transaction>> = callbackFlow {
        val userId = getCurrentUserId()
        
        val listenerRegistration = db.collection(transactionsCollection)
            .whereEqualTo("userId", userId)
            .whereGreaterThanOrEqualTo("date", startDate)
            .whereLessThanOrEqualTo("date", endDate)
            .orderBy("date", Query.Direction.DESCENDING)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }
                
                val transactions = snapshot?.documents?.mapNotNull { document ->
                    document.toObject(Transaction::class.java)
                } ?: emptyList()
                
                trySend(transactions)
            }
        
        awaitClose { listenerRegistration.remove() }
    }
    
    /**
     * Add a new transaction
     */
    suspend fun addTransaction(transaction: Transaction): Result<Transaction> {
        return try {
            val userId = getCurrentUserId()
            val transactionWithUserId = transaction.copy(userId = userId)
            
            db.collection(transactionsCollection)
                .document(transactionWithUserId.id)
                .set(transactionWithUserId)
                .await()
            
            Result.success(transactionWithUserId)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    /**
     * Update an existing transaction
     */
    suspend fun updateTransaction(transaction: Transaction): Result<Transaction> {
        return try {
            val userId = getCurrentUserId()
            
            // Ensure the transaction belongs to the current user
            if (transaction.userId != userId) {
                return Result.failure(IllegalAccessException("Cannot update transaction that doesn't belong to the current user"))
            }
            
            val updatedTransaction = transaction.copy(updatedAt = System.currentTimeMillis())
            
            db.collection(transactionsCollection)
                .document(updatedTransaction.id)
                .set(updatedTransaction)
                .await()
            
            Result.success(updatedTransaction)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    /**
     * Delete a transaction
     */
    suspend fun deleteTransaction(transactionId: String): Result<Unit> {
        return try {
            val userId = getCurrentUserId()
            
            // Verify the transaction belongs to the current user before deleting
            val transactionDoc = db.collection(transactionsCollection)
                .document(transactionId)
                .get()
                .await()
            
            val transaction = transactionDoc.toObject(Transaction::class.java)
            if (transaction == null || transaction.userId != userId) {
                return Result.failure(IllegalAccessException("Cannot delete transaction that doesn't exist or doesn't belong to the current user"))
            }
            
            db.collection(transactionsCollection)
                .document(transactionId)
                .delete()
                .await()
            
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    /**
     * Get total income for the current user
     */
    suspend fun getTotalIncome(): Result<Double> {
        return try {
            val userId = getCurrentUserId()
            
            val snapshot = db.collection(transactionsCollection)
                .whereEqualTo("userId", userId)
                .whereEqualTo("type", TransactionType.INCOME)
                .get()
                .await()
            
            val total = snapshot.documents.mapNotNull { it.toObject(Transaction::class.java) }
                .sumOf { it.amount }
            
            Result.success(total)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    /**
     * Get total expenses for the current user
     */
    suspend fun getTotalExpenses(): Result<Double> {
        return try {
            val userId = getCurrentUserId()
            
            val snapshot = db.collection(transactionsCollection)
                .whereEqualTo("userId", userId)
                .whereEqualTo("type", TransactionType.EXPENSE)
                .get()
                .await()
            
            val total = snapshot.documents.mapNotNull { it.toObject(Transaction::class.java) }
                .sumOf { it.amount }
            
            Result.success(total)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    /**
     * Get expenses by category for the current user
     */
    suspend fun getExpensesByCategory(): Result<Map<TransactionCategory, Double>> {
        return try {
            val userId = getCurrentUserId()
            
            val snapshot = db.collection(transactionsCollection)
                .whereEqualTo("userId", userId)
                .whereEqualTo("type", TransactionType.EXPENSE)
                .get()
                .await()
            
            val expensesByCategory = snapshot.documents
                .mapNotNull { it.toObject(Transaction::class.java) }
                .groupBy { it.category }
                .mapValues { (_, transactions) -> transactions.sumOf { it.amount } }
            
            Result.success(expensesByCategory)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}