package com.example.app29_Permisos.ui.screens.map

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.app29_Permisos.data.permissions.AppPermission
import com.example.app29_Permisos.data.permissions.PermissionStatus
import com.example.app29_Permisos.ui.components.PermissionContent
import com.example.app29_Permisos.ui.components.rememberPermissionManager
import com.example.app29_Permisos.ui.screens.list.ListScreen

@Composable
fun MapScreen() {
    val viewModel: MapViewModel = viewModel()
    val permissionManager = rememberPermissionManager(AppPermission.Location)
    val uiState by viewModel.uiState

    LaunchedEffect(permissionManager.status) {
        if (permissionManager.status == PermissionStatus.Unknown) {
            permissionManager.requestPermissions()
        }
        viewModel.onPermissionResult(permissionManager.status)
    }
    // CONTINUA

    when (uiState) {
        MapPermissionState.NavigateToMap -> {
            ListScreen()   // TODO: composable Mapa
        }
            MapPermissionState.ShowDenied -> PermissionContent(
        PermissionStatus.Denied,
        permissionManager.requestPermissions
    )
        MapPermissionState.ShowPermanentlyDenied -> PermissionContent(
            PermissionStatus.PermanentlyDenied,
            {})
        MapPermissionState.Requesting -> PermissionContent(
            PermissionStatus.Unknown,
            permissionManager.requestPermissions
        )
    }



}
