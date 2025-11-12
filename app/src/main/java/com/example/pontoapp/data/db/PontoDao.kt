package com.example.pontoapp.data.db

import androidx.room.*
import com.example.pontoapp.data.model.Ponto
import kotlinx.coroutines.flow.Flow

@Dao
interface PontoDao {
    @Insert
    suspend fun inserir(ponto: Ponto)

    @Query("SELECT * FROM pontos ORDER BY id DESC")
    fun listar(): Flow<List<Ponto>>
}
