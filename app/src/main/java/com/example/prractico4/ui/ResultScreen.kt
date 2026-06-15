package com.example.prractico4.ui

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun ResultScreen(
    puntaje: Int,
    lineas: Int,
    duracionSegundos: Long,
    esGanador: Boolean,
    onReplay: () -> Unit
) {
    val infiniteTransition = rememberInfiniteTransition()
    val color1 by infiniteTransition.animateColor(
        initialValue = Color.Red,
        targetValue = Color.Yellow,
        animationSpec = infiniteRepeatable(
            animation = tween(500, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        )
    )
    val color2 by infiniteTransition.animateColor(
        initialValue = Color.Cyan,
        targetValue = Color.Magenta,
        animationSpec = infiniteRepeatable(
            animation = tween(700),
            repeatMode = RepeatMode.Reverse
        )
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.radialGradient(
                    colors = listOf(color1, color2, Color.Black),
                    radius = 1000f,
                    center = Offset(200f, 200f)
                )
            )
    ) {
        Column(
            modifier = Modifier.align(Alignment.Center),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "3333333333333333337777777777777777777777!!!!!!!!!!!!!!!",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                textAlign = TextAlign.Center,
                modifier = Modifier.background(
                    brush = Brush.horizontalGradient(listOf(color1, color2))
                )
            )
            Spacer(modifier = Modifier.height(32.dp))
            Text("Puntaje: $puntaje", fontSize = 20.sp, color = Color.White)
            Text("Líneas eliminadas: $lineas", fontSize = 20.sp, color = Color.White)
            Text("Duración: ${duracionSegundos} segundos", fontSize = 20.sp, color = Color.White)
            Spacer(modifier = Modifier.height(32.dp))
            Button(onClick = onReplay) {
                Text("Volver al lobby")
            }
        }
    }
}