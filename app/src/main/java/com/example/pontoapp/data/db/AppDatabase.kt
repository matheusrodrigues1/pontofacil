package com.example.pontoapp.data.db

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.pontoapp.data.model.Ponto

@Database(entities = [Ponto::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun pontoDao(): PontoDao
}
