package com.foodventors.personalfinancemktapp.util

import com.foodventors.personalfinancemktapp.data.model.Budget
import com.foodventors.personalfinancemktapp.data.model.Transaction
import com.foodventors.personalfinancemktapp.data.model.TransactionCategory
import com.foodventors.personalfinancemktapp.data.model.TransactionType

/**
 * Utility class for financial calculations and analytics
 */
object FinanceCalculator {
    /**
     * Calculate total income for a list of transactions
     * @param transactions List of transactions
     * @return Total income amount
     */
    fun calculateTotalIncome(transactions: List<Transaction>): Double {
        return transactions
            .filter { it.type == TransactionType.INCOME }
            .sumOf { it.amount }
    }
    
    /**
     * Calculate total expenses for a list of transactions
     * @param transactions List of transactions
     * @return Total expense amount
     */
    fun calculateTotalExpenses(transactions: List<Transaction>): Double {
        return transactions
            .filter { it.type == TransactionType.EXPENSE }
            .sumOf { it.amount }
    }
    
    /**
     * Calculate net balance (income - expenses)
     * @param transactions List of transactions
     * @return Net balance amount
     */
    fun calculateNetBalance(transactions: List<Transaction>): Double {
        return calculateTotalIncome(transactions) - calculateTotalExpenses(transactions)
    }
    
    /**
     * Calculate expenses by category
     * @param transactions List of transactions
     * @return Map of category to total amount
     */
    fun calculateExpensesByCategory(transactions: List<Transaction>): Map<TransactionCategory, Double> {
        return transactions
            .filter { it.type == TransactionType.EXPENSE }
            .groupBy { it.category }
            .mapValues { (_, transactions) -> transactions.sumOf { it.amount } }
    }
    
    /**
     * Calculate budget utilization percentage
     * @param budget The budget
     * @param transactions List of transactions in the budget period
     * @return Percentage of budget utilized (0-100)
     */
    fun calculateBudgetUtilization(budget: Budget, transactions: List<Transaction>): Double {
        val categoryExpenses = transactions
            .filter { it.type == TransactionType.EXPENSE && it.category == budget.category }
            .sumOf { it.amount }
        
        return (categoryExpenses / budget.amount) * 100
    }
    
    /**
     * Calculate savings rate (savings / income)
     * @param transactions List of transactions
     * @return Savings rate as a percentage (0-100)
     */
    fun calculateSavingsRate(transactions: List<Transaction>): Double {
        val totalIncome = calculateTotalIncome(transactions)
        if (totalIncome <= 0) return 0.0
        
        val savingsAmount = transactions
            .filter { it.type == TransactionType.EXPENSE && it.category == TransactionCategory.SAVINGS }
            .sumOf { it.amount }
        
        return (savingsAmount / totalIncome) * 100
    }
}