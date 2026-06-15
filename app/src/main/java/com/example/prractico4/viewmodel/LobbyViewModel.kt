package com.example.prractico4.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.prractico4.model.LobbyState
import com.example.prractico4.repository.GameRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach

class LobbyViewModel(private val repository: GameRepository) : ViewModel() {
    private val _state = MutableStateFlow(LobbyState())
    val state: StateFlow<LobbyState> = _state.asStateFlow()

    init {
        repository.eventosSocket().onEach { evento ->
            when (evento) {
                is GameRepository.SocketEvent.SalaCreada -> {
                    _state.value = _state.value.copy(codigoSala = evento.codigo, enEspera = true)
                }
                is GameRepository.SocketEvent.UnionExitosa -> {
                    _state.value = _state.value.copy(enEspera = true)
                }
                is GameRepository.SocketEvent.PartidaIniciada -> {
                    _state.value = _state.value.copy(partidaIniciada = true)
                }
                is GameRepository.SocketEvent.Error -> {
                    _state.value = _state.value.copy(error = evento.mensaje)
                }
                else -> {}
            }
        }.launchIn(viewModelScope)

        repository.conectado().onEach { conectado ->
            if (conectado) { /* opcional */ }
        }.launchIn(viewModelScope)

        repository.conectar()
    }

    fun crearSala() = repository.crearSala()
    fun unirseSala(codigo: String) = repository.unirseSala(codigo)
    fun limpiarError() { _state.value = _state.value.copy(error = null) }
    fun reiniciar() {
        _state.value = LobbyState()
        repository.conectar()
    }

    override fun onCleared() {
        repository.desconectar()
        super.onCleared()
    }
}