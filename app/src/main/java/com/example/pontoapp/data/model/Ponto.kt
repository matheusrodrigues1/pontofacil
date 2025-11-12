package com.example.pontoapp.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.*

@Entity(tableName = "pontos")
data class Ponto(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val tipo: String, // "entrada", "saída", "volta"
    val horario: String,
    val data: String
)
