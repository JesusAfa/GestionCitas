package com.example.gestioncitas.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.gestioncitas.data.Cita
import com.example.gestioncitas.data.DatabaseHelper
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class CitaViewModel(application: Application) : AndroidViewModel(application) {
    private val dbHelper = DatabaseHelper(application)
    
    private val _citas = MutableStateFlow<List<Cita>>(emptyList())
    val citas: StateFlow<List<Cita>> = _citas

    init {
        loadCitas()
    }

    fun loadCitas() {
        viewModelScope.launch {
            _citas.value = dbHelper.getAllCitas()
        }
    }

    fun agregarCita(nombre: String, telefono: String, fecha: String, hora: String) {
        viewModelScope.launch {
            val nuevaCita = Cita(nombre = nombre, telefono = telefono, fecha = fecha, hora = hora)
            dbHelper.addCita(nuevaCita)
            loadCitas()
        }
    }

    fun actualizarCita(cita: Cita) {
        viewModelScope.launch {
            dbHelper.updateCita(cita)
            loadCitas()
        }
    }

    fun eliminarCita(id: Int) {
        viewModelScope.launch {
            dbHelper.deleteCita(id)
            loadCitas()
        }
    }
}
