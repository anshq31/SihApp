package com.example.projectt.utils

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Analytics
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.PieChart
import androidx.compose.material.icons.filled.Warning
import androidx.compose.ui.graphics.vector.ImageVector

enum class MainScreen(val icon: ImageVector, val label: String) {
    DASHBOARD(Icons.Default.Dashboard, "Dashboard"),
    HOTSPOT(Icons.Default.LocationOn, "Hotspots"),
    ALERTS(Icons.Default.Warning, "Alerts"),
//    ANALYTICS(Icons.Default.Analytics, "Analytics"),
    SosScreen(Icons.Default.Warning, "SOS")
}