package com.example.projectt.ui.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.shape.CircleShape


import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.projectt.ui.theme.*
import com.example.projectt.utils.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScaffold() {
    var selectedScreen by remember { mutableStateOf(MainScreen.DASHBOARD) }

    ProjecttTheme {
        Scaffold(
            containerColor = if (isSystemInDarkTheme()) DarkBackground else LightBackground,
            topBar = {
                TopAppBar(
                    title = {
                        if (selectedScreen == MainScreen.DASHBOARD){
                            Text(
                                text = "Dashboard",
                                style = MaterialTheme.typography.headlineSmall.copy(
                                    color = if (isSystemInDarkTheme()) TextPrimary else TextPrimaryLight,
                                    fontWeight = FontWeight.Bold
                                )
                            )

                        }else if(selectedScreen == MainScreen.HOTSPOT){
                            Text(
                                text = "Hotspots",
                                style = MaterialTheme.typography.headlineSmall.copy(
                                    color = if (isSystemInDarkTheme()) TextPrimary else TextPrimaryLight,
                                    fontWeight = FontWeight.Bold
                                )
                            )
                        }else if(selectedScreen == MainScreen.ALERTS){
                            Text(
                                text = "Alerts",
                                style = MaterialTheme.typography.headlineSmall.copy(
                                    color = if (isSystemInDarkTheme()) TextPrimary else TextPrimaryLight,
                                    fontWeight = FontWeight.Bold
                                )
                            )
                        }
//                        else if(selectedScreen == MainScreen.ANALYTICS){
//                            Text(
//                                text = "Analytics",
//                                style = MaterialTheme.typography.headlineSmall.copy(
//                                    color = if (isSystemInDarkTheme()) TextPrimary else TextPrimaryLight,
//                                    fontWeight = FontWeight.Bold
//                                )
//                            )
//                        }
                        else if(selectedScreen == MainScreen.SosScreen){
                            Text(
                                text = "SOS",
                                style = MaterialTheme.typography.headlineSmall.copy(
                                    color = if (isSystemInDarkTheme()) TextPrimary else TextPrimaryLight,
                                    fontWeight = FontWeight.Bold
                                )
                            )
                        }
                    },

                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = if (isSystemInDarkTheme()) DarkBackground else LightBackground
                    )
                )
            },
            bottomBar = {
                PremiumBottomBar(
                    selectedScreen = selectedScreen,
                    onScreenSelected = { selectedScreen = it },
                    onFabClick = { /* Handle FAB click here */ }
                )
            },
        ) { paddingValues ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
            ) {
                when (selectedScreen) {
                    MainScreen.DASHBOARD -> DashboardScreen()
                    MainScreen.HOTSPOT -> HotspotScreen()
                    MainScreen.ALERTS -> AlertScreen()
//                    MainScreen.ANALYTICS -> AnalyticsScreen()
                    MainScreen.SosScreen -> SosScreen()
                }
            }
        }
    }
}