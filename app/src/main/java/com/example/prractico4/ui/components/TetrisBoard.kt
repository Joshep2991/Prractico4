package com.example.prractico4.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.prractico4.model.Board
import com.example.prractico4.model.Tetromino

@Composable
fun TetrisBoard(
    board: Board,
    piezaActual: Tetromino,
    posX: Int,
    posY: Int,
    modifier: Modifier = Modifier
) {
    val tamanoCelda = 30.dp
    val ancho = board.ancho * tamanoCelda
    val alto = board.alto * tamanoCelda

    Canvas(
        modifier = modifier
            .width(ancho)
            .height(alto)
    ) {
        val celdaPx = tamanoCelda.toPx()
        // Celdas fijas
        for (fila in 0 until board.alto) {
            for (col in 0 until board.ancho) {
                val color = when (val valor = board.celdas[fila][col]) {
                    0 -> Color.DarkGray
                    -1 -> Color.Gray.copy(alpha = 0.7f)
                    else -> Color(valor)
                }
                drawRect(
                    color = color,
                    topLeft = Offset(col * celdaPx, fila * celdaPx),
                    size = Size(celdaPx, celdaPx),
                    style = androidx.compose.ui.graphics.drawscope.Fill
                )
                drawRect(
                    color = Color.Black,
                    topLeft = Offset(col * celdaPx, fila * celdaPx),
                    size = Size(celdaPx, celdaPx),
                    style = androidx.compose.ui.graphics.drawscope.Stroke(width = 1f)
                )
            }
        }
        // Pieza actual
        for (i in 0..3) {
            for (j in 0..3) {
                if (piezaActual.forma[i][j] == 1) {
                    val x = (posX + j) * celdaPx
                    val y = (posY + i) * celdaPx
                    drawRect(
                        color = Color(piezaActual.color),
                        topLeft = Offset(x, y),
                        size = Size(celdaPx, celdaPx),
                        style = androidx.compose.ui.graphics.drawscope.Fill
                    )
                    drawRect(
                        color = Color.Black,
                        topLeft = Offset(x, y),
                        size = Size(celdaPx, celdaPx),
                        style = androidx.compose.ui.graphics.drawscope.Stroke(width = 1f)
                    )
                }
            }
        }
    }
}