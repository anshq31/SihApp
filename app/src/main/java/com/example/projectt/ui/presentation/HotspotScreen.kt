package com.example.projectt.ui.presentation

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.projectt.ui.components.*
import com.example.projectt.ui.theme.*
import kotlin.random.Random

@Composable
fun HotspotScreen() {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        item {
            Text(
                text = "Hotspot Visualization",
                style = MaterialTheme.typography.displayMedium.copy(
                    color = if (isSystemInDarkTheme()) TextPrimary else TextPrimaryLight,
                    fontWeight = FontWeight.Bold
                )
            )
        }

        item {
            SectionCard(
                title = "Risk Hotspot Map",
                modifier = Modifier.fillMaxWidth()
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(300.dp)
                        .background(
                            if (isSystemInDarkTheme()) Color(0xFF2A3F3F) else Color(0xFFE0F2F1),
                            PremiumShapes.medium
                        )
                ) {
                    // Simulated hotspot visualization
                    Canvas(modifier = Modifier.fillMaxSize()) {
                        val hotspots = listOf(
                            Triple(0.3f, 0.2f, StatusHigh),
                            Triple(0.7f, 0.3f, StatusMedium),
                            Triple(0.4f, 0.6f, StatusMedium),
                            Triple(0.2f, 0.8f, StatusHigh),
                            Triple(0.8f, 0.7f, StatusLow)
                        )

                        hotspots.forEach { (x, y, color) ->
                            drawCircle(
                                color = color,
                                radius = 20f,
                                center = Offset(size.width * x, size.height * y)
                            )
                            // Add a number inside each circle
                            drawCircle(
                                color = Color.White,
                                radius = 12f,
                                center = Offset(size.width * x, size.height * y)
                            )
                        }
                    }

                    // Overlay numbers on hotspots
                    listOf(
                        Triple(0.3f, 0.2f, "6"),
                        Triple(0.7f, 0.3f, "3"),
                        Triple(0.4f, 0.6f, "3"),
                        Triple(0.2f, 0.8f, "4"),
                        Triple(0.8f, 0.7f, "2")
                    ).forEach { (x, y, number) ->
                        Box(
                            modifier = Modifier
                                .offset(
                                    x = (300.dp * x) - 8.dp,
                                    y = (300.dp * y) - 8.dp
                                )
                                .size(16.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = number,
                                style = MaterialTheme.typography.labelSmall.copy(
                                    color = Color.Black,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 10.sp
                                )
                            )
                        }
                    }
                }
            }
        }

        item {
            SectionCard(
                title = "Risk Level Legend",
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    HazardLegendItem(color = StatusHigh, label = "High Risk")
                    HazardLegendItem(color = StatusMedium, label = "Medium Risk")
                    HazardLegendItem(color = StatusLow, label = "Low Risk")
                }
            }
        }

        item {
            SectionCard(
                title = "Active Hotspot Details",
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Card(
                        colors = CardDefaults.cardColors(
                            containerColor = if (isSystemInDarkTheme()) SurfaceDark else SurfaceLight
                        ),
                        shape = PremiumShapes.small
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(12.dp)
                                        .background(StatusHigh, CircleShape)
                                )
                                Text(
                                    text = "Chennai Coast - 6 incidents",
                                    style = MaterialTheme.typography.titleMedium.copy(
                                        color = if (isSystemInDarkTheme()) TextPrimary else TextPrimaryLight
                                    )
                                )
                            }
                            Text(
                                text = "Critical tsunami risk area with recent seismic activity",
                                style = MaterialTheme.typography.bodySmall.copy(
                                    color = if (isSystemInDarkTheme()) TextSecondary else TextSecondaryLight
                                )
                            )
                        }
                    }

                    Card(
                        colors = CardDefaults.cardColors(
                            containerColor = if (isSystemInDarkTheme()) SurfaceDark else SurfaceLight
                        ),
                        shape = PremiumShapes.small
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(12.dp)
                                        .background(StatusHigh, CircleShape)
                                )
                                Text(
                                    text = "Paradip Port - 4 incidents",
                                    style = MaterialTheme.typography.titleMedium.copy(
                                        color = if (isSystemInDarkTheme()) TextPrimary else TextPrimaryLight
                                    )
                                )
                            }
                            Text(
                                text = "High wave activity affecting shipping operations",
                                style = MaterialTheme.typography.bodySmall.copy(
                                    color = if (isSystemInDarkTheme()) TextSecondary else TextSecondaryLight
                                )
                            )
                        }
                    }
                }
            }
        }
    }
}