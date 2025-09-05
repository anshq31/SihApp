package com.example.projectt.ui.presentation

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.projectt.ui.components.*
import com.example.projectt.ui.theme.*

@Composable
fun AlertScreen() {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        item {
            Text(
                text = "Alert System",
                style = MaterialTheme.typography.displayMedium.copy(
                    color = if (isSystemInDarkTheme()) TextPrimary else TextPrimaryLight,
                    fontWeight = FontWeight.Bold
                )
            )
        }

        item {
            SectionCard(
                title = "Filter Alerts",
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "Urgency Level",
                            style = MaterialTheme.typography.titleSmall.copy(
                                color = if (isSystemInDarkTheme()) TextPrimary else TextPrimaryLight
                            )
                        )
                        FilterDropdown(
                            label = "Urgency Level",
                            selectedValue = "All Levels"
                        )
                    }

                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "Hazard Type",
                            style = MaterialTheme.typography.titleSmall.copy(
                                color = if (isSystemInDarkTheme()) TextPrimary else TextPrimaryLight
                            )
                        )
                        FilterDropdown(
                            label = "Hazard Type",
                            selectedValue = "All Types"
                        )
                    }
                }
            }
        }

        item {
            SectionCard(
                title = "Active Alerts",
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                    AlertItem(
                        title = "Tsunami",
                        location = "Chennai Coast",
                        time = "02:30 pm",
                        description = "Massive waves hitting Chennai coast. Immediate evacuation required!",
                        severity = "HIGH",
                        confidence = "95%",
                        accentColor = StatusHigh
                    )

                    AlertItem(
                        title = "Storm Surge",
                        location = "Kochi Harbor",
                        time = "12:45 pm",
                        description = "Storm surge warning issued. All vessels return to port immediately",
                        severity = "HIGH",
                        confidence = "88%",
                        accentColor = StatusHigh
                    )

                    AlertItem(
                        title = "High Waves",
                        location = "Paradip Port",
                        time = "11:20 am",
                        description = "High waves making navigation dangerous",
                        severity = "MEDIUM",
                        confidence = "83%",
                        accentColor = StatusMedium
                    )

                    AlertItem(
                        title = "Swell Surge",
                        location = "Mumbai Coast",
                        time = "09:15 am",
                        description = "Moderate swell surge detected, monitor conditions",
                        severity = "LOW",
                        confidence = "76%",
                        accentColor = StatusLow
                    )

                    AlertItem(
                        title = "High Waves",
                        location = "Goa Beach",
                        time = "08:30 am",
                        description = "Elevated wave heights affecting coastal activities",
                        severity = "MEDIUM",
                        confidence = "82%",
                        accentColor = StatusMedium
                    )
                }
            }
        }
    }
}