package com.example.ejemplokotlin.modelo.Devoluciones

import java.time.LocalDateTime

data class Devolucion(
    val id: Long? = null,
    val fecha_devolucion: String,        // date → String "YYYY-MM-DD"
    val razon_devolucion: String,
    val mercancia: String,
    val createdAt: LocalDateTime? = null,
    val updatedAt: LocalDateTime? = null
)