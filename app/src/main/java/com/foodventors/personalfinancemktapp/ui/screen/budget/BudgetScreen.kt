package com.foodventors.personalfinancemktapp.ui.screen.budget

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.foodventors.personalfinancemktapp.data.model.Budget
import com.foodventors.personalfinancemktapp.data.model.BudgetPeriod
import com.foodventors.personalfinancemktapp.data.model.TransactionCategory
import java.util.UUID

/**
 * Screen for displaying and managing budgets
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BudgetScreen(navController: NavController) {
    // Sample budget data
    val budgets = remember {
        listOf(
            Budget(
                id = UUID.randomUUID().toString(),
                userId = "user123",
                category = TransactionCategory.FOOD,
                amount = 500.0,
                period = BudgetPeriod.MONTHLY,
                startDate = System.currentTimeMillis(),
                endDate = System.currentTimeMillis() + (30L * 24 * 60 * 60 * 1000),
                isActive = true,
                createdAt = System.currentTimeMillis(),
                updatedAt = System.currentTimeMillis()
            ),
            Budget(
                id = UUID.randomUUID().toString(),
                userId = "user123",
                category = TransactionCategory.TRANSPORTATION,
                amount = 200.0,
                period = BudgetPeriod.MONTHLY,
                startDate = System.currentTimeMillis(),
                endDate = System.currentTimeMillis() + (30L * 24 * 60 * 60 * 1000),
                isActive = true,
                createdAt = System.currentTimeMillis(),
                updatedAt = System.currentTimeMillis()
            ),
            Budget(
                id = UUID.randomUUID().toString(),
                userId = "user123",
                category = TransactionCategory.ENTERTAINMENT,
                amount = 150.0,
                period = BudgetPeriod.MONTHLY,
                startDate = System.currentTimeMillis(),
                endDate = System.currentTimeMillis() + (30L * 24 * 60 * 60 * 1000),
                isActive = true,
                createdAt = System.currentTimeMillis(),
                updatedAt = System.currentTimeMillis()
            ),
            Budget(
                id = UUID.randomUUID().toString(),
                userId = "user123",
                category = TransactionCategory.SHOPPING,
                amount = 300.0,
                period = BudgetPeriod.MONTHLY,
                startDate = System.currentTimeMillis(),
                endDate = System.currentTimeMillis() + (30L * 24 * 60 * 60 * 1000),
                isActive = true,
                createdAt = System.currentTimeMillis(),
                updatedAt = System.currentTimeMillis()
            )
        )
    }
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Budget Management") }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    // TODO: Navigate to add budget screen
                }
            ) {
                Icon(Icons.Default.Add, contentDescription = "Add Budget")
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
        ) {
            // Budget Summary
            Card(
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                ) {
                    Text(
                        text = "Monthly Budget Overview",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    
                    Spacer(modifier = Modifier.height(16.dp))
                    
                    Text(
                        text = "Total Budget: $1,150.00",
                        style = MaterialTheme.typography.bodyLarge
                    )
                    
                    Spacer(modifier = Modifier.height(8.dp))
                    
                    Text(
                        text = "Spent: $750.00 (65%)",
                        style = MaterialTheme.typography.bodyMedium
                    )
                    
                    Spacer(modifier = Modifier.height(8.dp))
                    
                    LinearProgressIndicator(
                        progress = 0.65f,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            
            Text(
                text = "Your Budgets",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Budget List
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(budgets) { budget ->
                    BudgetItem(
                        budget = budget,
                        spentPercentage = when(budget.category) {
                            TransactionCategory.FOOD -> 0.75f
                            TransactionCategory.TRANSPORTATION -> 0.45f
                            TransactionCategory.ENTERTAINMENT -> 0.9f
                            TransactionCategory.SHOPPING -> 0.6f
                            else -> 0.5f
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun BudgetItem(budget: Budget, spentPercentage: Float) {
    val categoryColor = when(budget.category) {
        TransactionCategory.FOOD -> Color(0xFF4CAF50)
        TransactionCategory.TRANSPORTATION -> Color(0xFF2196F3)
        TransactionCategory.ENTERTAINMENT -> Color(0xFFFF9800)
        TransactionCategory.SHOPPING -> Color(0xFFE91E63)
        TransactionCategory.HOUSING -> Color(0xFF9C27B0)
        TransactionCategory.UTILITIES -> Color(0xFF607D8B)
        TransactionCategory.HEALTHCARE -> Color(0xFFF44336)
        TransactionCategory.EDUCATION -> Color(0xFF3F51B5)
        TransactionCategory.PERSONAL_CARE -> Color(0xFF009688)
        TransactionCategory.DEBT -> Color(0xFF795548)
        TransactionCategory.SAVINGS -> Color(0xFF8BC34A)
        else -> Color(0xFF9E9E9E)
    }
    
    val spentAmount = budget.amount * spentPercentage
    val remainingAmount = budget.amount - spentAmount
    
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Category indicator
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(categoryColor),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = budget.category.name.first().toString(),
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
            }
            
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(start = 16.dp)
            ) {
                Text(
                    text = budget.category.name.replace('_', ' '),
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Bold
                )
                
                Text(
                    text = "$${budget.amount} / ${budget.period.name.lowercase()}",
                    style = MaterialTheme.typography.bodyMedium
                )
                
                Spacer(modifier = Modifier.height(8.dp))
                
                LinearProgressIndicator(
                    progress = spentPercentage,
                    modifier = Modifier.fillMaxWidth(),
                    color = if (spentPercentage > 0.9f) Color.Red else MaterialTheme.colorScheme.primary
                )
                
                Spacer(modifier = Modifier.height(4.dp))
                
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "Spent: $${String.format("%.2f", spentAmount)}",
                        style = MaterialTheme.typography.bodySmall
                    )
                    
                    Text(
                        text = "Left: $${String.format("%.2f", remainingAmount)}",
                        style = MaterialTheme.typography.bodySmall,
                        color = if (remainingAmount < budget.amount * 0.1) Color.Red else MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }
    }
}