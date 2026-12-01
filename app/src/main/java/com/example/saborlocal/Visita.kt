package com.example.saborlocal

// Data class propia con 3 datos, uno numérico declarado con var (Indicador 11)
data class Visita(
    val restaurante: String,
    val comentario: String,
    var visitas: Int
)