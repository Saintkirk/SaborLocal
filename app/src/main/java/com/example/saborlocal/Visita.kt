package com.example.saborlocal

// Data class propia con datos de la visita y contador numérico mutable con var.
data class Visita(
    val restaurante: String,
    val tipoComida: String,
    val comentario: String,
    var visitas: Int
)