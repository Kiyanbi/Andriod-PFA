package com.foodventors.personalfinancemktapp.ui.screen.dashboard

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
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.foodventors.personalfinancemktapp.data.model.Transaction
import com.foodventors.personalfinancemktapp.data.model.TransactionCategory
import com.foodventors.personalfinancemktapp.data.model.TransactionType
import com.foodventors.personalfinancemktapp.util.DateUtil

/**
 * Composable for displaying a transaction item in a list
 */
@Composable
fun TransactionItem(transaction: Transaction) {
    val categoryColor = when(transaction.category) {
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
        TransactionCategory.SALARY -> Color(0xFF4CAF50)
        TransactionCategory.BUSINESS -> Color(0xFF3F51B5)
        TransactionCategory.INVESTMENT -> Color(0xFF8BC34A)
        TransactionCategory.GIFT -> Color(0xFFFF9800)
        else -> Color(0xFF9E9E9E)
    }
    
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
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(categoryColor),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = transaction.category.name.first().toString(),
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
            }
            
            Spacer(modifier = Modifier.width(16.dp))
            
            // Transaction details
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = transaction.description,
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Bold
                )
                
                Text(
                    text = transaction.category.name.replace('_', ' '),
                    style = MaterialTheme.typography.bodyMedium
                )
                
                Text(
                    text = DateUtil.formatDate(transaction.date),
                    style = MaterialTheme.typography.bodySmall
                )
            }
            
            // Amount
            Text(
                text = if (transaction.type == TransactionType.INCOME) "+$${transaction.amount}" else "-$${transaction.amount}",
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.Bold,
                color = if (transaction.type == TransactionType.INCOME) Color(0xFF4CAF50) else Color(0xFFF44336),
                textAlign = TextAlign.End
            )
        }
    }
}