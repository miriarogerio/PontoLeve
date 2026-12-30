package com.example.prontoleve.dados

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [ReceitaEntidade::class], version = 1, exportSchema = false)
abstract class BancoDeDados : RoomDatabase() {
    abstract fun receitaDao(): ReceitaDao

    companion object {
        @Volatile
        private var INSTANCIA: BancoDeDados? = null

        fun obterInstancia(contexto: Context): BancoDeDados {
            return INSTANCIA ?: synchronized(this) {
                val instancia = Room.databaseBuilder(
                    contexto.applicationContext,
                    BancoDeDados::class.java,
                    "pontoleve_banco.db"
                ).build()
                INSTANCIA = instancia
                instancia
            }
        }
    }
}