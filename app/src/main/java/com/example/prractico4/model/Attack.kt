package com.example.prractico4.model

data class Attack(val lineasEliminadas: Int, val lineasBasuraEnviadas: Int) {
    companion object {
        fun fromLineasEliminadas(lineas: Int): Int = when (lineas) {
            1 -> 0
            2 -> 1
            3 -> 2
            4 -> 4
            else -> 0
        }
    }
}