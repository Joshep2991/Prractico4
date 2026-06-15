package com.example.prractico4.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.prractico4.model.GameState
import com.example.prractico4.ui.components.GameControls
import com.example.prractico4.ui.components.NextPiecePreview
import com.example.prractico4.ui.components.TetrisBoard

@Composable
fun GameScreen(
    gameState: GameState,
    onMoveLeft: () -> Unit,
    onMoveRight: () -> Unit,
    onRotate: () -> Unit,
    onHardDrop: () -> Unit,
    onBackToLobby: () -> Unit
) {
    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier.fillMaxSize().padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                TetrisBoard(
                    board = gameState.tablero,
                    piezaActual = gameState.piezaActual,
                    posX = gameState.posX,
                    posY = gameState.posY,
                    modifier = Modifier.weight(2f)
                )
                Spacer(modifier = Modifier.width(16.dp))
                Column(
                    modifier = Modifier.weight(1f),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("Siguiente", style = MaterialTheme.typography.titleMedium)
                    NextPiecePreview(pieza = gameState.siguientePieza)
                    Spacer(modifier = Modifier.height(16.dp))
                    Text("Puntaje: ${gameState.puntaje}", style = MaterialTheme.typography.bodyLarge)
                    Text("Líneas: ${gameState.lineasEliminadas}", style = MaterialTheme.typography.bodyLarge)
                    Text("Estado oponente: ${if (gameState.oponenteConectado) "Conectado" else "Desconectado"}")
                    Spacer(modifier = Modifier.height(16.dp))
                    GameControls(
                        onLeft = onMoveLeft,
                        onRight = onMoveRight,
                        onRotate = onRotate,
                        onHardDrop = onHardDrop
                    )
                }
            }
        }

        if (!gameState.juegoActivo) {
            ResultScreen(
                puntaje = gameState.puntaje,
                lineas = gameState.lineasEliminadas,
                duracionSegundos = if (gameState.tiempoInicio > 0)
                    (System.currentTimeMillis() - gameState.tiempoInicio) / 1000 else 0,
                esGanador = false
            ) {
                onBackToLobby()
            }
        }
    }
}