package com.example.reportcompupractica2.ui

import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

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