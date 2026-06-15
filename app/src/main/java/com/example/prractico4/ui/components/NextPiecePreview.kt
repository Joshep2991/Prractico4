package com.example.prractico4.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.prractico4.model.Tetromino

@Composable
fun NextPiecePreview(pieza: Tetromino, modifier: Modifier = Modifier) {
    val tamanoCelda = 20.dp
    Canvas(modifier = modifier.size(120.dp, 120.dp)) {
        val celdaPx = tamanoCelda.toPx()
        val inicioX = (size.width - (4 * celdaPx)) / 2
        val inicioY = (size.height - (4 * celdaPx)) / 2
        for (i in 0..3) {
            for (j in 0..3) {
                if (pieza.forma[i][j] == 1) {
                    drawRect(
                        color = Color(pieza.color),
                        topLeft = Offset(inicioX + j * celdaPx, inicioY + i * celdaPx),
                        size = Size(celdaPx, celdaPx),
                        style = androidx.compose.ui.graphics.drawscope.Fill
                    )
                    drawRect(
                        color = Color.Black,
                        topLeft = Offset(inicioX + j * celdaPx, inicioY + i * celdaPx),
                        size = Size(celdaPx, celdaPx),
                        style = androidx.compose.ui.graphics.drawscope.Stroke(width = 1f)
                    )
                }
            }
        }
    }
}