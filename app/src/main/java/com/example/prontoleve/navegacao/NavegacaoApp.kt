package com.example.prontoleve.navegacao

import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.*
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.prontoleve.dados.RepositorioReceitas
import com.example.prontoleve.dados.ReceitaEntidade
import com.example.prontoleve.modelo.FiltroBusca
import com.example.prontoleve.ui.theme.componentes.GavetaFiltros
import com.example.prontoleve.ui.theme.telas.*
import kotlinx.coroutines.launch

@Composable
fun NavegacaoApp(repositorio: RepositorioReceitas) {
    val controlador = rememberNavController()
    val estadoGaveta = rememberDrawerState(DrawerValue.Closed)
    val escopo = rememberCoroutineScope()

    // Estado compartilhado de filtros e cadastro
    var filtroBusca by remember { mutableStateOf(FiltroBusca()) }
    var categoriaBusca by remember { mutableStateOf("CAFÉ DA MANHÃ") }
    var termoBusca by remember { mutableStateOf("") }

    var novaCategoria by remember { mutableStateOf("CAFÉ DA MANHÃ") }
    var novoNome by remember { mutableStateOf("") }
    var novosIngredientes by remember { mutableStateOf("") }
    var novoModoPreparo by remember { mutableStateOf("") }
    var novoVideoUri by remember { mutableStateOf("") }

    val abrirMenu: () -> Unit = {
        escopo.launch { estadoGaveta.open() }
    }

    ModalNavigationDrawer(
        drawerState = estadoGaveta,
        drawerContent = {
            GavetaFiltros(
                filtroAtual = filtroBusca,
                aoSalvarFiltro = { novoFiltro ->
                    filtroBusca = novoFiltro
                    escopo.launch { estadoGaveta.close() }
                }
            )
        }
    ) {
        NavHost(navController = controlador, startDestination = "inicio") {

            composable("inicio") {
                TelaInicial(
                    aoAbrirMenu = abrirMenu,
                    aoSelecionarCategoria = { cat ->
                        categoriaBusca = cat
                        controlador.navigate("buscar")
                    },
                    aoClicarAdicionarReceita = {
                        controlador.navigate("adicionar_receita")
                    },
                    aoVoltar = { }
                )
            }

            composable("adicionar_receita") {
                TelaAdicionarReceita(
                    categoria = novaCategoria,
                    aoMudarCategoria = { novaCategoria = it },
                    nome = novoNome,
                    aoMudarNome = { novoNome = it },
                    ingredientes = novosIngredientes,
                    aoMudarIngredientes = { novosIngredientes = it },
                    modoPreparo = novoModoPreparo,
                    aoMudarModoPreparo = { novoModoPreparo = it },
                    aoAbrirMenu = abrirMenu,
                    aoAvancarParaVideo = { controlador.navigate("adicionar_video") },
                    aoVoltar = { controlador.popBackStack() }
                )
            }

            composable("adicionar_video") {
                TelaAdicionarVideo(
                    videoUri = novoVideoUri,
                    aoSelecionarVideo = { novoVideoUri = it },
                    aoAbrirMenu = abrirMenu,
                    aoSalvar = {
                        escopo.launch {
                            repositorio.salvarReceita(
                                ReceitaEntidade(
                                    nome = novoNome.ifBlank { "Receita sem nome" },
                                    categoria = novaCategoria,
                                    ingredientes = novosIngredientes,
                                    modoPreparo = novoModoPreparo,
                                    calorias = filtroBusca.caloriasMaximas ?: 100,
                                    caminhoVideoUri = novoVideoUri,
                                    semSal = filtroBusca.semSal,
                                    semAlho = filtroBusca.semAlho,
                                    semCebola = filtroBusca.semCebola,
                                    semCheiroVerde = filtroBusca.semCheiroVerde,
                                    semLactose = filtroBusca.semLactose,
                                    semGluten = filtroBusca.semGluten,
                                    semFrutose = filtroBusca.semFrutose,
                                    semCafeina = filtroBusca.semCafeina
                                )
                            )
                            // Limpa os campos após salvar
                            novoNome = ""
                            novosIngredientes = ""
                            novoModoPreparo = ""
                            novoVideoUri = ""
                            controlador.navigate("receita_salva")
                        }
                    },
                    aoVoltar = { controlador.popBackStack() }
                )
            }

            composable("receita_salva") {
                TelaReceitaSalva(
                    aoAbrirMenu = abrirMenu,
                    aoExplorarReceitas = {
                        controlador.navigate("inicio") {
                            popUpTo("inicio") { inclusive = true }
                        }
                    }
                )
            }

            composable("buscar") {
                TelaBuscar(
                    categoria = categoriaBusca,
                    termoBusca = termoBusca,
                    aoMudarTermo = { termoBusca = it },
                    aoAbrirMenu = abrirMenu,
                    aoClicarBuscar = { controlador.navigate("resultados") },
                    aoVoltar = { controlador.popBackStack() }
                )
            }

            composable("resultados") {
                val listaReceitas by repositorio
                    .buscarReceitas(categoriaBusca, termoBusca, filtroBusca)
                    .collectAsState(initial = emptyList())

                TelaResultados(
                    categoria = categoriaBusca,
                    aoMudarCategoria = { categoriaBusca = it },
                    termoBusca = termoBusca,
                    aoMudarTermo = { termoBusca = it },
                    receitas = listaReceitas,
                    aoAbrirMenu = abrirMenu,
                    aoAbrirDetalhes = { id -> controlador.navigate("detalhes/$id") },
                    aoVoltar = { controlador.popBackStack() }
                )
            }

            composable(
                route = "detalhes/{idReceita}",
                arguments = listOf(navArgument("idReceita") { type = NavType.IntType })
            ) { entrada ->
                val idReceita = entrada.arguments?.getInt("idReceita") ?: 0
                var receita by remember { mutableStateOf<ReceitaEntidade?>(null) }

                LaunchedEffect(idReceita) {
                    receita = repositorio.obterReceitaPorId(idReceita)
                }

                TelaDetalhesReceita(
                    receita = receita,
                    aoAbrirMenu = abrirMenu,
                    aoVoltar = { controlador.popBackStack() }
                )
            }
        }
    }
}