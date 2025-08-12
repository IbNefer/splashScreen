package com.example.splashscreen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor() : ViewModel() {

    private val _isLoading = MutableStateFlow(true)
    val isLoading = _isLoading.asStateFlow()

    // Paso 4.3: Simula la Carga
    init {
        viewModelScope.launch {
            // Espera 3 segundos para simular la carga de datos
            delay(3000L)
            // Cambia el valor para indicar que la carga ha terminado
            _isLoading.value = false
        }
    }
}