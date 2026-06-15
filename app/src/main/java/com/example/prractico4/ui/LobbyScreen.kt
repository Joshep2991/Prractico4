package com.example.prractico4.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.prractico4.model.LobbyState

@Composable
fun LobbyScreen(
    lobbyState: LobbyState,
    onCreateSala: () -> Unit,
    onJoinSala: (String) -> Unit,
    onClearError: () -> Unit
) {
    var codigoInput by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Tetris Duel", style = MaterialTheme.typography.headlineLarge)
        Spacer(modifier = Modifier.height(32.dp))

        if (lobbyState.enEspera) {
            Text("Esperando oponente...", style = MaterialTheme.typography.headlineSmall)
            if (lobbyState.codigoSala.isNotEmpty()) {
                Text("Código de sala: ${lobbyState.codigoSala}", style = MaterialTheme.typography.titleLarge)
            }
            CircularProgressIndicator()
        } else {
            Button(onClick = onCreateSala, modifier = Modifier.fillMaxWidth()) {
                Text("Crear sala")
            }
            Spacer(modifier = Modifier.height(16.dp))
            OutlinedTextField(
                value = codigoInput,
                onValueChange = { codigoInput = it },
                label = { Text("Código de sala") },
                modifier = Modifier.fillMaxWidth()
            )
            Button(onClick = { onJoinSala(codigoInput) }, modifier = Modifier.fillMaxWidth()) {
                Text("Unirse a sala")
            }
        }

        lobbyState.error?.let { error ->
            Spacer(modifier = Modifier.height(16.dp))
            Text(error, color = MaterialTheme.colorScheme.error)
            Button(onClick = onClearError) { Text("OK") }
        }
    }
}