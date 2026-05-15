package com.example.bancofalabellaventas.model

data class ClienteCartera(
    val nombre: String,
    val dni: String,
    val tipoGestion: String,
    val estado: String,
    val direccion: String
)