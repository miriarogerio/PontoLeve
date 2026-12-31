
package com.example.prontoleve

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.prontoleve.dados.BancoDeDados
import com.example.prontoleve.dados.RepositorioReceitas
import com.example.prontoleve.navegacao.NavegacaoApp
import com.example.prontoleve.ui.theme.PontoLeveTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val banco = BancoDeDados.obterInstancia(
            applicationContext
        )

        val repositorio = RepositorioReceitas(
            banco.receitaDao()
        )

        setContent {
            PontoLeveTheme {
                NavegacaoApp(
                    repositorio = repositorio
                )
            }
        }
    }
}
