package com.example.prontoleve.ui.theme.telas

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.prontoleve.ui.theme.componentes.*
import com.example.prontoleve.ui.theme.*

@Composable
fun TelaBuscar(
    categoria: String,
    termoBusca: String,
    aoMudarTermo: (String) -> Unit,
    aoAbrirMenu: () -> Unit,
    aoClicarBuscar: () -> Unit,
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
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(32.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
                    .border(1.dp, VermelhoBorda),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = categoria,
                    color = VermelhoPrincipal,
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp
                )
            }

            Spacer(modifier = Modifier.height(32.dp))

            TextField(
                value = termoBusca,
                onValueChange = aoMudarTermo,
                leadingIcon = {
                    Icon(Icons.Default.Search, contentDescription = null, tint = Color.Black)
                },
                placeholder = { Text("ovos") },
                singleLine = true,
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White,
                    focusedIndicatorColor = Color.Black,
                    unfocusedIndicatorColor = Color.Gray
                ),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(64.dp))

            CircularProgressIndicator(
                color = Color.Black,
                trackColor = Color.LightGray,
                strokeWidth = 6.dp,
                modifier = Modifier.size(64.dp)
            )

            Spacer(modifier = Modifier.height(64.dp))

            Box(
                modifier = Modifier
                    .width(180.dp)
                    .height(48.dp)
                    .background(SalmaoBotao)
                    .border(1.dp, VermelhoBorda)
                    .clickable { aoClicarBuscar() },
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "BUSCAR",
                    color = VermelhoPrincipal,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                )
            }
        }

        RodapeVoltar(aoVoltar = aoVoltar)
    }
}