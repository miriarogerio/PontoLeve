package com.example.prontoleve.ui.theme.telas

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddAPhoto
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.prontoleve.ui.theme.componentes.*
import com.example.prontoleve.ui.theme.*


@Composable
fun TelaAdicionarReceita(
    categoria: String,
    aoMudarCategoria: (String) -> Unit,
    nome: String,
    aoMudarNome: (String) -> Unit,
    ingredientes: String,
    aoMudarIngredientes: (String) -> Unit,
    modoPreparo: String,
    aoMudarModoPreparo: (String) -> Unit,
    aoAbrirMenu: () -> Unit,
    aoAvancarParaVideo: () -> Unit,
    aoVoltar: () -> Unit
) {
    val opcoesCategoria = listOf("CAFÉ DA MANHÃ", "ALMOÇO", "LANCHE", "JANTA")
    var menuAberto by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        CabecalhoApp(aoClicarMenu = aoAbrirMenu)

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp)
        ) {
            // Ícone da câmera para avançar para a tela de vídeo
            IconButton(
                onClick = aoAvancarParaVideo,
                modifier = Modifier.size(48.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.AddAPhoto,
                    contentDescription = "Adicionar vídeo",
                    tint = Color.Black,
                    modifier = Modifier.size(36.dp)
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Seletor de Categoria
            Box(modifier = Modifier.fillMaxWidth()) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp)
                        .border(1.dp, VermelhoBorda)
                        .clickable { menuAberto = true },
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier.weight(1f),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = if (categoria.isEmpty()) "CATEGORIA" else categoria,
                            color = CinzaTexto,
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp
                        )
                    }
                    Box(
                        modifier = Modifier
                            .width(54.dp)
                            .fillMaxHeight()
                            .border(1.dp, VermelhoBorda),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.KeyboardArrowDown,
                            contentDescription = "Selecionar categoria",
                            tint = VermelhoPrincipal,
                            modifier = Modifier.size(32.dp)
                        )
                    }
                }
                DropdownMenu(
                    expanded = menuAberto,
                    onDismissRequest = { menuAberto = false }
                ) {
                    opcoesCategoria.forEach { opcao ->
                        DropdownMenuItem(
                            text = { Text(opcao) },
                            onClick = {
                                aoMudarCategoria(opcao)
                                menuAberto = false
                            }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))
            Text("NOME DO PRATO", color = CinzaTexto, fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Spacer(modifier = Modifier.height(6.dp))
            OutlinedTextField(
                value = nome,
                onValueChange = aoMudarNome,
                placeholder = { Text("Ex: OVO FRITO") },
                singleLine = true,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = VermelhoBorda,
                    unfocusedBorderColor = VermelhoBorda
                ),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))
            Text("INGREDIENTES", color = CinzaTexto, fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Spacer(modifier = Modifier.height(6.dp))
            OutlinedTextField(
                value = ingredientes,
                onValueChange = aoMudarIngredientes,
                placeholder = { Text("• 1 ovo\n• 1 colher (chá) de gordura\n• Sal a gosto") },
                minLines = 4,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = VermelhoBorda,
                    unfocusedBorderColor = VermelhoBorda
                ),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))
            Text("MODO DE PREPARO", color = CinzaTexto, fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Spacer(modifier = Modifier.height(6.dp))
            OutlinedTextField(
                value = modoPreparo,
                onValueChange = aoMudarModoPreparo,
                placeholder = { Text("1. Aqueça a frigideira...\n2. Quebre o ovo...") },
                minLines = 6,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = VermelhoBorda,
                    unfocusedBorderColor = VermelhoBorda
                ),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))
            Button(
                onClick = aoAvancarParaVideo,
                colors = ButtonDefaults.buttonColors(containerColor = SalmaoBotao),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
                    .border(1.dp, VermelhoBorda)
            ) {
                Text("AVANÇAR PARA VÍDEO", color = VermelhoPrincipal, fontWeight = FontWeight.Bold)
            }
        }

        RodapeVoltar(aoVoltar = aoVoltar)
    }
}
