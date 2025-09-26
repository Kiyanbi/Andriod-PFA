package com.foodventors.personalfinancemktapp.ui.screen.transaction

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.foodventors.personalfinancemktapp.data.model.Transaction
import com.foodventors.personalfinancemktapp.data.repository.FirebaseTransactionRepository
import com.foodventors.personalfinancemktapp.data.service.TransactionService
import com.foodventors.personalfinancemktapp.navigation.AppScreen
import com.foodventors.personalfinancemktapp.ui.viewmodel.TransactionState
import com.foodventors.personalfinancemktapp.ui.viewmodel.TransactionViewModel
import kotlinx.coroutines.launch

/**
 * Screen displaying a list of transactions
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TransactionListScreen(
    navController: NavHostController = rememberNavController(),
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
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    
    // Load transactions when the screen is first displayed
    LaunchedEffect(key1 = true) {
        transactionViewModel.loadTransactions()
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
                title = { Text("Transactions") }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { 
                    navController.navigate(AppScreen.AddTransaction.route)
                }
            ) {
                Icon(Icons.Default.Add, contentDescription = "Add Transaction")
            }
        },
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { innerPadding ->
        Box(modifier = Modifier
            .fillMaxSize()
            .padding(innerPadding)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp)
            ) {
                Text(
                    text = "All Transactions",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(vertical = 16.dp)
                )
                
                if (transactions.isEmpty() && transactionState !is TransactionState.Loading) {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "No transactions found",
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                        )
                    }
                } else {
                    LazyColumn(
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        items(transactions) { transaction ->
                            TransactionListItem(
                                transaction = transaction,
                                onDeleteClick = {
                                    transactionViewModel.deleteTransaction(transaction.id)
                                }
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                        }
                    }
                }
            }
            
            // Show loading indicator
            if (transactionState is TransactionState.Loading) {
                CircularProgressIndicator(
                    modifier = Modifier.align(Alignment.Center)
                )
            }
        }
    }
}
}