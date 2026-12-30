package com.example.prontoleve.ui.theme


import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val EsquemaCores = lightColorScheme(
    primary = VermelhoPrincipal,
    secondary = SalmaoBotao,
    background = Branco,
    surface = Branco,
    onPrimary = Branco,
    onSecondary = VermelhoPrincipal,
    onBackground = Preto,
    onSurface = Preto
)

@Composable
fun PontoLeveTheme(
    conteudo: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = EsquemaCores,
        typography = TipografiaPontoLeve,
        content = conteudo
    )
}
