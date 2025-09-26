package com.foodventors.personalfinancemktapp.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.foodventors.personalfinancemktapp.data.model.Transaction
import com.foodventors.personalfinancemktapp.data.model.TransactionCategory
import com.foodventors.personalfinancemktapp.data.model.TransactionType
import com.foodventors.personalfinancemktapp.data.repository.TransactionRepository
import com.foodventors.personalfinancemktapp.data.service.TransactionService
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch

/**
 * Sealed class representing the state of transaction operations
 */
sealed class TransactionState {
    object Idle : TransactionState()
    object Loading : TransactionState()
    data class Success(val message: String) : TransactionState()
    data class Error(val message: String) : TransactionState()
}

/**
 * ViewModel for handling transaction-related operations
 */
class TransactionViewModel(
    private val transactionRepository: TransactionRepository,
    private val transactionService: TransactionService
) : ViewModel() {
    
    // State flows for transactions
    private val _transactions = MutableStateFlow<List<Transaction>>(emptyList())
    val transactions: StateFlow<List<Transaction>> = _transactions
    
    private val _transactionState = MutableStateFlow<TransactionState>(TransactionState.Idle)
    val transactionState: StateFlow<TransactionState> = _transactionState
    
    private val _totalIncome = MutableStateFlow(0.0)
    val totalIncome: StateFlow<Double> = _totalIncome
    
    private val _totalExpenses = MutableStateFlow(0.0)
    val totalExpenses: StateFlow<Double> = _totalExpenses
    
    private val _expensesByCategory = MutableStateFlow<Map<TransactionCategory, Double>>(emptyMap())
    val expensesByCategory: StateFlow<Map<TransactionCategory, Double>> = _expensesByCategory
    
    init {
        loadTransactions()
        loadFinancialSummary()
    }
    
    /**
     * Load all transactions for the current user
     */
    fun loadTransactions() {
        viewModelScope.launch {
            transactionRepository.getAllTransactions()
                .catch { e ->
                    _transactionState.value = TransactionState.Error(e.message ?: "Unknown error")
                }
                .collect { transactions ->
                    _transactions.value = transactions
                }
        }
    }
    
    /**
     * Load transactions by type
     */
    fun loadTransactionsByType(type: TransactionType) {
        viewModelScope.launch {
            transactionRepository.getTransactionsByType(type)
                .catch { e ->
                    _transactionState.value = TransactionState.Error(e.message ?: "Unknown error")
                }
                .collect { transactions ->
                    _transactions.value = transactions
                }
        }
    }
    
    /**
     * Load transactions by category
     */
    fun loadTransactionsByCategory(category: TransactionCategory) {
        viewModelScope.launch {
            transactionRepository.getTransactionsByCategory(category)
                .catch { e ->
                    _transactionState.value = TransactionState.Error(e.message ?: "Unknown error")
                }
                .collect { transactions ->
                    _transactions.value = transactions
                }
        }
    }
    
    /**
     * Load transactions within a date range
     */
    fun loadTransactionsByDateRange(startDate: Long, endDate: Long) {
        viewModelScope.launch {
            transactionRepository.getTransactionsByDateRange(startDate, endDate)
                .catch { e ->
                    _transactionState.value = TransactionState.Error(e.message ?: "Unknown error")
                }
                .collect { transactions ->
                    _transactions.value = transactions
                }
        }
    }
    
    /**
     * Add a new transaction
     */
    fun addTransaction(transaction: Transaction) {
        viewModelScope.launch {
            _transactionState.value = TransactionState.Loading
            
            transactionRepository.addTransaction(transaction)
                .onSuccess {
                    _transactionState.value = TransactionState.Success("Transaction added successfully")
                    loadTransactions()
                    loadFinancialSummary()
                }
                .onFailure { e ->
                    _transactionState.value = TransactionState.Error(e.message ?: "Failed to add transaction")
                }
        }
    }
    
    /**
     * Update an existing transaction
     */
    fun updateTransaction(transaction: Transaction) {
        viewModelScope.launch {
            _transactionState.value = TransactionState.Loading
            
            transactionRepository.updateTransaction(transaction)
                .onSuccess {
                    _transactionState.value = TransactionState.Success("Transaction updated successfully")
                    loadTransactions()
                    loadFinancialSummary()
                }
                .onFailure { e ->
                    _transactionState.value = TransactionState.Error(e.message ?: "Failed to update transaction")
                }
        }
    }
    
    /**
     * Delete a transaction
     */
    fun deleteTransaction(transactionId: String) {
        viewModelScope.launch {
            _transactionState.value = TransactionState.Loading
            
            transactionRepository.deleteTransaction(transactionId)
                .onSuccess {
                    _transactionState.value = TransactionState.Success("Transaction deleted successfully")
                    loadTransactions()
                    loadFinancialSummary()
                }
                .onFailure { e ->
                    _transactionState.value = TransactionState.Error(e.message ?: "Failed to delete transaction")
                }
        }
    }
    
    /**
     * Load financial summary (total income, expenses, and expenses by category)
     */
    fun loadFinancialSummary() {
        viewModelScope.launch {
            // Load total income
            transactionService.getTotalIncome()
                .onSuccess { income ->
                    _totalIncome.value = income
                }
            
            // Load total expenses
            transactionService.getTotalExpenses()
                .onSuccess { expenses ->
                    _totalExpenses.value = expenses
                }
            
            // Load expenses by category
            transactionService.getExpensesByCategory()
                .onSuccess { expensesByCategory ->
                    _expensesByCategory.value = expensesByCategory
                }
        }
    }
    
    /**
     * Reset transaction state to idle
     */
    fun resetTransactionState() {
        _transactionState.value = TransactionState.Idle
    }
}