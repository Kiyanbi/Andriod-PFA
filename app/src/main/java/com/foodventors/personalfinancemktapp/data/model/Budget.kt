package com.foodventors.personalfinancemktapp.data.model

import java.util.UUID

/**
 * Enum class representing different budget periods
 */
enum class BudgetPeriod {
    DAILY,
    WEEKLY,
    MONTHLY,
    YEARLY
}

/**
 * Data class representing a budget for a specific category
 */
data class Budget(
    val id: String = UUID.randomUUID().toString(),
    val userId: String,
    val category: TransactionCategory,
    val amount: Double,
    val period: BudgetPeriod,
    val startDate: Long,
    val endDate: Long? = null,
    val isActive: Boolean = true,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
)