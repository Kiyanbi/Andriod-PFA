package com.foodventors.personalfinancemktapp.data.repository

import com.foodventors.personalfinancemktapp.data.model.Budget
import com.foodventors.personalfinancemktapp.data.model.TransactionCategory
import kotlinx.coroutines.flow.Flow

/**
 * Interface for budget data operations
 */
interface BudgetRepository {
    /**
     * Get all budgets for the current user
     * @return Flow of list of budgets
     */
    fun getAllBudgets(): Flow<List<Budget>>
    
    /**
     * Get active budgets for the current user
     * @return Flow of list of active budgets
     */
    fun getActiveBudgets(): Flow<List<Budget>>
    
    /**
     * Get budget for a specific category
     * @param category The transaction category
     * @return Flow of budget for the specified category or null if not found
     */
    fun getBudgetByCategory(category: TransactionCategory): Flow<Budget?>
    
    /**
     * Add a new budget
     * @param budget The budget to add
     * @return Result containing the added budget on success or Exception on failure
     */
    suspend fun addBudget(budget: Budget): Result<Budget>
    
    /**
     * Update an existing budget
     * @param budget The updated budget
     * @return Result containing the updated budget on success or Exception on failure
     */
    suspend fun updateBudget(budget: Budget): Result<Budget>
    
    /**
     * Delete a budget
     * @param budgetId The ID of the budget to delete
     * @return Result indicating success or failure
     */
    suspend fun deleteBudget(budgetId: String): Result<Unit>
}