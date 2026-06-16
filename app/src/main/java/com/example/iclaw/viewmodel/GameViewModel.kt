package com.example.iclaw.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.iclaw.engine.EngineBridge
import com.example.iclaw.engine.EngineStatus
import com.example.iclaw.engine.InputAction
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class GameViewModel : ViewModel() {
    private val engineBridge = EngineBridge()
    val engineStatus: StateFlow<EngineStatus> = engineBridge.status

    fun initializeEngine(assetPath: String) {
        viewModelScope.launch {
            engineBridge.initialize(assetPath)
        }
    }

    fun handleInput(action: InputAction, pressed: Boolean) {
        engineBridge.sendInput(action, pressed)
    }

    override fun onCleared() {
        super.onCleared()
        engineBridge.stop()
    }
}
