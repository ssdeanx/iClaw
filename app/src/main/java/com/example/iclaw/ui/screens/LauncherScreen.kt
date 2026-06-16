package com.example.iclaw.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.Storage
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.iclaw.ui.theme.IClawTheme

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfo
import androidx.window.core.layout.WindowWidthSizeClass

@Composable
fun LauncherScreen(
    onLaunchGame: () -> Unit,
    onOpenAssetManager: () -> Unit,
    onOpenSettings: () -> Unit,
    isGameReady: Boolean = false
) {
    val adaptiveInfo = currentWindowAdaptiveInfo()
    val isExpanded = adaptiveInfo.windowSizeClass.windowWidthSizeClass == WindowWidthSizeClass.EXPANDED
    val isMedium = adaptiveInfo.windowSizeClass.windowWidthSizeClass == WindowWidthSizeClass.MEDIUM

    Scaffold(
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = if (isExpanded) 64.dp else 24.dp, vertical = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            HeaderSection()

            Spacer(modifier = Modifier.height(if (isExpanded) 64.dp else 48.dp))

            if (isExpanded || isMedium) {
                Row(
                    modifier = Modifier.fillMaxWidth().widthIn(max = 1000.dp),
                    horizontalArrangement = Arrangement.spacedBy(24.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(modifier = Modifier.weight(1f)) {
                        AssetCard(isGameReady, onOpenAssetManager)
                    }
                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                        LaunchButton(isGameReady, onLaunchGame)
                        SettingsButton(onOpenSettings)
                    }
                }
            } else {
                Column(
                    modifier = Modifier.fillMaxWidth().widthIn(max = 400.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    AssetCard(isGameReady, onOpenAssetManager)
                    Spacer(modifier = Modifier.height(32.dp))
                    LaunchButton(isGameReady, onLaunchGame)
                    Spacer(modifier = Modifier.height(16.dp))
                    SettingsButton(onOpenSettings)
                }
            }
        }
    }
}

@Composable
private fun HeaderSection() {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = "iClaw",
            style = MaterialTheme.typography.displayLarge.copy(
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary,
                letterSpacing = 8.sp
            ),
            textAlign = TextAlign.Center
        )
        Text(
            text = "OPENCLAW GATEWAY",
            style = MaterialTheme.typography.labelLarge.copy(
                color = MaterialTheme.colorScheme.secondary,
                letterSpacing = 4.sp
            ),
            textAlign = TextAlign.Center
        )
    }
}

@Composable
private fun AssetCard(isGameReady: Boolean, onOpenAssetManager: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
        )
    ) {
        Column(
            modifier = Modifier.padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = if (isGameReady) "Game assets linked" else "No game assets linked",
                style = MaterialTheme.typography.bodyLarge,
                color = if (isGameReady) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
                fontWeight = if (isGameReady) FontWeight.Bold else FontWeight.Normal
            )
            Spacer(modifier = Modifier.height(16.dp))
            OutlinedButton(
                onClick = onOpenAssetManager,
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(
                    if (isGameReady) Icons.Rounded.CheckCircle else Icons.Rounded.Storage,
                    contentDescription = null
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(if (isGameReady) "Change assets" else "Link .WAP files")
            }
        }
    }
}

@Composable
private fun LaunchButton(isGameReady: Boolean, onLaunchGame: () -> Unit) {
    Button(
        onClick = onLaunchGame,
        modifier = Modifier
            .fillMaxWidth()
            .height(64.dp),
        enabled = isGameReady,
        colors = ButtonDefaults.buttonColors(
            containerColor = MaterialTheme.colorScheme.primary
        )
    ) {
        Icon(
            Icons.Rounded.PlayArrow,
            contentDescription = null,
            modifier = Modifier.size(32.dp)
        )
        Spacer(modifier = Modifier.width(12.dp))
        Text(
            "LAUNCH ENGINE",
            style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold)
        )
    }
}

@Composable
private fun SettingsButton(onOpenSettings: () -> Unit) {
    OutlinedButton(
        onClick = onOpenSettings,
        modifier = Modifier.fillMaxWidth().height(56.dp)
    ) {
        Icon(Icons.Rounded.Settings, contentDescription = null)
        Spacer(modifier = Modifier.width(8.dp))
        Text("App Settings")
    }
}

@Preview(showBackground = true, device = "spec:width=411dp,height=891dp")
@Composable
fun LauncherScreenCompactPreview() {
    IClawTheme {
        LauncherScreen(
            onLaunchGame = {},
            onOpenAssetManager = {},
            onOpenSettings = {}
        )
    }
}

@Preview(showBackground = true, device = "spec:width=1280dp,height=800dp,orientation=landscape")
@Composable
fun LauncherScreenExpandedPreview() {
    IClawTheme {
        LauncherScreen(
            onLaunchGame = {},
            onOpenAssetManager = {},
            onOpenSettings = {}
        )
    }
}
