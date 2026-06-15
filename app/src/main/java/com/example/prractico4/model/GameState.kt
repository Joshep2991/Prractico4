package com.example.prractico4.model

data class GameState(
    val tablero: Board = Board(),
    val piezaActual: Tetromino = TetrominoFactory.random(),
    val siguientePieza: Tetromino = TetrominoFactory.random(),
    val posX: Int = 3,
    val posY: Int = 0,
    val puntaje: Int = 0,
    val lineasEliminadas: Int = 0,
    val juegoActivo: Boolean = true,
    val oponenteConectado: Boolean = false,
    val lineasBasuraRecibidas: Int = 0,
    val tiempoInicio: Long = 0L
)

data class LobbyState(
    val codigoSala: String = "",
    val enEspera: Boolean = false,
    val partidaIniciada: Boolean = false,
    val error: String? = null
)