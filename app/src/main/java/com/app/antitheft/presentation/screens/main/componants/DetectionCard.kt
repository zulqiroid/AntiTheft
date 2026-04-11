package com.app.antitheft.presentation.screens.main.componants

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.material3.SwitchDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.*
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.app.antitheft.presentation.theme.AntiTheftTheme

@Composable
fun DetectionCard(
    title: String,
    description: String,
    isEnabled: Boolean,
     onToggle: (Boolean) -> Unit,
    icon: @Composable () -> Unit
) {

    val isActive = isEnabled

    val backgroundBrush = if (isActive) {
        Brush.linearGradient(
            colors = listOf(
                Color(0xFF00188B),
                Color(0xFF1E2235)
            )
        )
    } else {
        Brush.linearGradient(
            colors = listOf(
                Color(0xFF1E1E1E),
                Color(0xFF2A2A2A)
            )
        )
    }

    Card(
        modifier = Modifier
            .fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color.Transparent)
    ) {
        Box(
            modifier = Modifier
                .background(backgroundBrush)
                .padding(20.dp)
        ) {

            Column {

                // Top Row (Icon + Switch + Status)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Top
                ) {

                    // Icon container
                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(if (isEnabled){
                                MaterialTheme.colorScheme.primary
                            }else{
                                MaterialTheme.colorScheme.secondary
                            }
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        icon()
                    }

                    Column(horizontalAlignment = Alignment.End) {

                        Switch(
                            checked = isEnabled,
                            onCheckedChange = { onToggle(it) },
                            colors = SwitchDefaults.colors(
                                checkedThumbColor = Color.White,
                                checkedTrackColor = MaterialTheme.colorScheme.primary,
                                uncheckedThumbColor = Color.LightGray,
                                uncheckedTrackColor = Color.DarkGray
                            )
                        )

                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                // Title
                Text(
                    text = title,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color.White
                )

                Spacer(modifier = Modifier.height(6.dp))

                // Description
                Text(
                    text = description,
                    fontSize = 14.sp,
                    color = Color(0xFFB0B0B0),
                    lineHeight = 20.sp
                )
            }
        }
    }
}


@Preview
@Composable
fun PreviewScreen(){
    AntiTheftTheme {
        DetectionCard(
            title = "Pocket Detection",
            description = "Triggers when device is removed from pocket",
            isEnabled = true,
            onToggle = { /* toggle logic */ },
            icon = {
                Text("✂️") // replace with Icon()
            }
        )
    }
}