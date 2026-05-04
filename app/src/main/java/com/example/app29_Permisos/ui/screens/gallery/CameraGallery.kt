package com.example.app29_Permisos.ui.screens.gallery

import android.net.Uri
import android.util.Log
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import coil.request.ImageRequest

import com.example.app29_Permisos.data.utils.FileUtils

@Composable
fun SelectImageForm() {
    val viewModel: CameraGalleryViewModel = viewModel()
    val context = LocalContext.current
    val imageUri by viewModel.imageUri
    val showDialog by viewModel.showDialog
    // TODO: Launchers i UI

    val takePictureLauncher =
        rememberLauncherForActivityResult(ActivityResultContracts.TakePicture()) { success ->
            if (success) viewModel.onCameraImageSaved()
        }
    val pickImageLauncher =
        rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
            uri?.let { viewModel.setImageUri(it) }
        } as (Uri?) -> Unit

    Column(
        Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        if (showDialog) {
            // TODO: Mostrar AlertDialog
            AlertDialog(
                onDismissRequest = { viewModel.changeShowDialog(false) }, title = { Text("Choose an option") },
                text = { Text("Do you want to take a photo or choose one from the gallery?") },
                confirmButton = { TextButton(onClick = {
                    viewModel.changeShowDialog(false)
                    val uri = FileUtils.createImageUri(context)
                    uri?.let {
                        viewModel.tempUri = it
                        takePictureLauncher.launch(it)
                    }
                }) { Text("Tomar Foto") }
                },
                dismissButton = {TextButton(onClick = {
                    viewModel.changeShowDialog(false)
                    pickImageLauncher.launch("image/*")
                }) { Text("Choose from Gallery") }
                }
            )

        }
        // TODO: Resta d’UI

        Button(onClick = { viewModel.changeShowDialog(true) }) {
            Text("Open Camera or Gallery")
        }
        Spacer(modifier = Modifier.height(24.dp))
        imageUri?.let {
            AsyncImage(
                model = ImageRequest.Builder(LocalContext.current).data(imageUri).crossfade(true).build(),
                contentDescription = null,
                modifier = Modifier.size(300.dp).clip(RoundedCornerShape(12.dp)),
                contentScale = ContentScale.Crop,
                onError = {
                    Log.e("COIL", "Error loading image", it.result.throwable)
                })
        }

    }


}
