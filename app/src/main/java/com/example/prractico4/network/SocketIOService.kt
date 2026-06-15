package com.example.prractico4.network

import io.socket.client.IO
import io.socket.client.Socket
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow
import org.json.JSONObject
import java.net.URISyntaxException

class SocketIOService {
    private var socket: Socket? = null
    private val _eventos = Channel<SocketEvent>(Channel.BUFFERED)
    val eventos = _eventos.receiveAsFlow()

    sealed class SocketEvent {
        data class Conectado(val id: String) : SocketEvent()
        data class SalaCreada(val codigo: String) : SocketEvent()
        data class UnionExitosa(val sala: String) : SocketEvent()
        data class PartidaIniciada(val oponenteId: String) : SocketEvent()
        data class AtaqueRecibido(val lineasBasura: Int) : SocketEvent()
        data class DerrotaRecibida(val razon: String) : SocketEvent()
        data class OponenteDesconectado(val motivo: String) : SocketEvent()
        data class Error(val mensaje: String) : SocketEvent()
    }

    fun conectar(serverUrl: String = "http://10.0.2.2:3000") {
        try {
            val opts = IO.Options.builder().build()
            socket = IO.socket(serverUrl, opts)
            socket?.on(Socket.EVENT_CONNECT) {
                _eventos.trySend(SocketEvent.Conectado(socket?.id() ?: ""))
            }
            socket?.on("sala_creada") { args ->
                _eventos.trySend(SocketEvent.SalaCreada(args[0] as String))
            }
            socket?.on("union_exitosa") { args ->
                _eventos.trySend(SocketEvent.UnionExitosa(args[0] as String))
            }
            socket?.on("inicio_partida") { args ->
                _eventos.trySend(SocketEvent.PartidaIniciada(args[0] as String))
            }
            socket?.on("ataque") { args ->
                val data = args[0] as JSONObject
                _eventos.trySend(SocketEvent.AtaqueRecibido(data.getInt("lineasBasura")))
            }
            socket?.on("derrota") { args ->
                _eventos.trySend(SocketEvent.DerrotaRecibida(args[0] as String))
            }
            socket?.on("oponente_desconectado") { args ->
                _eventos.trySend(SocketEvent.OponenteDesconectado(args[0] as String))
            }
            socket?.on(Socket.EVENT_CONNECT_ERROR) { args ->
                _eventos.trySend(SocketEvent.Error("Error de conexión: ${args[0]}"))
            }
            socket?.connect()
        } catch (e: URISyntaxException) {
            _eventos.trySend(SocketEvent.Error("URL inválida: ${e.message}"))
        }
    }

    fun crearSala() = socket?.emit("crear_sala")
    fun unirseSala(codigo: String) = socket?.emit("unirse_sala", codigo)

    fun enviarAtaque(lineasEliminadas: Int) {
        val lineasBasura = when (lineasEliminadas) {
            1 -> 0
            2 -> 1
            3 -> 2
            4 -> 4
            else -> 0
        }
        if (lineasBasura > 0) {
            val data = JSONObject().put("lineasBasura", lineasBasura)
            socket?.emit("ataque", data)
        }
    }

    fun enviarDerrota(razon: String = "perdiste") = socket?.emit("derrota", razon)
    fun desconectar() {
        socket?.disconnect()
        socket?.off()
    }
}