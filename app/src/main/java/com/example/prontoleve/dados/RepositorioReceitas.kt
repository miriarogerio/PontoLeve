package com.example.prontoleve.dados


import com.example.prontoleve.dados.ReceitaDao
import com.example.prontoleve.dados.ReceitaEntidade
import com.example.prontoleve.modelo.FiltroBusca
import kotlinx.coroutines.flow.Flow

class RepositorioReceitas(private val receitaDao: ReceitaDao) {

    suspend fun salvarReceita(receita: ReceitaEntidade): Long {
        // Ponto futuro para sincronizar com banco externo (API/Firebase)
        return receitaDao.inserirReceita(receita)
    }

    suspend fun obterReceitaPorId(id: Int): ReceitaEntidade? {
        return receitaDao.buscarPorId(id)
    }

    fun buscarReceitas(
        categoria: String,
        termoBusca: String,
        filtro: FiltroBusca
    ): Flow<List<ReceitaEntidade>> {
        return receitaDao.buscarComFiltros(
            categoria = categoria,
            termo = termoBusca,
            caloriasMax = filtro.caloriasMaximas,
            exigeSemSal = filtro.semSal,
            exigeSemAlho = filtro.semAlho,
            exigeSemCebola = filtro.semCebola,
            exigeSemCheiroVerde = filtro.semCheiroVerde,
            exigeSemLactose = filtro.semLactose,
            exigeSemGluten = filtro.semGluten,
            exigeSemFrutose = filtro.semFrutose,
            exigeSemCafeina = filtro.semCafeina
        )
    }
}