package com.example.mision02

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class ReservasViewModel : ViewModel() {
    private val _cupos = MutableLiveData(20)
    val cupos: LiveData<Int> = _cupos
    private val _botonHabilitado = MutableLiveData(true)
    val botonHabilitado: LiveData<Boolean> = _botonHabilitado
    private val _mensaje = MutableLiveData("Cupos disponibles")
    val mensaje: LiveData<String> = _mensaje

    fun reservar() {
        val cuposActuales = _cupos.value ?: 0
        if (cuposActuales > 0) {
            val nuevosCupos = cuposActuales - 1
            _cupos.value = nuevosCupos

            if (nuevosCupos == 0) {
                _mensaje.value = "Agotado"
                _botonHabilitado.value = false
            }
        }
    }
}