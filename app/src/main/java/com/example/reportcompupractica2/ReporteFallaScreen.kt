package com.example.reportcompupractica2.ui

import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.example.reportcompupractica2.viewmodel.ReporteViewModel
import androidx.lifecycle.viewmodel.compose.viewModel


@Composable
fun CampoTextoReutilizable(
    valor: String,
    etiqueta: String,
    onValueChange: (String) -> Unit,
    keyboardOptions: KeyboardOptions,
    mostrarError: Boolean,
    modifier: Modifier = Modifier,
    maxLines: Int = 1
) {
    val hayError = mostrarError && valor.isBlank()

    OutlinedTextField(
        modifier = modifier,
        value = valor,
        onValueChange = onValueChange,
        label = { Text(etiqueta) },
        keyboardOptions = keyboardOptions,
        singleLine = maxLines == 1,
        maxLines = maxLines,
        isError = hayError,
        supportingText = {
            if (hayError) {
                Text("Este campo es obligatorio", color = MaterialTheme.colorScheme.error)
            }
        }
    )
}

//  PANTALLA PRINCIPAL

@Composable
fun ReporteFallaScreen(
    viewModel: ReporteViewModel = viewModel() // Conectamos el cerebro
) {
    val context = LocalContext.current

    // El lanzador de la galería
    val photoPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia(),
        onResult = { uri -> viewModel.onImagenSeleccionada(uri) }
    )

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            Button(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                onClick = {
                    if (viewModel.validarReporte()) {
                        Toast.makeText(context, "¡Validado! Listo para guardar en Base de Datos", Toast.LENGTH_LONG).show()
                    } else {
                        Toast.makeText(context, "Revisa los campos en rojo y la foto", Toast.LENGTH_SHORT).show()
                    }
                }
            ) {
                Text("Registrar Falla", fontSize = 16.sp)
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = "Reporte de Equipo", fontSize = 24.sp, modifier = Modifier.padding(bottom = 16.dp))

            CampoTextoReutilizable(
                valor = viewModel.ubicacion,
                etiqueta = "Ubicación del equipo (Ej. Lab 3)",
                onValueChange = { viewModel.onUbicacionChange(it) },
                keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Words),
                mostrarError = viewModel.mostrarErrores,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(12.dp))

            CampoTextoReutilizable(
                valor = viewModel.inventario,
                etiqueta = "Número de Inventario",
                onValueChange = { viewModel.onInventarioChange(it) },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                mostrarError = viewModel.mostrarErrores,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(12.dp))

            CampoTextoReutilizable(
                valor = viewModel.descripcion,
                etiqueta = "Descripción del fallo(describe la falla gue)",
                onValueChange = { viewModel.onDescripcionChange(it) },
                keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Sentences),
                mostrarError = viewModel.mostrarErrores,
                modifier = Modifier.fillMaxWidth().height(120.dp),
                maxLines = 4
            )

            Spacer(modifier = Modifier.height(24.dp))

            Button(onClick = {
                photoPickerLauncher.launch(
                    PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                )
            }) {
                Text(text = if (viewModel.imagenSelec == null) "Adjuntar Foto" else "Cambiar Foto")
            }

            if (viewModel.mostrarErrores && viewModel.imagenSelec == null) {
                Text("La foto es obligatoria pa", color = MaterialTheme.colorScheme.error, fontSize = 12.sp)
            }

            Spacer(modifier = Modifier.height(16.dp))

            viewModel.imagenSelec?.let { uri ->
                AsyncImage(
                    model = uri,
                    contentDescription = "Evidencia",
                    modifier = Modifier.size(200.dp)
                )
            }
        }
    }
}