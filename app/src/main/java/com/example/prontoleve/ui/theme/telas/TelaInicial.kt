package com.example.prontoleve.ui.theme.telas

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.prontoleve.ui.theme.componentes.*
import com.example.prontoleve.ui.theme.*

@Composable
fun TelaInicial(
    aoAbrirMenu: () -> Unit,
    aoSelecionarCategoria: (String) -> Unit,
    aoClicarAdicionarReceita: () -> Unit,
    aoVoltar: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        CabecalhoApp(aoClicarMenu = aoAbrirMenu)

        Column(
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = 24.dp)
        ) {
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "BUSCAR POR",
                color = Color(0xFFBDBDBD),
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp
            )
            Spacer(modifier = Modifier.height(12.dp))

            // Grade 2x2 de categorias
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                CartaoCategoria("CAFE DA\nMANHA", Modifier.weight(1f)) {
                    aoSelecionarCategoria("CAFÉ DA MANHÃ")
                }
                CartaoCategoria("ALMOÇO", Modifier.weight(1f)) {
                    aoSelecionarCategoria("ALMOÇO")
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                CartaoCategoria("LANCHE", Modifier.weight(1f)) {
                    aoSelecionarCategoria("LANCHE")
                }
                CartaoCategoria("JANTA", Modifier.weight(1f)) {
                    aoSelecionarCategoria("JANTA")
                }
            }

            Spacer(modifier = Modifier.height(48.dp))

            // Botão ADICIONAR RECEITA
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
                    .background(SalmaoBotao)
                    .border(1.dp, VermelhoBorda)
                    .clickable { aoClicarAdicionarReceita() },
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "ADICIONAR RECEITA",
                    color = VermelhoPrincipal,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                )
            }
        }

        RodapeVoltar(aoVoltar = aoVoltar)
    }
}

@Composable
private fun CartaoCategoria(
    titulo: String,
    modifier: Modifier = Modifier,
    aoClicar: () -> Unit
) {
    Box(
        modifier = modifier
            .aspectRatio(1.1f)
            .border(2.dp, VermelhoBorda)
            .clickable { aoClicar() },
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = titulo,
            color = CinzaTexto,
            fontWeight = FontWeight.Bold,
            fontSize = 18.sp,
            textAlign = TextAlign.Center
        )
    }
}