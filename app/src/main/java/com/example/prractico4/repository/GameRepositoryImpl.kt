package com.example.prractico4.repository

import com.example.prractico4.model.*
import com.example.prractico4.network.SocketIOService
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class GameRepositoryImpl(private val socketService: SocketIOService) : GameRepository {

    override fun conectado(): Flow<Boolean> = socketService.eventos.map { it is SocketIOService.SocketEvent.Conectado }

    override fun eventosSocket(): Flow<GameRepository.SocketEvent> = socketService.eventos.map { evento ->
        when (evento) {
            is SocketIOService.SocketEvent.Conectado -> GameRepository.SocketEvent.Conectado(evento.id)
            is SocketIOService.SocketEvent.SalaCreada -> GameRepository.SocketEvent.SalaCreada(evento.codigo)
            is SocketIOService.SocketEvent.UnionExitosa -> GameRepository.SocketEvent.UnionExitosa(evento.sala)
            is SocketIOService.SocketEvent.PartidaIniciada -> GameRepository.SocketEvent.PartidaIniciada(evento.oponenteId)
            is SocketIOService.SocketEvent.AtaqueRecibido -> GameRepository.SocketEvent.AtaqueRecibido(evento.lineasBasura)
            is SocketIOService.SocketEvent.DerrotaRecibida -> GameRepository.SocketEvent.DerrotaRecibida(evento.razon)
            is SocketIOService.SocketEvent.OponenteDesconectado -> GameRepository.SocketEvent.OponenteDesconectado(evento.motivo)
            is SocketIOService.SocketEvent.Error -> GameRepository.SocketEvent.Error(evento.mensaje)
        }
    }

    override fun crearSala() = socketService.crearSala()
    override fun unirseSala(codigo: String) = socketService.unirseSala(codigo)
    override fun enviarAtaque(lineas: Int) = socketService.enviarAtaque(lineas)
    override fun enviarDerrota() = socketService.enviarDerrota()
    override fun desconectar() = socketService.desconectar()

    override fun moverIzquierda(state: GameState): GameState {
        val nuevaX = state.posX - 1
        return if (!state.tablero.colision(state.piezaActual, nuevaX, state.posY))
            state.copy(posX = nuevaX) else state
    }

    override fun moverDerecha(state: GameState): GameState {
        val nuevaX = state.posX + 1
        return if (!state.tablero.colision(state.piezaActual, nuevaX, state.posY))
            state.copy(posX = nuevaX) else state
    }

    override fun rotar(state: GameState): GameState {
        val rotada = TetrominoFactory.rotar(state.piezaActual)
        return if (!state.tablero.colision(rotada, state.posX, state.posY))
            state.copy(piezaActual = rotada) else state
    }

    override fun caerInstantanea(state: GameState): GameState {
        var nuevaY = state.posY
        while (!state.tablero.colision(state.piezaActual, state.posX, nuevaY + 1)) nuevaY++
        return fijarPieza(state.copy(posY = nuevaY))
    }

    override fun tickCaida(state: GameState): GameState {
        val nuevaY = state.posY + 1
        return if (!state.tablero.colision(state.piezaActual, state.posX, nuevaY))
            state.copy(posY = nuevaY)
        else
            fijarPieza(state)
    }

    private fun fijarPieza(state: GameState): GameState {
        val nuevoTablero = state.tablero.colocarPieza(state.piezaActual, state.posX, state.posY, state.piezaActual.color)
            ?: return state.copy(juegoActivo = false)

        val (tableroLimpiado, lineasEliminadas) = nuevoTablero.limpiarLineas()
        val nuevoPuntaje = state.puntaje + calcularPuntaje(lineasEliminadas)
        val nuevasLineas = state.lineasEliminadas + lineasEliminadas

        if (lineasEliminadas > 0) enviarAtaque(lineasEliminadas)

        val siguientePieza = TetrominoFactory.random()
        val perdido = tableroLimpiado.estaPerdido()

        return state.copy(
            tablero = tableroLimpiado,
            piezaActual = state.siguientePieza,
            siguientePieza = siguientePieza,
            posX = 3,
            posY = 0,
            puntaje = nuevoPuntaje,
            lineasEliminadas = nuevasLineas,
            juegoActivo = !perdido
        )
    }

    private fun calcularPuntaje(lineas: Int): Int = when (lineas) {
        1 -> 40
        2 -> 100
        3 -> 300
        4 -> 800
        else -> 0
    }

    override fun aplicarAtaque(state: GameState, lineasBasura: Int): GameState {
        val nuevoTablero = state.tablero.agregarLineaBasura(lineasBasura)
        val perdido = nuevoTablero.estaPerdido()
        return state.copy(
            tablero = nuevoTablero,
            juegoActivo = !perdido,
            lineasBasuraRecibidas = state.lineasBasuraRecibidas + lineasBasura
        )
    }
}