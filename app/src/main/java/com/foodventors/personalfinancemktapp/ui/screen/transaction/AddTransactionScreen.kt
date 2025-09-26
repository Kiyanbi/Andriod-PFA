package com.foodventors.personalfinancemktapp.ui.screen.transaction

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.foodventors.personalfinancemktapp.data.model.Transaction
import com.foodventors.personalfinancemktapp.data.model.TransactionCategory
import com.foodventors.personalfinancemktapp.data.model.TransactionType
import com.foodventors.personalfinancemktapp.data.repository.FirebaseTransactionRepository
import com.foodventors.personalfinancemktapp.data.service.TransactionService
import com.foodventors.personalfinancemktapp.ui.viewmodel.TransactionState
import com.foodventors.personalfinancemktapp.ui.viewmodel.TransactionViewModel
import com.foodventors.personalfinancemktapp.ui.viewmodel.TransactionViewModelFactory
import com.foodventors.personalfinancemktapp.util.DateUtil
import kotlinx.coroutines.launch
import java.util.UUID

/**
 * Screen for adding a new transaction
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddTransactionScreen(
    navController: NavController,
    transactionViewModel: TransactionViewModel = viewModel(
        factory = TransactionViewModelFactory(
            FirebaseTransactionRepository(TransactionService()),
            TransactionService()
        )
    )
) {
    var amount by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var transactionType by remember { mutableStateOf(TransactionType.EXPENSE) }
    var selectedCategory by remember { mutableStateOf<TransactionCategory?>(null) }
    var date by remember { mutableStateOf(System.currentTimeMillis()) }
    
    // For category dropdown and date picker
    var isExpanded by remember { mutableStateOf(false) }
    var showDatePicker by remember { mutableStateOf(false) }
    val datePickerState = rememberDatePickerState(initialSelectedDateMillis = date)
    
    // State management
    val transactionState by transactionViewModel.transactionState.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    
    // Handle transaction state changes
    LaunchedEffect(key1 = transactionState) {
        when (transactionState) {
            is TransactionState.Success -> {
                navController.popBackStack()
                transactionViewModel.resetTransactionState()
            }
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
    
    // Get appropriate categories based on transaction type
    val categories = when (transactionType) {
        TransactionType.INCOME -> listOf(
            TransactionCategory.SALARY,
            TransactionCategory.BUSINESS,
            TransactionCategory.INVESTMENT,
            TransactionCategory.GIFT,
            TransactionCategory.OTHER_INCOME
        )
        TransactionType.EXPENSE -> listOf(
            TransactionCategory.FOOD,
            TransactionCategory.HOUSING,
            TransactionCategory.TRANSPORTATION,
            TransactionCategory.UTILITIES,
            TransactionCategory.HEALTHCARE,
            TransactionCategory.ENTERTAINMENT,
            TransactionCategory.EDUCATION,
            TransactionCategory.SHOPPING,
            TransactionCategory.PERSONAL_CARE,
            TransactionCategory.DEBT,
            TransactionCategory.SAVINGS,
            TransactionCategory.OTHER_EXPENSE
        )
    }
    
    // Date picker dialog
    if (showDatePicker) {
        DatePickerDialog(
            onDismissRequest = { showDatePicker = false },
            confirmButton = {
                TextButton(onClick = {
                    datePickerState.selectedDateMillis?.let {
                        date = it
                    }
                    showDatePicker = false
                }) {
                    Text("Confirm")
                }
            },
            dismissButton = {
                TextButton(onClick = { showDatePicker = false }) {
                    Text("Cancel")
                }
            }
        ) {
            DatePicker(state = datePickerState)
        }
    }
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Add Transaction") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        },
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Transaction Type Selector
            Text(
                text = "Transaction Type",
                style = MaterialTheme.typography.bodyLarge,
                modifier = Modifier.align(Alignment.Start)
            )
            
            Spacer(modifier = Modifier.height(8.dp))
            
            SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                SegmentedButton(
                    selected = transactionType == TransactionType.EXPENSE,
                    onClick = { transactionType = TransactionType.EXPENSE },
                    shape = SegmentedButtonDefaults.itemShape(
                        index = 0,
                        count = 2
                    )
                ) {
                    Text("Expense")
                }
                SegmentedButton(
                    selected = transactionType == TransactionType.INCOME,
                    onClick = { transactionType = TransactionType.INCOME },
                    shape = SegmentedButtonDefaults.itemShape(
                        index = 1,
                        count = 2
                    )
                ) {
                    Text("Income")
                }
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Amount
            OutlinedTextField(
                value = amount,
                onValueChange = { amount = it },
                label = { Text("Amount") },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Decimal,
                    imeAction = ImeAction.Next
                ),
                prefix = { Text("$") }
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Category
            ExposedDropdownMenuBox(
                expanded = isExpanded,
                onExpandedChange = { isExpanded = it },
                modifier = Modifier.fillMaxWidth()
            ) {
                OutlinedTextField(
                    value = selectedCategory?.name?.replace('_', ' ') ?: "",
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Category") },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = isExpanded) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .menuAnchor()
                )
                
                ExposedDropdownMenu(
                    expanded = isExpanded,
                    onDismissRequest = { isExpanded = false }
                ) {
                    categories.forEach { category ->
                        DropdownMenuItem(
                            text = { Text(category.name.replace('_', ' ')) },
                            onClick = {
                                selectedCategory = category
                                isExpanded = false
                            }
                        )
                    }
                }
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Description
            OutlinedTextField(
                value = description,
                onValueChange = { description = it },
                label = { Text("Description") },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Text,
                    imeAction = ImeAction.Next
                )
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Date
            OutlinedTextField(
                value = DateUtil.formatDate(date),
                onValueChange = {},
                label = { Text("Date") },
                modifier = Modifier.fillMaxWidth(),
                readOnly = true,
                trailingIcon = {
                    IconButton(onClick = { showDatePicker = true }) {
                        Icon(Icons.Default.DateRange, contentDescription = "Select Date")
                    }
                }
            )
            
            Spacer(modifier = Modifier.height(32.dp))
            
            // Save Button
            Box(modifier = Modifier.fillMaxWidth()) {
                Button(
                    onClick = {
                        // Validate input
                        if (amount.isBlank() || selectedCategory == null) {
                            scope.launch {
                                snackbarHostState.showSnackbar("Please fill in all required fields")
                            }
                            return@Button
                        }
                        
                        // Parse amount
                        val amountValue = amount.toDoubleOrNull()
                        if (amountValue == null || amountValue <= 0) {
                            scope.launch {
                                snackbarHostState.showSnackbar("Please enter a valid amount")
                            }
                            return@Button
                        }
                        
                        // Create transaction object
                        val transaction = Transaction(
                            id = UUID.randomUUID().toString(),
                            userId = "", // Will be set by the service
                            amount = amountValue,
                            type = transactionType,
                            category = selectedCategory!!,
                            description = description,
                            date = date,
                            createdAt = System.currentTimeMillis(),
                            updatedAt = System.currentTimeMillis()
                        )
                        
                        // Save transaction
                        transactionViewModel.addTransaction(transaction)
                    },
                    modifier = Modifier.fillMaxWidth(),
                    enabled = transactionState !is TransactionState.Loading
                ) {
                    Text("Save Transaction")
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