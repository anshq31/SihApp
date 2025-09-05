package com.example.projectt.utils

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.example.projectt.ui.theme.AccentBlue
import com.example.projectt.ui.theme.SurfaceDark
import com.example.projectt.ui.theme.TextSecondary

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.ui.unit.dp
import androidx.compose.ui.Alignment
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.Icon

@Composable
fun PremiumBottomBar(
    selectedScreen: MainScreen,
    onScreenSelected: (MainScreen) -> Unit,
    onFabClick: () -> Unit = {}
) {
    NavigationBar(containerColor = SurfaceDark) {
        val screens = MainScreen.values()
        screens.take(2).forEach { screen ->
            NavigationBarItem(
                selected = selectedScreen == screen,
                onClick = { onScreenSelected(screen) },
                icon = {
                    Icon(
                        screen.icon,
                        contentDescription = screen.label,
                        tint = if (selectedScreen == screen) AccentBlue else TextSecondary
                    )
                },
                label = {
                    Text(screen.label, color = if (selectedScreen == screen) AccentBlue else TextSecondary)
                },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = AccentBlue,
                    unselectedIconColor = TextSecondary
                )
            )
        }
        Spacer(modifier = Modifier.width(12.dp))
        FloatingActionButton(
            onClick = onFabClick,
            containerColor = AccentBlue,
            shape = CircleShape,
            modifier = Modifier.size(56.dp),
            elevation = FloatingActionButtonDefaults.elevation(
                defaultElevation = 6.dp,
                pressedElevation = 12.dp,
                hoveredElevation = 8.dp,
                focusedElevation = 8.dp
            )
        ) {
            Icon(
                imageVector = androidx.compose.material.icons.Icons.Default.Add,
                contentDescription = "Add Report",
                tint = Color.White
            )
        }
        Spacer(Modifier.width(12.dp))
        screens.drop(2).forEach { screen ->
            NavigationBarItem(
                selected = selectedScreen == screen,
                onClick = { onScreenSelected(screen) },
                icon = {
                    Icon(
                        screen.icon,
                        contentDescription = screen.label,
                        tint = if (selectedScreen == screen) AccentBlue else TextSecondary
                    )
                },
                label = {
                    Text(screen.label, color = if (selectedScreen == screen) AccentBlue else TextSecondary)
                },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = AccentBlue,
                    unselectedIconColor = TextSecondary
                )
            )
        }
    }
}
