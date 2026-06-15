package com.example.prractico4.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.prractico4.Prractico4Application
import com.example.prractico4.ui.theme.Prractico4Theme
import com.example.prractico4.viewmodel.GameViewModel
import com.example.prractico4.viewmodel.LobbyViewModel
import com.example.prractico4.viewmodel.factory.GameViewModelFactory
import com.example.prractico4.viewmodel.factory.LobbyViewModelFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val repository = (application as Prractico4Application).repository

        setContent {
            Prractico4Theme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    TetrisApp(repository)
                }
            }
        }
    }
}

@Composable
fun TetrisApp(repository: com.example.prractico4.repository.GameRepository) {
    val lobbyViewModel: LobbyViewModel = viewModel(factory = LobbyViewModelFactory(repository))
    val gameViewModel: GameViewModel = viewModel(factory = GameViewModelFactory(repository))

    val lobbyState by lobbyViewModel.state.collectAsState()
    val gameState by gameViewModel.state.collectAsState()

    if (lobbyState.partidaIniciada) {
        GameScreen(
            gameState = gameState,
            onMoveLeft = { gameViewModel.moverIzquierda() },
            onMoveRight = { gameViewModel.moverDerecha() },
            onRotate = { gameViewModel.rotar() },
            onHardDrop = { gameViewModel.caerInstantanea() },
            onBackToLobby = {
                lobbyViewModel.reiniciar()
                gameViewModel.reiniciar()
            }
        )
        if (gameState.juegoActivo && gameState.tiempoInicio == 0L) {
            gameViewModel.iniciarJuego()
        }
    } else {
        LobbyScreen(
            lobbyState = lobbyState,
            onCreateSala = { lobbyViewModel.crearSala() },
            onJoinSala = { codigo -> lobbyViewModel.unirseSala(codigo) },
            onClearError = { lobbyViewModel.limpiarError() }
        )
    }
}