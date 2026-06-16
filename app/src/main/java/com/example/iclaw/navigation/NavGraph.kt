package com.example.iclaw.navigation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.example.iclaw.ui.screens.AssetManagerScreen
import com.example.iclaw.ui.screens.LauncherScreen
import com.example.iclaw.ui.screens.GameScreen
import com.example.iclaw.viewmodel.AssetViewModel
import com.example.iclaw.viewmodel.GameViewModel
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun AppNavGraph() {
    val backStack = rememberNavBackStack(Route.Launcher)
    val assetViewModel: AssetViewModel = viewModel()
    val assetState by assetViewModel.uiState.collectAsState()

    NavDisplay(
        backStack = backStack,
        entryDecorators = listOf(
            rememberSaveableStateHolderNavEntryDecorator(),
            rememberViewModelStoreNavEntryDecorator()
        ),
        entryProvider = entryProvider {
            entry<Route.Launcher> {
                LauncherScreen(
                    onLaunchGame = { backStack.add(Route.Game) },
                    onOpenAssetManager = { backStack.add(Route.AssetManager) },
                    onOpenSettings = { backStack.add(Route.Settings) },
                    isGameReady = assetState.isValid
                )
            }
            entry<Route.AssetManager> {
                AssetManagerScreen(
                    onBack = { backStack.removeLastOrNull() },
                    viewModel = assetViewModel
                )
            }
            entry<Route.Settings> {
                PlaceholderScreen("Settings") { backStack.removeLastOrNull() }
            }
            entry<Route.Game> {
                assetState.assetPath?.let { path ->
                    GameScreen(
                        assetPath = path,
                        onBack = { backStack.removeLastOrNull() }
                    )
                } ?: run {
                    backStack.removeLastOrNull()
                }
            }
        },
        onBack = { 
            if (backStack.size > 1) {
                backStack.removeLastOrNull()
            }
        }
    )
}

@Composable
fun PlaceholderScreen(name: String, onBack: () -> Unit) {
    Scaffold { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "$name Screen",
                style = MaterialTheme.typography.headlineMedium
            )
            Button(onClick = onBack) {
                Text("Back")
            }
        }
    }
}
