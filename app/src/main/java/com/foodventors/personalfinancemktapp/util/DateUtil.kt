package com.foodventors.personalfinancemktapp.util

import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

/**
 * Utility class for date operations
 */
object DateUtil {
    private val defaultDateFormat = SimpleDateFormat("MMM dd, yyyy", Locale.getDefault())
    private val defaultTimeFormat = SimpleDateFormat("hh:mm a", Locale.getDefault())
    private val defaultDateTimeFormat = SimpleDateFormat("MMM dd, yyyy hh:mm a", Locale.getDefault())
    
    /**
     * Format timestamp to date string
     * @param timestamp Timestamp in milliseconds
     * @param format Optional date format
     * @return Formatted date string
     */
    fun formatDate(timestamp: Long, format: SimpleDateFormat = defaultDateFormat): String {
        return format.format(Date(timestamp))
    }
    
    /**
     * Format timestamp to time string
     * @param timestamp Timestamp in milliseconds
     * @return Formatted time string
     */
    fun formatTime(timestamp: Long): String {
        return defaultTimeFormat.format(Date(timestamp))
    }
    
    /**
     * Format timestamp to date and time string
     * @param timestamp Timestamp in milliseconds
     * @return Formatted date and time string
     */
    fun formatDateTime(timestamp: Long): String {
        return defaultDateTimeFormat.format(Date(timestamp))
    }
    
    /**
     * Get start of day timestamp
     * @param timestamp Timestamp in milliseconds
     * @return Start of day timestamp
     */
    fun getStartOfDay(timestamp: Long): Long {
        val calendar = Calendar.getInstance()
        calendar.timeInMillis = timestamp
        calendar.set(Calendar.HOUR_OF_DAY, 0)
        calendar.set(Calendar.MINUTE, 0)
        calendar.set(Calendar.SECOND, 0)
        calendar.set(Calendar.MILLISECOND, 0)
        return calendar.timeInMillis
    }
    
    /**
     * Get end of day timestamp
     * @param timestamp Timestamp in milliseconds
     * @return End of day timestamp
     */
    fun getEndOfDay(timestamp: Long): Long {
        val calendar = Calendar.getInstance()
        calendar.timeInMillis = timestamp
        calendar.set(Calendar.HOUR_OF_DAY, 23)
        calendar.set(Calendar.MINUTE, 59)
        calendar.set(Calendar.SECOND, 59)
        calendar.set(Calendar.MILLISECOND, 999)
        return calendar.timeInMillis
    }
    
    /**
     * Get start of month timestamp
     * @param timestamp Timestamp in milliseconds
     * @return Start of month timestamp
     */
    fun getStartOfMonth(timestamp: Long): Long {
        val calendar = Calendar.getInstance()
        calendar.timeInMillis = timestamp
        calendar.set(Calendar.DAY_OF_MONTH, 1)
        return getStartOfDay(calendar.timeInMillis)
    }
    
    /**
     * Get end of month timestamp
     * @param timestamp Timestamp in milliseconds
     * @return End of month timestamp
     */
    fun getEndOfMonth(timestamp: Long): Long {
        val calendar = Calendar.getInstance()
        calendar.timeInMillis = timestamp
        calendar.set(Calendar.DAY_OF_MONTH, calendar.getActualMaximum(Calendar.DAY_OF_MONTH))
        return getEndOfDay(calendar.timeInMillis)
    }
}