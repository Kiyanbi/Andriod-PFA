package com.foodventors.personalfinancemktapp.ui.screen.dashboard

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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Divider
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.annotation.OptIn
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.foodventors.personalfinancemktapp.data.model.Transaction
import com.foodventors.personalfinancemktapp.data.model.TransactionCategory
import com.foodventors.personalfinancemktapp.data.model.TransactionType
import com.foodventors.personalfinancemktapp.data.repository.FirebaseTransactionRepository
import com.foodventors.personalfinancemktapp.data.service.TransactionService
import com.foodventors.personalfinancemktapp.navigation.AppScreen
import com.foodventors.personalfinancemktapp.ui.viewmodel.TransactionState
import com.foodventors.personalfinancemktapp.ui.viewmodel.TransactionViewModel
import com.foodventors.personalfinancemktapp.ui.viewmodel.TransactionViewModelFactory
import com.foodventors.personalfinancemktapp.util.DateUtil
import kotlinx.coroutines.launch

/**
 * Dashboard screen displaying financial overview and recent transactions
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FinancialSummaryCard(
    title: String,
    amount: Double,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    backgroundColor: Color,
    contentColor: Color,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(containerColor = backgroundColor),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(RoundedCornerShape(24.dp))
                    .background(contentColor.copy(alpha = 0.2f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = title,
                    tint = contentColor,
                    modifier = Modifier.size(24.dp)
                )
            }
            
            Spacer(modifier = Modifier.height(8.dp))
            
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                color = contentColor
            )
            
            Spacer(modifier = Modifier.height(4.dp))
            
            Text(
                text = "$${String.format("%.2f", amount)}",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = contentColor
            )
        }
    }
}
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(
    navController: NavHostController,
    transactionViewModel: TransactionViewModel = viewModel(
        factory = TransactionViewModelFactory(
            FirebaseTransactionRepository(TransactionService()),
            TransactionService()
        )
    )
) {
    // Collect state from ViewModel
    val transactions by transactionViewModel.transactions.collectAsState()
    val transactionState by transactionViewModel.transactionState.collectAsState()
    val totalIncome by transactionViewModel.totalIncome.collectAsState()
    val totalExpenses by transactionViewModel.totalExpenses.collectAsState()
    val balance = totalIncome - totalExpenses
    
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    
    // Load data when the screen is first displayed
    LaunchedEffect(key1 = true) {
        transactionViewModel.loadTransactions()
        transactionViewModel.loadFinancialSummary()
    }
    
    // Handle transaction state changes
    LaunchedEffect(key1 = transactionState) {
        when (transactionState) {
            is TransactionState.Error -> {
                scope.launch {
                    snackbarHostState.showSnackbar(
                        message = (transactionState as TransactionState.Error).message
                    )
                }
                transactionViewModel.resetTransactionState()
            }
            else -> {}
        }
    }
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Dashboard") }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { navController.navigate(AppScreen.AddTransaction.route) }
            ) {
                Icon(Icons.Default.Add, contentDescription = "Add Transaction")
            }
        },
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
        ) {
            // Financial Overview Cards
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Income Card
                FinancialSummaryCard(
                    title = "Income",
                    amount = totalIncome,
                    icon = Icons.Default.KeyboardArrowUp,
                    backgroundColor = Color(0xFF4CAF50).copy(alpha = 0.2f),
                    contentColor = Color(0xFF4CAF50),
                    modifier = Modifier.weight(1f)
                )
                
                // Expenses Card
                FinancialSummaryCard(
                    title = "Expenses",
                    amount = totalExpenses,
                    icon = Icons.Default.KeyboardArrowDown,
                    backgroundColor = Color(0xFFF44336).copy(alpha = 0.2f),
                    contentColor = Color(0xFFF44336),
                    modifier = Modifier.weight(1f)
                )
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Balance Card
            FinancialSummaryCard(
                title = "Current Balance",
                amount = balance,
                icon = Icons.Default.Home,
                backgroundColor = MaterialTheme.colorScheme.primaryContainer,
                contentColor = MaterialTheme.colorScheme.primary,
                modifier = Modifier.fillMaxWidth()
            )
            
            Spacer(modifier = Modifier.height(24.dp))
            
            // Recent Transactions
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Recent Transactions",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
                
                androidx.compose.material3.TextButton(
                    onClick = { navController.navigate(AppScreen.TransactionList.route) }
                ) {
                    Text("View All")
                }
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            if (transactionState is TransactionState.Loading) {
                Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
            } else if (transactions.isEmpty()) {
                Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                    Text(
                        text = "No transactions found",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                    )
                }
            } else {
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(transactions.take(5)) { transaction ->
                        DashboardTransactionItem(transaction = transaction)
                    }
                }
            }
        }
    }
}

@Composable
fun DashboardTransactionItem(transaction: Transaction) {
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
                    .width(4.dp)
                    .height(40.dp)
                    .clip(RoundedCornerShape(4.dp))
                    .background(
                        if (transaction.type == TransactionType.INCOME) Color.Green else Color.Red
                    )
            )
            
            Spacer(modifier = Modifier.width(16.dp))
            
            // Transaction details
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = transaction.description,
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Medium
                )
                
                Text(
                    text = "${transaction.category.name} • ${DateUtil.formatDate(transaction.date)}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                )
            }
            
            // Amount
            Text(
                text = if (transaction.type == TransactionType.INCOME) "+$${String.format("%.2f", transaction.amount)}" 
                       else "-$${String.format("%.2f", transaction.amount)}",
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.Bold,
                color = if (transaction.type == TransactionType.INCOME) Color.Green else Color.Red
            )
        }
    }
}