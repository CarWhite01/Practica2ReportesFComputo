package com.example.reportcompupractica2.viewmodel

import android.net.Uri
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class ReporteViewModel : ViewModel() {
    // Varia que guardan lo que el usuario escribe
    var ubicacion by mutableStateOf("")
        private set
    var inventario by mutableStateOf("")
        private set
    var descripcion by mutableStateOf("")
        private set
    var imagenSelec by mutableStateOf<Uri?>(null)
        private set

    // Variable para activar las letras rojas si intentan enviar vacío
    var mostrarErrores by mutableStateOf(false)
        private set

    // Funciones para actualizar los datos
    fun onUbicacionChange(nueva: String) { ubicacion = nueva }
    fun onInventarioChange(nuevo: String) { inventario = nuevo }
    fun onDescripcionChange(nueva: String) { descripcion = nueva }
    fun onImagenSeleccionada(uri: Uri?) { imagenSelec = uri }

    // Validación final
    fun validarReporte(): Boolean {
        val esValido = ubicacion.isNotBlank() && inventario.isNotBlank() && descripcion.isNotBlank() && imagenSelec != null
        mostrarErrores = !esValido // Si no es válido, prendemos las alertas rojas
        return esValido
    }
}