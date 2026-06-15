package com.example.prractico4.model

data class Board(
    val ancho: Int = 10,
    val alto: Int = 20,
    val celdas: Array<Array<Int>> = Array(alto) { Array(ancho) { 0 } }
) {
    fun limpiarLineas(): Pair<Board, Int> {
        var lineasEliminadas = 0
        val nuevoBoard = Board(ancho, alto)
        var filaDestino = alto - 1
        for (fila in alto - 1 downTo 0) {
            if (celdas[fila].all { it != 0 }) {
                lineasEliminadas++
            } else {
                nuevoBoard.celdas[filaDestino] = celdas[fila].copyOf()
                filaDestino--
            }
        }
        return Pair(nuevoBoard, lineasEliminadas)
    }

    fun agregarLineaBasura(cantidad: Int): Board {
        if (cantidad <= 0) return this
        val nuevoBoard = Board(ancho, alto)
        for (fila in cantidad until alto) {
            nuevoBoard.celdas[fila - cantidad] = this.celdas[fila].copyOf()
        }
        for (fila in alto - cantidad until alto) {
            nuevoBoard.celdas[fila] = Array(ancho) { -1 }
        }
        return nuevoBoard
    }

    fun colocarPieza(pieza: Tetromino, posX: Int, posY: Int, color: Int): Board? {
        val nuevaBoard = Board(ancho, alto)
        for (i in 0 until alto) nuevaBoard.celdas[i] = this.celdas[i].copyOf()
        for (i in 0..3) {
            for (j in 0..3) {
                if (pieza.forma[i][j] == 1) {
                    val fila = posY + i
                    val columna = posX + j
                    if (fila < 0 || fila >= alto || columna < 0 || columna >= ancho) return null
                    if (nuevaBoard.celdas[fila][columna] != 0) return null
                    nuevaBoard.celdas[fila][columna] = color
                }
            }
        }
        return nuevaBoard
    }

    fun colision(pieza: Tetromino, posX: Int, posY: Int): Boolean {
        for (i in 0..3) {
            for (j in 0..3) {
                if (pieza.forma[i][j] == 1) {
                    val fila = posY + i
                    val columna = posX + j
                    if (fila >= alto || columna < 0 || columna >= ancho || fila < 0) return true
                    if (fila >= 0 && celdas[fila][columna] != 0) return true
                }
            }
        }
        return false
    }

    fun estaPerdido(): Boolean = celdas[0].any { it != 0 }
}