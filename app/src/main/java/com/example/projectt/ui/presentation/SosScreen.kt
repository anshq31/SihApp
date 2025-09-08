package com.example.projectt.ui.presentation

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.Image
import com.example.projectt.R
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.CornerSize
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.projectt.ui.components.SectionCard
import com.example.projectt.ui.theme.AccentBlue
import com.example.projectt.ui.theme.CardBackground
import com.example.projectt.ui.theme.PremiumShapes
import com.example.projectt.ui.theme.TextPrimary
import com.example.projectt.ui.theme.TextPrimaryLight
import com.example.projectt.ui.theme.TextSecondary
import com.example.projectt.ui.theme.TextSecondaryLight
import androidx.core.net.toUri


@Composable
fun SosScreen(emergencyNumber : String = "112") {
    val isDarkTheme = isSystemInDarkTheme()
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(if(isDarkTheme) MaterialTheme.colorScheme.background else MaterialTheme.colorScheme.background)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp, Alignment.Top),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Header + Subtitle
        Text(
            text = "Emergency SOS",
            style = MaterialTheme.typography.displayMedium.copy(
                color = if (isDarkTheme) TextPrimary else TextPrimaryLight,
                fontWeight = FontWeight.Bold
            )
        )
        Text(
            text = "Your safety is our priority. Add your emergency contact for instant support.",
            style = MaterialTheme.typography.bodyLarge.copy(
                color = if (isDarkTheme) TextSecondary else TextSecondaryLight
            )
        )

        // Add Contact Section (minimal, as per your specs)
        SectionCard(title = "Add Emergency Contact", modifier = Modifier.fillMaxWidth()) {
            Button(
                onClick = { /* Navigation to add contact screen or dialog */ },
                colors = ButtonDefaults.buttonColors(
                    containerColor = AccentBlue
                ),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Add Contact", color = Color.White)
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        // Dummy Phone Person Image
        Box(
            modifier = Modifier.size(180.dp),
            contentAlignment = Alignment.Center
        ) {
            // Use your existing image resource for the figure here
//            Image(
//                painter = painterResource(id = R.drawable.gojo ),
//                contentDescription = null,
//                modifier = Modifier.size(170.dp)
//            )
            Icon(
                imageVector = Icons.Default.Person,
                contentDescription = "Person",
                tint = CardBackground,
                modifier = Modifier.size(170.dp)
            )
        }

        Spacer(modifier = Modifier.height(32.dp))

        // Circular SOS Button
        Button(
            onClick = {
                val  intent = Intent(Intent.ACTION_CALL, "tel:$emergencyNumber".toUri())
                context.startActivity(intent)
            },
            shape = CircleShape,
            colors = ButtonDefaults.buttonColors(containerColor = Color.Red),
            modifier = Modifier
                .size(100.dp)
                .shadow(10.dp, CircleShape)
        ) {
            Icon(
                imageVector = Icons.Default.Call,
                contentDescription = "SOS",
                tint = Color.White,
                modifier = Modifier.size(50.dp)
            )
        }

    }
}

