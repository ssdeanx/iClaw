package com.example.iclaw.viewmodel

import android.app.Application
import android.net.Uri
import androidx.documentfile.provider.DocumentFile
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.iclaw.data.AssetPreferences
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

data class AssetState(
    val assetPath: String? = null,
    val isValid: Boolean = false,
    val isChecking: Boolean = false,
    val error: String? = null
)

class AssetViewModel(application: Application) : AndroidViewModel(application) {
    private val prefs = AssetPreferences(application)
    private val _uiState = MutableStateFlow(AssetState())
    val uiState: StateFlow<AssetState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            val path = prefs.assetPath.first()
            if (path != null) {
                validatePath(Uri.parse(path))
            }
        }
    }

    fun updateAssetPath(uri: Uri) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isChecking = true, error = null)
            val path = uri.toString()
            val isValid = validateFiles(uri)
            
            if (isValid) {
                prefs.saveAssetPath(path)
                _uiState.value = _uiState.value.copy(
                    assetPath = path,
                    isValid = true,
                    isChecking = false
                )
            } else {
                _uiState.value = _uiState.value.copy(
                    isValid = false,
                    isChecking = false,
                    error = "Required game files (CLAW.WAP) not found in selected directory."
                )
            }
        }
    }

    private suspend fun validatePath(uri: Uri) {
        _uiState.value = _uiState.value.copy(isChecking = true)
        val isValid = validateFiles(uri)
        _uiState.value = _uiState.value.copy(
            assetPath = uri.toString(),
            isValid = isValid,
            isChecking = false
        )
    }

    private fun validateFiles(uri: Uri): Boolean {
        return try {
            val root = DocumentFile.fromTreeUri(getApplication(), uri)
            // Captain Claw assets usually include CLAW.WAP, MUSIC.WAP, SPEECH.WAP etc.
            // We check for the primary one.
            val clawWap = root?.findFile("CLAW.WAP") ?: root?.findFile("claw.wap")
            clawWap != null && clawWap.isFile
        } catch (e: Exception) {
            false
        }
    }

    fun clearAssets() {
        viewModelScope.launch {
            prefs.clearAssetPath()
            _uiState.value = AssetState()
        }
    }
}
