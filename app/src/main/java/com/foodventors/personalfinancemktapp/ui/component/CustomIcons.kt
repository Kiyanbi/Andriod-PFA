package com.foodventors.personalfinancemktapp.ui.component

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.materialIcon
import androidx.compose.material.icons.materialPath
import androidx.compose.ui.graphics.vector.ImageVector

/**
 * Custom icons for the application
 */
object CustomIcons {
    val PieChart: ImageVector
        get() {
            if (_pieChart != null) {
                return _pieChart!!
            }
            _pieChart = materialIcon(name = "Custom.PieChart") {
                materialPath {
                    // Simple pie chart shape
                    moveTo(12.0f, 2.0f)
                    arcTo(10.0f, 10.0f, 0.0f, false, true, 22.0f, 12.0f)
                    lineTo(12.0f, 12.0f)
                    close()
                    
                    // Add a slice
                    moveTo(12.0f, 12.0f)
                    lineTo(12.0f, 22.0f)
                    arcTo(10.0f, 10.0f, 0.0f, false, true, 2.0f, 12.0f)
                    lineTo(12.0f, 12.0f)
                    close()
                }
            }
            return _pieChart!!
        }
    private var _pieChart: ImageVector? = null
}