package com.example.prontoleve.dados

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "receitas")
data class ReceitaEntidade(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val nome: String,
    val categoria: String, // "CAFÉ DA MANHÃ", "ALMOÇO", "LANCHE", "JANTA"
    val ingredientes: String,
    val modoPreparo: String,
    val calorias: Int = 0,
    val caminhoVideoUri: String = "",
    // Restrições / Sem tempero (true = não contém / abrange a restrição)
    val semSal: Boolean = false,
    val semAlho: Boolean = false,
    val semCebola: Boolean = false,
    val semCheiroVerde: Boolean = false,
    val semLactose: Boolean = false,
    val semGluten: Boolean = false,
    val semFrutose: Boolean = false,
    val semCafeina: Boolean = false,
    val favorita: Boolean = false
)