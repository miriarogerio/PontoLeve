package com.example.prontoleve.dados

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface ReceitaDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun inserirReceita(receita: ReceitaEntidade): Long

    @Query("SELECT * FROM receitas WHERE id = :idReceita LIMIT 1")
    suspend fun buscarPorId(idReceita: Int): ReceitaEntidade?

    @Query("""
        SELECT * FROM receitas
        WHERE (:categoria = '' OR categoria = :categoria)
        AND (:termo = '' OR nome LIKE '%' || :termo || '%' OR ingredientes LIKE '%' || :termo || '%')
        AND (:caloriasMax IS NULL OR calorias <= :caloriasMax)
        AND (:exigeSemSal = 0 OR semSal = 1)
        AND (:exigeSemAlho = 0 OR semAlho = 1)
        AND (:exigeSemCebola = 0 OR semCebola = 1)
        AND (:exigeSemCheiroVerde = 0 OR semCheiroVerde = 1)
        AND (:exigeSemLactose = 0 OR semLactose = 1)
        AND (:exigeSemGluten = 0 OR semGluten = 1)
        AND (:exigeSemFrutose = 0 OR semFrutose = 1)
        AND (:exigeSemCafeina = 0 OR semCafeina = 1)
        ORDER BY id DESC
    """)
    fun buscarComFiltros(
        categoria: String,
        termo: String,
        caloriasMax: Int?,
        exigeSemSal: Boolean,
        exigeSemAlho: Boolean,
        exigeSemCebola: Boolean,
        exigeSemCheiroVerde: Boolean,
        exigeSemLactose: Boolean,
        exigeSemGluten: Boolean,
        exigeSemFrutose: Boolean,
        exigeSemCafeina: Boolean
    ): Flow<List<ReceitaEntidade>>
}