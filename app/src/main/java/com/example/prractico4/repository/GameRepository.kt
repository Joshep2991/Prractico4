package com.example.prractico4.repository

import com.example.prractico4.model.Board
import com.example.prractico4.model.GameState
import com.example.prractico4.model.Tetromino
import kotlinx.coroutines.flow.Flow

interface GameRepository {
    fun conectado(): Flow<Boolean>
    fun eventosSocket(): Flow<SocketEvent>
    fun crearSala()
    fun unirseSala(codigo: String)
    fun enviarAtaque(lineas: Int)
    fun enviarDerrota()
    fun desconectar()

    fun moverIzquierda(state: GameState): GameState
    fun moverDerecha(state: GameState): GameState
    fun rotar(state: GameState): GameState
    fun caerInstantanea(state: GameState): GameState
    fun tickCaida(state: GameState): GameState
    fun aplicarAtaque(state: GameState, lineasBasura: Int): GameState

    sealed class SocketEvent {
        data class Conectado(val id: String) : SocketEvent()
        data class SalaCreada(val codigo: String) : SocketEvent()
        data class UnionExitosa(val sala: String) : SocketEvent()
        data class PartidaIniciada(val oponenteId: String) : SocketEvent()
        data class AtaqueRecibido(val lineasBasura: Int) : SocketEvent()
        data class DerrotaRecibida(val razon: String) : SocketEvent()
        data class OponenteDesconectado(val motivo: String) : SocketEvent()
        data class Error(val mensaje: String) : SocketEvent()
    }
}