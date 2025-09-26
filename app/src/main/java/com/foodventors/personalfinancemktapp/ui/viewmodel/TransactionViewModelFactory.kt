package com.foodventors.personalfinancemktapp.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.foodventors.personalfinancemktapp.data.repository.TransactionRepository
import com.foodventors.personalfinancemktapp.data.service.TransactionService

/**
 * Factory for creating TransactionViewModel instances with dependencies
 */
class TransactionViewModelFactory(
    private val transactionRepository: TransactionRepository,
    private val transactionService: TransactionService
) : ViewModelProvider.Factory {
    
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(TransactionViewModel::class.java)) {
            return TransactionViewModel(transactionRepository, transactionService) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
    }
}