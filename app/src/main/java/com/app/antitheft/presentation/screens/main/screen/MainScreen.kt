package com.app.antitheft.presentation.screens.main.screen

import android.Manifest
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
 import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ContentCut
import androidx.compose.material.icons.filled.Power
import androidx.compose.material.icons.filled.Vibration
 import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.app.antitheft.R
import com.app.antitheft.presentation.componants.BackgroundImageWithFilter
import com.app.antitheft.presentation.screens.main.componants.DetectionCard
import com.app.antitheft.presentation.screens.main.events.MainScreenEvents
import com.app.antitheft.presentation.screens.main.viewModels.MainViewModel
import com.app.antitheft.presentation.theme.AntiTheftTheme
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun MainScreen(
    viewModel: MainViewModel = koinViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    val notificationPermissionLauncher =
        rememberLauncherForActivityResult(
            contract = ActivityResultContracts.RequestPermission(),
            onResult = {}
        )
    LaunchedEffect(Unit) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            notificationPermissionLauncher.launch(
                Manifest.permission.POST_NOTIFICATIONS
            )
        }
    }

    Scaffold {
        BackgroundImageWithFilter()
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(it),
        ) {
            Box(
                modifier = Modifier.fillMaxWidth().weight(0.7f),
                contentAlignment = Alignment.Center
            ){
                Image(
                    painter = painterResource(R.drawable.ic_logo), // 👈 put your generated logo here
                    contentDescription = "App Logo",
                    modifier = Modifier
                        .size(150.dp)
                        .clip(CircleShape)
                )
            }
            Column(
                modifier = Modifier.weight(1.3f).padding(horizontal = 15.dp),
                verticalArrangement = Arrangement.spacedBy(15.dp),
                horizontalAlignment = Alignment.Start
            ) {
                Text(
                    text = "TRIGGER SOURCE",
                    style = MaterialTheme.typography.titleMedium,
                    fontFamily = FontFamily.SansSerif,
                    fontWeight = FontWeight.Bold
                )
                Column(
                    modifier = Modifier.verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    horizontalAlignment = Alignment.Start
                ) {
                    DetectionCard(
                        title = "Pocket Detection",
                        description = "Triggers when device is removed from pocket",
                        isEnabled = uiState.isPocketEnabled,
                        onToggle = {
                            viewModel.onEvent(
                                MainScreenEvents.OnPocketButtonClicked
                            )
                        },
                        icon = {
                            Icon(
                                imageVector = Icons.Default.ContentCut,
                                contentDescription = null,
                                tint = if (uiState.isPocketEnabled){
                                    MaterialTheme.colorScheme.onPrimary
                                }else{
                                    MaterialTheme.colorScheme.onSecondary
                                }
                            )
                        }
                    )
                    DetectionCard(
                        title = "Charger Detection",
                        description = "Triggers when charger is unplugged from the device",
                        isEnabled = uiState.isChargerEnabled,
                        onToggle = {
                            viewModel.onEvent(
                                MainScreenEvents.OnChargerButtonClicked
                            )
                        },
                        icon = {
                            Icon(
                                imageVector = Icons.Default.Power,
                                contentDescription = null,
                                tint = if (uiState.isChargerEnabled){
                                    MaterialTheme.colorScheme.onPrimary
                                }else{
                                    MaterialTheme.colorScheme.onSecondary
                                }
                            )
                        }
                    )

                    DetectionCard(
                        title = "Motion Detection",
                        description = "Triggers when device movement is detected",
                        isEnabled = uiState.isMotionEnabled,
                        onToggle = {
                            viewModel.onEvent(
                                MainScreenEvents.OnMotionButtonClicked
                            )
                        },
                        icon = {
                            Icon(
                                imageVector = Icons.Default.Vibration,
                                contentDescription = null,
                                tint = if (uiState.isMotionEnabled){
                                    MaterialTheme.colorScheme.onPrimary
                                }else{
                                    MaterialTheme.colorScheme.onSecondary
                                }
                            )
                        }
                    )
                }
            }
        }
    }
}
