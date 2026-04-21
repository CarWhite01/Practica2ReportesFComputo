package com.example.reportcompupractica2.ui // Confirma tu package

import android.widget.Toast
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
import com.example.reportcompupractica2.viewmodel.ReporteViewModel

@Composable
fun ReporteFallaScreen(viewModel: ReporteViewModel = viewModel()) {
    val context = LocalContext.current

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            Button(
                modifier = Modifier.fillMaxWidth().padding(16.dp),
                onClick = {
                    if (viewModel.validarReporte()) {
                        Toast.makeText(context, "¡Validado! Listo para guardar", Toast.LENGTH_LONG).show()
                    } else {
                        Toast.makeText(context, "Revisa los campos en rojo y la foto", Toast.LENGTH_SHORT).show()
                    }
                }
            ) { Text("Registrar Falla", fontSize = 16.sp) }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier.fillMaxSize().padding(paddingValues).padding(16.dp).verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = "Reporte de Equipo", fontSize = 24.sp, modifier = Modifier.padding(bottom = 16.dp))

            CampoTextoReutilizable(valor = viewModel.ubicacion, etiqueta = "Ubicación del equipo", onValueChange = { viewModel.onUbicacionChange(it) }, keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Words), mostrarError = viewModel.mostrarErrores, modifier = Modifier.fillMaxWidth())
            Spacer(modifier = Modifier.height(12.dp))

            CampoTextoReutilizable(valor = viewModel.inventario, etiqueta = "Número de Inventario", onValueChange = { viewModel.onInventarioChange(it) }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number), mostrarError = viewModel.mostrarErrores, modifier = Modifier.fillMaxWidth())
            Spacer(modifier = Modifier.height(12.dp))

            CampoTextoReutilizable(valor = viewModel.descripcion, etiqueta = "Descripción del fallo", onValueChange = { viewModel.onDescripcionChange(it) }, keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Sentences), mostrarError = viewModel.mostrarErrores, modifier = Modifier.fillMaxWidth().height(120.dp), maxLines = 4)
            Spacer(modifier = Modifier.height(24.dp))


            SelectorDeFotografia(
                imagenActual = viewModel.imagenSelec,
                mostrarErrores = viewModel.mostrarErrores,
                onImagenSeleccionada = { nuevaUri -> viewModel.onImagenSeleccionada(nuevaUri) }
            )
        }
    }
}