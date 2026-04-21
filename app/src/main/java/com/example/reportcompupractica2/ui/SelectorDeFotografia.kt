package com.example.reportcompupractica2.ui 

import android.content.Context
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.FileProvider
import coil.compose.AsyncImage
import java.io.File

// 1. La lógica para crear el archivo temporal de la cámara
fun Context.crearUriParaFoto(): Uri {
    val directorio = File(cacheDir, "images").apply { mkdirs() }
    val archivo = File.createTempFile("evidencia_", ".jpg", directorio)
    return FileProvider.getUriForFile(this, "$packageName.provider", archivo)
}

// 2. El Componente Independiente que maneja TODO lo de las fotos
@Composable
fun SelectorDeFotografia(
    imagenActual: Uri?,
    mostrarErrores: Boolean,
    onImagenSeleccionada: (Uri?) -> Unit
) {
    val context = LocalContext.current
    var uriTemporalParaCamara by remember { mutableStateOf<Uri?>(null) }

    // Lanzador de Galería
    val galeriaLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia(),
        onResult = { uri -> onImagenSeleccionada(uri) }
    )

    // Lanzador de Cámara
    val camaraLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.TakePicture(),
        onResult = { exito ->
            if (exito && uriTemporalParaCamara != null) {
                onImagenSeleccionada(uriTemporalParaCamara)
            }
        }
    )

    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(text = "Evidencia fotográfica", modifier = Modifier.align(Alignment.Start))

        Row(
            modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            OutlinedButton(onClick = {
                galeriaLauncher.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly))
            }) { Text("Abrir Galería") }

            Button(onClick = {
                val uri = context.crearUriParaFoto()
                uriTemporalParaCamara = uri
                camaraLauncher.launch(uri)
            }) { Text("Tomar Foto") }
        }

        // Mensaje de error si intenta enviar sin foto
        if (mostrarErrores && imagenActual == null) {
            Text("Debes agregar una foto (Cámara o Galería)", color = MaterialTheme.colorScheme.error, fontSize = 12.sp)
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Mostrar la foto si ya hay una
        imagenActual?.let { uri ->
            AsyncImage(model = uri, contentDescription = "Evidencia", modifier = Modifier.size(200.dp))
        }
    }
}