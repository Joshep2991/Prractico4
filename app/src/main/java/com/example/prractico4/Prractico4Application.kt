package com.example.prractico4

import android.app.Application
import com.example.prractico4.network.SocketIOService
import com.example.prractico4.repository.GameRepository
import com.example.prractico4.repository.GameRepositoryImpl

class Prractico4Application : Application() {
    lateinit var repository: GameRepository
        private set

    override fun onCreate() {
        super.onCreate()
        val socketService = SocketIOService()
        repository = GameRepositoryImpl(socketService)
    }
}