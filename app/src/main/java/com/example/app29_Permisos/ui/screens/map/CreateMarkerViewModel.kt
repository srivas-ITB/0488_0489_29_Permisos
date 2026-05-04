package com.example.app29_Permisos.ui.screens.map

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.example.app29_Permisos.data.permissions.PermissionStatus

class CreateMarkerViewModel: ViewModel() {
    private val _uiState =
        mutableStateOf<CreateMarkerPermissionState>(CreateMarkerPermissionState.Requesting)
    val uiState: MutableState<CreateMarkerPermissionState> = _uiState
    fun onPermissionResult(status: PermissionStatus) {
        _uiState.value = when (status) {
            PermissionStatus.Granted -> CreateMarkerPermissionState.NavigateToForm
            PermissionStatus.Denied -> CreateMarkerPermissionState.ShowDenied
            PermissionStatus.PermanentlyDenied -> CreateMarkerPermissionState.ShowPermanentlyDenied
            PermissionStatus.Unknown -> CreateMarkerPermissionState.Requesting
        }
    }
}
