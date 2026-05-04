package com.example.app29_Permisos.ui.screens.gallery

import android.app.Application
import android.net.Uri
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.AndroidViewModel
import androidx.compose.runtime.State

class CameraGalleryViewModel(application: Application) : AndroidViewModel(application) {
    private var _imageUri = mutableStateOf<Uri?>(null)
    val imageUri: State<Uri?> = _imageUri
    private var _showDialog = mutableStateOf(false)
    val showDialog: State<Boolean> = _showDialog
    var tempUri: Uri? = null
    fun onCameraImageSaved() {
        _imageUri.value = tempUri
    }
    fun setImageUri(uri: Uri?) {
        _imageUri.value = uri
    }
    fun changeShowDialog(value: Boolean) {
        _showDialog.value = value
    }
}
