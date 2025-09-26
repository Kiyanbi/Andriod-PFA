package com.foodventors.personalfinancemktapp.data.model

import java.util.UUID

/**
 * Enum class representing different types of transactions
 */
enum class TransactionType {
    INCOME,
    EXPENSE
}

/**
 * Enum class representing different categories for transactions
 */
enum class TransactionCategory {
    // Income categories
    SALARY,
    BUSINESS,
    INVESTMENT,
    GIFT,
    OTHER_INCOME,
    
    // Expense categories
    FOOD,
    HOUSING,
    TRANSPORTATION,
    UTILITIES,
    HEALTHCARE,
    ENTERTAINMENT,
    EDUCATION,
    SHOPPING,
    PERSONAL_CARE,
    DEBT,
    SAVINGS,
    OTHER_EXPENSE
}

/**
 * Data class representing a financial transaction
 */
data class Transaction(
    val id: String = UUID.randomUUID().toString(),
    val userId: String,
    val amount: Double,
    val type: TransactionType,
    val category: TransactionCategory,
    val description: String,
    val date: Long = System.currentTimeMillis(),
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
)