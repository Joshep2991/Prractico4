package com.example.prractico4.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.prractico4.model.GameState
import com.example.prractico4.repository.GameRepository
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch

class GameViewModel(private val repository: GameRepository) : ViewModel() {
    private val _state = MutableStateFlow(GameState())
    val state: StateFlow<GameState> = _state.asStateFlow()
    private var juegoJob: Job? = null

    init {
        repository.eventosSocket().onEach { evento ->
            when (evento) {
                is GameRepository.SocketEvent.AtaqueRecibido -> {
                    _state.value = repository.aplicarAtaque(_state.value, evento.lineasBasura)
                    if (!_state.value.juegoActivo) terminarJuego("Recibiste muchas líneas basura")
                }
                is GameRepository.SocketEvent.DerrotaRecibida -> {
                    terminarJuego("Perdiste: ${evento.razon}")
                }
                is GameRepository.SocketEvent.OponenteDesconectado -> {
                    terminarJuego("Oponente desconectado")
                }
                else -> {}
            }
        }.launchIn(viewModelScope)
    }

    fun iniciarJuego() {
        _state.value = _state.value.copy(juegoActivo = true, tiempoInicio = System.currentTimeMillis())
        iniciarLoopCaida()
    }

    private fun iniciarLoopCaida() {
        juegoJob?.cancel()
        juegoJob = viewModelScope.launch {
            while (_state.value.juegoActivo && isActive) {
                delay(500)
                _state.value = repository.tickCaida(_state.value)
                if (!_state.value.juegoActivo) terminarJuego("Perdiste - tablero lleno")
            }
        }
    }

    fun moverIzquierda() { _state.value = repository.moverIzquierda(_state.value) }
    fun moverDerecha() { _state.value = repository.moverDerecha(_state.value) }
    fun rotar() { _state.value = repository.rotar(_state.value) }
    fun caerInstantanea() {
        _state.value = repository.caerInstantanea(_state.value)
        if (!_state.value.juegoActivo) terminarJuego("Perdiste")
    }

    private fun terminarJuego(razon: String) {
        if (_state.value.juegoActivo) {
            _state.value = _state.value.copy(juegoActivo = false)
            repository.enviarDerrota()
            juegoJob?.cancel()
        }
    }

    fun reiniciar() {
        juegoJob?.cancel()
        _state.value = GameState()
        iniciarJuego()
    }

    override fun onCleared() {
        juegoJob?.cancel()
        repository.desconectar()
        super.onCleared()
    }
}