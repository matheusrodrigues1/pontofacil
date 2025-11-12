package com.example.pontoapp.ui.main

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pontoapp.repository.PontoRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class UltimoPonto(
    val usuario: String,
    val tipo: String,
    val horario: String
)

class MainViewModel(private val repo: PontoRepository) : ViewModel() {

    private val _usuarios = MutableStateFlow<List<String>>(emptyList())
    val usuarios = _usuarios.asStateFlow()

    private val _ultimoPonto = MutableStateFlow<UltimoPonto?>(null)
    val ultimoPonto = _ultimoPonto.asStateFlow()

    fun carregarUsuarios() {
        viewModelScope.launch {
            try {
                val lista = repo.carregarUsuariosAPI()
                _usuarios.value = lista.map { it.username }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun registrarPonto(tipo: String) {
        val data = java.time.LocalDate.now().toString()
        val hora = java.time.LocalTime.now().withNano(0).toString()

        viewModelScope.launch {
            repo.registrarPonto(tipo, data, hora)
            val usuario = _usuarios.value.firstOrNull() ?: "Desconhecido"
            _ultimoPonto.value = UltimoPonto(
                usuario = usuario,
                tipo = tipo,
                horario = hora
            )
        }
    }
}
