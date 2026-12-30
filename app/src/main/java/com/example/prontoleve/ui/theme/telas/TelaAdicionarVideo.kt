package com.example.prontoleve.ui.theme.telas

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.prontoleve.ui.theme.componentes.*
import com.example.prontoleve.ui.theme.*

@Composable
fun TelaAdicionarVideo(
    videoUri: String,
    aoSelecionarVideo: (String) -> Unit,
    aoAbrirMenu: () -> Unit,
    aoSalvar: () -> Unit,
    aoVoltar: () -> Unit
) {
    val seletorVideo = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        uri?.let { aoSelecionarVideo(it.toString()) }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {

                CabecalhoApp(
        aoClicarMenu = aoAbrirMenu)

        Column(
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "VÍDEO",
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp,
                modifier = Modifier.align(Alignment.Start)
            )
            Spacer(modifier = Modifier.height(8.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(340.dp)
                    .background(CinzaFundoVideo)
                    .border(1.dp, VermelhoBorda)
                    .clickable { seletorVideo.launch("video/*") },
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = if (videoUri.isEmpty()) "Toque para selecionar um vídeo" else "Vídeo selecionado!\nToque para trocar",
                    color = CinzaTexto,
                    fontWeight = FontWeight.Medium
                )
            }

            Spacer(modifier = Modifier.height(32.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
                    .border(1.dp, VermelhoBorda)
                    .clickable { aoSalvar() },
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "SALVAR",
                    color = VermelhoPrincipal,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )
            }
        }

        RodapeVoltar(aoVoltar = aoVoltar)
    }
}