package com.example.pontoapp.repository

import androidx.room.Room
import android.content.Context
import com.example.pontoapp.data.api.RetrofitClient
import com.example.pontoapp.data.db.AppDatabase
import com.example.pontoapp.data.model.Ponto
import kotlinx.coroutines.flow.Flow

class PontoRepository(context: Context) {

    private val db = Room.databaseBuilder(
        context,
        AppDatabase::class.java,
        "ponto_db"
    ).fallbackToDestructiveMigration()
        .build()

    private val pontoDao = db.pontoDao()
    private val api = RetrofitClient.api

    suspend fun registrarPonto(tipo: String, data: String, hora: String) {
        val ponto = Ponto(tipo = tipo, data = data, horario = hora)
        pontoDao.inserir(ponto)
    }

    fun listarPontos(): Flow<List<Ponto>> = pontoDao.listar()

    suspend fun carregarUsuariosAPI() = api.getUsers()
}
