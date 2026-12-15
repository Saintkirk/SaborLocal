package com.example.saborlocal

// Data class propia: el primer dato es el ID del documento de Firestore.
// visitas es var porque el botón de la fila lo incrementa y lo guarda con update().
data class Visita(
    val id: String = "",
    val restaurante: String = "",
    val tipoComida: String = "",
    val comuna: String = "",
    val comentario: String = "",
    val puntaje: Int = 0,
    var visitas: Int = 0
)
