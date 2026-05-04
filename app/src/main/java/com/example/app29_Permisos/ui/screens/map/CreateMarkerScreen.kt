package com.example.app29_Permisos.ui.screens.map

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.app29_Permisos.data.permissions.AppPermission
import com.example.app29_Permisos.data.permissions.PermissionStatus
import com.example.app29_Permisos.ui.components.PermissionContent
import com.example.app29_Permisos.ui.components.rememberPermissionManager
import com.example.app29_Permisos.ui.screens.settings.SettingsScreen

@Composable
fun CreateMarkerScreen() {
    val viewModel: CreateMarkerViewModel = viewModel()
    val permissionManager = rememberPermissionManager(AppPermission.CameraAndAudio)
    val uiState by viewModel.uiState
    LaunchedEffect(permissionManager.status) {
        if (permissionManager.status == PermissionStatus.Unknown) {
            permissionManager.requestPermissions()
        }
        viewModel.onPermissionResult(permissionManager.status)
    }
    // CONTINUA

    when (uiState) {
        CreateMarkerPermissionState.NavigateToForm -> {
            SettingsScreen()   // TODO: composable afegir marcador
        }
            CreateMarkerPermissionState.ShowDenied ->
        PermissionContent(PermissionStatus.Denied, permissionManager.requestPermissions)

        CreateMarkerPermissionState.ShowPermanentlyDenied ->
            PermissionContent(PermissionStatus.PermanentlyDenied, {})

        CreateMarkerPermissionState.Requesting ->
            PermissionContent(PermissionStatus.Unknown, permissionManager.requestPermissions)
    }



}
