package com.example.projectt.ui.presentation

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.projectt.ui.components.*
import com.example.projectt.ui.theme.*

@Composable
fun AnalyticsScreen() {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        item {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = "Analytics & Reports",
                    style = MaterialTheme.typography.displayMedium.copy(
                        color = if (isSystemInDarkTheme()) TextPrimary else TextPrimaryLight,
                        fontWeight = FontWeight.Bold
                    )
                )
                Text(
                    text = "Comprehensive hazard analytics and system performance",
                    style = MaterialTheme.typography.bodyLarge.copy(
                        color = if (isSystemInDarkTheme()) TextSecondary else TextSecondaryLight
                    )
                )
            }
        }

        item {
            SectionCard(
                title = "Hazard Trends Over Time",
                modifier = Modifier.fillMaxWidth()
            ) {
                HazardTrendsOverTimeChart(

                )
            }
        }

        item {
            SectionCard(
                title = "Location-wise Frequency",
                modifier = Modifier.fillMaxWidth()
            ) {
                LocationWiseFrequencyChart()
            }
        }

        item {
            SectionCard(
                title = "System Performance Metrics",
                modifier = Modifier.fillMaxWidth()
            ) {
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    contentPadding = PaddingValues(horizontal = 4.dp)
                ) {
                    items(
                        listOf(
                            Triple("Processing Speed", "0.23 seconds avg", AccentCyan),
                            Triple("Accuracy", "94.7%", AccentGreen),
                            Triple("Coverage", "10,847 km coastline", AccentBlue),
                            Triple("Uptime", "99.9%", AccentGreen)
                        )
                    ) { (title, value, color) ->
                        PerformanceMetricCard(
                            title = title,
                            value = value,
                            accentColor = color,
                            modifier = Modifier.width(160.dp)
                        )
                    }
                }
            }
        }

        item {
            SectionCard(
                title = "Monthly Trend Analysis",
                modifier = Modifier.fillMaxWidth()
            ) {

                MonthlyTrendAnalysisChart(
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}