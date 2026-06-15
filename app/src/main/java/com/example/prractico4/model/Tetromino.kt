package com.example.prractico4.model

enum class TetrominoType {
    I, O, T, S, Z, L, J
}

data class Tetromino(
    val type: TetrominoType,
    val forma: Array<IntArray>,
    val color: Int
) {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (javaClass != other?.javaClass) return false
        other as Tetromino
        return type == other.type
    }

    override fun hashCode(): Int = type.hashCode()
}

object TetrominoFactory {
    private val piezas = mapOf(
        TetrominoType.I to Tetromino(
            TetrominoType.I,
            arrayOf(
                intArrayOf(0, 0, 0, 0),
                intArrayOf(1, 1, 1, 1),
                intArrayOf(0, 0, 0, 0),
                intArrayOf(0, 0, 0, 0)
            ),
            0xFF00FFFF.toInt()
        ),
        TetrominoType.O to Tetromino(
            TetrominoType.O,
            arrayOf(
                intArrayOf(0, 0, 0, 0),
                intArrayOf(0, 1, 1, 0),
                intArrayOf(0, 1, 1, 0),
                intArrayOf(0, 0, 0, 0)
            ),
            0xFFFFFF00.toInt()
        ),
        TetrominoType.T to Tetromino(
            TetrominoType.T,
            arrayOf(
                intArrayOf(0, 0, 0, 0),
                intArrayOf(0, 1, 0, 0),
                intArrayOf(1, 1, 1, 0),
                intArrayOf(0, 0, 0, 0)
            ),
            0xFFAA00FF.toInt()
        ),
        TetrominoType.S to Tetromino(
            TetrominoType.S,
            arrayOf(
                intArrayOf(0, 0, 0, 0),
                intArrayOf(0, 1, 1, 0),
                intArrayOf(1, 1, 0, 0),
                intArrayOf(0, 0, 0, 0)
            ),
            0xFF00FF00.toInt()
        ),
        TetrominoType.Z to Tetromino(
            TetrominoType.Z,
            arrayOf(
                intArrayOf(0, 0, 0, 0),
                intArrayOf(1, 1, 0, 0),
                intArrayOf(0, 1, 1, 0),
                intArrayOf(0, 0, 0, 0)
            ),
            0xFFFF0000.toInt()
        ),
        TetrominoType.L to Tetromino(
            TetrominoType.L,
            arrayOf(
                intArrayOf(0, 0, 0, 0),
                intArrayOf(1, 0, 0, 0),
                intArrayOf(1, 1, 1, 0),
                intArrayOf(0, 0, 0, 0)
            ),
            0xFFFFA500.toInt()
        ),
        TetrominoType.J to Tetromino(
            TetrominoType.J,
            arrayOf(
                intArrayOf(0, 0, 0, 0),
                intArrayOf(0, 0, 1, 0),
                intArrayOf(1, 1, 1, 0),
                intArrayOf(0, 0, 0, 0)
            ),
            0xFF0000FF.toInt()
        )
    )

    fun random(): Tetromino = piezas[TetrominoType.values().random()]!!

    fun rotar(tetromino: Tetromino, sentidoHorario: Boolean = true): Tetromino {
        val original = tetromino.forma
        val rotada = Array(4) { IntArray(4) }
        for (i in 0..3) {
            for (j in 0..3) {
                if (sentidoHorario) rotada[j][3 - i] = original[i][j]
                else rotada[3 - j][i] = original[i][j]
            }
        }
        return tetromino.copy(forma = rotada)
    }
}