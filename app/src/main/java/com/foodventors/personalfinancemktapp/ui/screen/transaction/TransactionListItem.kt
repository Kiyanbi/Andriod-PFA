package com.foodventors.personalfinancemktapp.ui.screen.transaction

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.foodventors.personalfinancemktapp.data.model.Transaction
import com.foodventors.personalfinancemktapp.data.model.TransactionType
import com.foodventors.personalfinancemktapp.util.DateUtil

/**
 * Displays a single transaction item in the transaction list
 * @param transaction The transaction to display
 * @param onDeleteClick Callback when delete is requested
 */
@Composable
fun TransactionListItem(
    transaction: Transaction,
    onDeleteClick: () -> Unit = {}
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Category indicator
            val categoryColor = when (transaction.category) {
                // Income categories
                com.foodventors.personalfinancemktapp.data.model.TransactionCategory.SALARY -> Color(0xFF4CAF50)
                com.foodventors.personalfinancemktapp.data.model.TransactionCategory.BUSINESS -> Color(0xFF8BC34A)
                com.foodventors.personalfinancemktapp.data.model.TransactionCategory.INVESTMENT -> Color(0xFFCDDC39)
                com.foodventors.personalfinancemktapp.data.model.TransactionCategory.OTHER_INCOME -> Color(0xFFFFEB3B)
                
                // Expense categories
                com.foodventors.personalfinancemktapp.data.model.TransactionCategory.FOOD -> Color(0xFFF44336)
                com.foodventors.personalfinancemktapp.data.model.TransactionCategory.TRANSPORTATION -> Color(0xFFE91E63)
                com.foodventors.personalfinancemktapp.data.model.TransactionCategory.HOUSING -> Color(0xFF9C27B0)
                com.foodventors.personalfinancemktapp.data.model.TransactionCategory.UTILITIES -> Color(0xFF673AB7)
                com.foodventors.personalfinancemktapp.data.model.TransactionCategory.HEALTHCARE -> Color(0xFF3F51B5)
                com.foodventors.personalfinancemktapp.data.model.TransactionCategory.ENTERTAINMENT -> Color(0xFF2196F3)
                com.foodventors.personalfinancemktapp.data.model.TransactionCategory.EDUCATION -> Color(0xFF03A9F4)
                com.foodventors.personalfinancemktapp.data.model.TransactionCategory.SHOPPING -> Color(0xFF00BCD4)
                com.foodventors.personalfinancemktapp.data.model.TransactionCategory.PERSONAL_CARE -> Color(0xFF009688)
                com.foodventors.personalfinancemktapp.data.model.TransactionCategory.DEBT -> Color(0xFF795548)
                com.foodventors.personalfinancemktapp.data.model.TransactionCategory.SAVINGS -> Color(0xFF607D8B)
                com.foodventors.personalfinancemktapp.data.model.TransactionCategory.GIFT -> Color(0xFF9E9E9E)
                com.foodventors.personalfinancemktapp.data.model.TransactionCategory.OTHER_EXPENSE -> Color(0xFF795548)
            }
            
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(categoryColor.copy(alpha = 0.2f)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = transaction.category.name.first().toString(),
                    color = categoryColor,
                    fontWeight = FontWeight.Bold
                )
            }
            
            Spacer(modifier = Modifier.width(16.dp))
            
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = transaction.description,
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.SemiBold
                )
                
                Text(
                    text = transaction.category.name.replace('_', ' '),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                )
                
                Text(
                    text = DateUtil.formatDate(transaction.date ?: System.currentTimeMillis()),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f)
                )
            }
            
            Column(
                horizontalAlignment = Alignment.End
            ) {
                Text(
                    text = if (transaction.type == TransactionType.INCOME) "+$${String.format("%.2f", transaction.amount)}" 
                           else "-$${String.format("%.2f", transaction.amount)}",
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Bold,
                    color = if (transaction.type == TransactionType.INCOME) Color(0xFF4CAF50) else Color(0xFFF44336)
                )
                
                IconButton(
                    onClick = onDeleteClick,
                    modifier = Modifier.size(24.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Delete,
                        contentDescription = "Delete Transaction",
                        tint = MaterialTheme.colorScheme.error.copy(alpha = 0.7f)
                    )
                }
            }
        }
    }
}