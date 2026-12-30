package com.example.prontoleve.modelo

data class FiltroBusca(
    val caloriasMaximas: Int? = null,
    val semSal: Boolean = false,
    val semAlho: Boolean = false,
    val semCebola: Boolean = false,
    val semCheiroVerde: Boolean = false,
    val semLactose: Boolean = false,
    val semGluten: Boolean = false,
    val semFrutose: Boolean = false,
    val semCafeina: Boolean = false
)