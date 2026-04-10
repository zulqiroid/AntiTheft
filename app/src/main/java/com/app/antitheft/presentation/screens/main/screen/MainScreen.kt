package com.app.antitheft.presentation.screens.main.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.app.antitheft.presentation.screens.main.events.MainScreenEvents
import com.app.antitheft.presentation.screens.main.viewModels.MainViewModel
import com.app.antitheft.presentation.theme.AntiTheftTheme
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun MainScreen(
    viewModel: MainViewModel = koinViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Scaffold {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(it),
            contentAlignment = Alignment.Center
        ) {
            Column(
                verticalArrangement = Arrangement.spacedBy(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
                ) {
                Text(text = "Anti-Theft App")

                Button(onClick = {
                    viewModel.onEvent(
                        MainScreenEvents.OnPocketButtonClicked
                    )
                }) {
                    Text(
                        text = if (uiState.isPocketEnabled)
                            "Pocket Removal: ON"
                        else
                            "Pocket Removal: OFF"
                    )
                }

                Button(onClick = {
                    viewModel.onEvent(
                        MainScreenEvents.OnChargerButtonClicked
                    )
                }) {
                    Text(
                        text = if (uiState.isChargerEnabled)
                            "Charger Removal: ON"
                        else
                            "Charger Removal: OFF"
                    )
                }

                Button(onClick = {
                    viewModel.onEvent(
                        MainScreenEvents.OnMotionButtonClicked
                    )
                }) {
                    Text(
                        text = if (uiState.isMotionEnabled)
                            "Motion Detection: ON"
                        else
                            "Motion Detection: OFF"
                    )
                }
            }
        }
    }
}
