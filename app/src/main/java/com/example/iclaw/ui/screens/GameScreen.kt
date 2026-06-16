package com.example.iclaw.ui.screens

import android.app.Activity
import android.content.Context
import android.content.ContextWrapper
import android.content.pm.ActivityInfo
import android.view.MotionEvent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowLeft
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRight
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfo
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.pointer.pointerInteropFilter
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.window.core.layout.WindowWidthSizeClass
import com.example.iclaw.engine.EngineStatus
import com.example.iclaw.engine.InputAction
import com.example.iclaw.viewmodel.GameViewModel

@Composable
fun GameScreen(
    assetPath: String,
    onBack: () -> Unit,
    viewModel: GameViewModel = viewModel()
) {
    val status by viewModel.engineStatus.collectAsState()
    val context = LocalContext.current

    // Force Landscape for Game
    DisposableEffect(Unit) {
        val activity = context.findActivity()
        val originalOrientation = activity?.requestedOrientation ?: ActivityInfo.SCREEN_ORIENTATION_UNSPECIFIED
        activity?.requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE
        onDispose {
            activity?.requestedOrientation = originalOrientation
        }
    }

    LaunchedEffect(assetPath) {
        viewModel.initializeEngine(assetPath)
    }

    Box(modifier = Modifier.fillMaxSize().background(Color.Black)) {
        // Placeholder for Engine Surface View
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            when (status) {
                EngineStatus.INITIALIZING -> {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
                        Spacer(modifier = Modifier.height(16.dp))
                        Text("Initializing Engine...", color = Color.White)
                    }
                }
                EngineStatus.RUNNING -> {
                    Text("OPENCLAW ENGINE ACTIVE", color = Color.Green.copy(alpha = 0.5f), fontWeight = FontWeight.Bold)
                }
                else -> {
                    Text("Engine: $status", color = Color.Gray)
                }
            }
        }

        // Overlay Controls
        if (status == EngineStatus.RUNNING) {
            ControlOverlay(
                onInput = { action, pressed -> viewModel.handleInput(action, pressed) },
                onExit = onBack
            )
        }
    }
}

@Composable
fun ControlOverlay(
    onInput: (InputAction, Boolean) -> Unit,
    onExit: () -> Unit
) {
    val adaptiveInfo = currentWindowAdaptiveInfo()
    val isExpanded = adaptiveInfo.windowSizeClass.windowWidthSizeClass == WindowWidthSizeClass.EXPANDED
    
    // Adjust padding for large screens to bring controls inward slightly
    val horizontalPadding = if (isExpanded) 64.dp else 32.dp
    val verticalPadding = if (isExpanded) 48.dp else 32.dp

    Box(modifier = Modifier.fillMaxSize().padding(horizontal = horizontalPadding, vertical = verticalPadding)) {
        // Top Bar
        Row(
            modifier = Modifier.fillMaxWidth().align(Alignment.TopCenter),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = onExit,
                modifier = Modifier.background(Color.Black.copy(alpha = 0.3f), CircleShape)
            ) {
                Icon(Icons.Rounded.Close, contentDescription = "Exit", tint = Color.White)
            }
            IconButton(
                onClick = { onInput(InputAction.PAUSE, true) },
                modifier = Modifier.background(Color.Black.copy(alpha = 0.3f), CircleShape)
            ) {
                Icon(Icons.Rounded.Pause, contentDescription = "Pause", tint = Color.White)
            }
        }

        // Left Side: D-Pad
        Column(
            modifier = Modifier.align(Alignment.BottomStart),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            ControlButton(Icons.Rounded.KeyboardArrowUp, InputAction.UP, onInput)
            Row {
                ControlButton(Icons.AutoMirrored.Rounded.KeyboardArrowLeft, InputAction.LEFT, onInput)
                Spacer(modifier = Modifier.size(64.dp))
                ControlButton(Icons.AutoMirrored.Rounded.KeyboardArrowRight, InputAction.RIGHT, onInput)
            }
            ControlButton(Icons.Rounded.KeyboardArrowDown, InputAction.DOWN, onInput)
        }

        // Right Side: Action Buttons
        Row(
            modifier = Modifier.align(Alignment.BottomEnd),
            verticalAlignment = Alignment.Bottom
        ) {
            ControlButton(Icons.Rounded.FlashOn, InputAction.MAGIC, onInput, color = MaterialTheme.colorScheme.tertiary)
            Spacer(modifier = Modifier.width(24.dp))
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                ControlButton(Icons.Rounded.Gavel, InputAction.ATTACK, onInput, color = MaterialTheme.colorScheme.secondary)
                Spacer(modifier = Modifier.height(24.dp))
                ControlButton(Icons.Rounded.ArrowUpward, InputAction.JUMP, onInput, color = MaterialTheme.colorScheme.primary)
            }
        }
    }
}

fun Context.findActivity(): Activity? = when (this) {
    is Activity -> this
    is ContextWrapper -> baseContext.findActivity()
    else -> null
}

@OptIn(ExperimentalComposeUiApi::class)
@Composable
fun ControlButton(
    icon: ImageVector,
    action: InputAction,
    onInput: (InputAction, Boolean) -> Unit,
    color: Color = Color.White.copy(alpha = 0.3f),
    size: Int = 64
) {
    var isPressed by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier
            .size(size.dp)
            .background(
                if (isPressed) color.copy(alpha = 0.6f) else color.copy(alpha = 0.3f),
                CircleShape
            )
            .pointerInteropFilter {
                when (it.action) {
                    MotionEvent.ACTION_DOWN -> {
                        isPressed = true
                        onInput(action, true)
                        true
                    }
                    MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> {
                        isPressed = false
                        onInput(action, false)
                        true
                    }
                    else -> false
                }
            },
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = Color.White,
            modifier = Modifier.size((size * 0.6).dp)
        )
    }
}
