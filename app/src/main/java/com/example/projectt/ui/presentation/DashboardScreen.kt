package com.example.projectt.ui.presentation

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.projectt.ui.components.*
import com.example.projectt.ui.theme.*

@Composable
fun DashboardScreen() {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        item {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = "Dashboard Overview",
                    style = MaterialTheme.typography.displayMedium.copy(
                        color = if (isSystemInDarkTheme()) TextPrimary else TextPrimaryLight,
                        fontWeight = FontWeight.Bold
                    )
                )
                Text(
                    text = "Real-time ocean hazard monitoring and analytics",
                    style = MaterialTheme.typography.bodyLarge.copy(
                        color = if (isSystemInDarkTheme()) TextSecondary else TextSecondaryLight
                    )
                )
            }
        }

        item {
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                contentPadding = PaddingValues(horizontal = 4.dp)
            ) {
                items(
                    listOf(
                        Triple("156", "Total Reports", AccentBlue),
                        Triple("23", "Active Hazards", AccentRed),
                        Triple("8", "Active Hotspots", AccentPink),
                        Triple("89%", "System Confidence", AccentGreen)
                    )
                ) { (value, subtitle, color) ->
                    StatCard(
                        title = "",
                        value = value,
                        subtitle = subtitle,
                        accentColor = color,
                        modifier = Modifier.width(160.dp)
                    )
                }
            }
        }

        item {
            SectionCard(
                title = "Recent High-Priority Alerts",
                modifier = Modifier.fillMaxWidth()
            ) {
                Box(modifier = Modifier.fillMaxWidth()){
                    LazyColumn(
                        modifier = Modifier
                            .heightIn(max = 355.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        item {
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
                        }
                    }
                }
            }
        }

//        item {
//            SectionCard(
//                title = "Hazard Types Distribution",
//                modifier = Modifier.fillMaxWidth()
//            ) {
//                HazardTypeDonutChart()
//            }
//        }
    }
}