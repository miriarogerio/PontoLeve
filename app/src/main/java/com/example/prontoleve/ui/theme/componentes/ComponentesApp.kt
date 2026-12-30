package com.example.prontoleve.ui.theme.componentes


import androidx.compose.foundation.Canvas
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.prontoleve.modelo.FiltroBusca
import com.example.prontoleve.ui.theme.CinzaClaroMenu
import com.example.prontoleve.ui.theme.VermelhoBorda
import com.example.prontoleve.ui.theme.VermelhoPrincipal


@Composable
fun CabecalhoApp(aoClicarMenu: () -> Unit,
                 align: Modifier.Companion.(Alignment) -> Modifier = { this }) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp)
    ) {
        IconButton(
            onClick = aoClicarMenu,
            modifier = Modifier.align(Alignment.CenterStart)
        ) {
            Icon(
                imageVector = Icons.Default.Menu,
                contentDescription = "Abrir filtros",
                tint = Color.Black,
                modifier = Modifier.size(32.dp)
            )
        }

        LogoCircularPontoLeve(
            modifier = Modifier.align(Alignment.Center)
        )
    }
}

@Composable
fun LogoCircularPontoLeve(modifier: Modifier = Modifier) {
    val gradiente = Brush.linearGradient(
        colors = listOf(Color(0xFFFFD180), Color(0xFFFF8A65))
    )
    Canvas(modifier = modifier.size(54.dp)) {
        drawArc(
            brush = gradiente,
            startAngle = 30f,
            sweepAngle = 290f,
            useCenter = false,
            style = Stroke(width = 6f, cap = StrokeCap.Round)
        )
        drawArc(
            brush = gradiente,
            startAngle = 120f,
            sweepAngle = 210f,
            useCenter = false,
            style = Stroke(width = 4f, cap = StrokeCap.Round),
            topLeft = androidx.compose.ui.geometry.Offset(10f, 10f),
            size = androidx.compose.ui.geometry.Size(size.width - 20f, size.height - 20f)
        )
    }
}

@Composable
fun RodapeVoltar(aoVoltar: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp),
        contentAlignment = Alignment.Center
    ) {
        IconButton(onClick = aoVoltar) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowLeft,
                contentDescription = "Voltar",
                tint = VermelhoPrincipal,
                modifier = Modifier.size(40.dp)
            )
        }
    }
}

@Composable
fun GavetaFiltros(
    filtroAtual: FiltroBusca,
    aoSalvarFiltro: (FiltroBusca) -> Unit
) {
    var caloriasTexto by remember(filtroAtual) {
        mutableStateOf(filtroAtual.caloriasMaximas?.toString() ?: "")
    }
    var semSal by remember(filtroAtual) { mutableStateOf(filtroAtual.semSal) }
    var semAlho by remember(filtroAtual) { mutableStateOf(filtroAtual.semAlho) }
    var semCebola by remember(filtroAtual) { mutableStateOf(filtroAtual.semCebola) }
    var semCheiroVerde by remember(filtroAtual) { mutableStateOf(filtroAtual.semCheiroVerde) }
    var semLactose by remember(filtroAtual) { mutableStateOf(filtroAtual.semLactose) }
    var semGluten by remember(filtroAtual) { mutableStateOf(filtroAtual.semGluten) }
    var semFrutose by remember(filtroAtual) { mutableStateOf(filtroAtual.semFrutose) }
    var semCafeina by remember(filtroAtual) { mutableStateOf(filtroAtual.semCafeina) }

    ModalDrawerSheet(
        drawerContainerColor = CinzaClaroMenu,
        modifier = Modifier.width(260.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(Icons.Default.Menu, contentDescription = null, tint = Color.Black)
                Spacer(modifier = Modifier.width(16.dp))
                Text(
                    text = "FILTROS",
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF424242),
                    fontSize = 18.sp
                )
            }

            Spacer(modifier = Modifier.height(24.dp))
            Text("CALORIAS", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = Color.Black)
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = caloriasTexto,
                onValueChange = { caloriasTexto = it.filter { c -> c.isDigit() } },
                placeholder = { Text("Ex: 100") },
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White,
                    focusedBorderColor = VermelhoBorda,
                    unfocusedBorderColor = VermelhoBorda
                ),
                shape = RoundedCornerShape(6.dp),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(20.dp))
            Text("SEM TEMPERO", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = Color.Black)
            ItemCheckboxFiltro("SAL", semSal) { semSal = it }
            ItemCheckboxFiltro("ALHO", semAlho) { semAlho = it }
            ItemCheckboxFiltro("CEBOLA", semCebola) { semCebola = it }
            ItemCheckboxFiltro("CHEIRO_VERDE", semCheiroVerde) { semCheiroVerde = it }

            Spacer(modifier = Modifier.height(16.dp))
            Text("INTOLERÂNCIA", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = Color.Black)
            ItemCheckboxFiltro("LACTOSE", semLactose) { semLactose = it }
            ItemCheckboxFiltro("GLÚTEN", semGluten) { semGluten = it }
            ItemCheckboxFiltro("FRUTOSE", semFrutose) { semFrutose = it }
            ItemCheckboxFiltro("CAFEINA", semCafeina) { semCafeina = it }

            Spacer(modifier = Modifier.height(24.dp))
            Button(
                onClick = {
                    aoSalvarFiltro(
                        FiltroBusca(
                            caloriasMaximas = caloriasTexto.toIntOrNull(),
                            semSal = semSal,
                            semAlho = semAlho,
                            semCebola = semCebola,
                            semCheiroVerde = semCheiroVerde,
                            semLactose = semLactose,
                            semGluten = semGluten,
                            semFrutose = semFrutose,
                            semCafeina = semCafeina
                        )
                    )
                },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFCD5C5C)),
                shape = RoundedCornerShape(2.dp),
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .width(120.dp)
            ) {
                Text("SALVAR", color = Color.White, fontWeight = FontWeight.Bold)
            }
        }
    }
}



@Composable
private fun ItemCheckboxFiltro(
    texto: String,
    marcado: Boolean,
    aoMudar: (Boolean) -> Unit
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .clickable { aoMudar(!marcado) }
            .padding(vertical = 2.dp)
    ) {
        Checkbox(
            checked = marcado,
            onCheckedChange = aoMudar,
            colors = CheckboxDefaults.colors(
                checkedColor = Color.White,
                uncheckedColor = Color.White,
                checkmarkColor = VermelhoPrincipal
            ),
            modifier = Modifier.size(28.dp)
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(text = texto, fontWeight = FontWeight.Bold, fontSize = 13.sp, color = Color.Black)
    }
}