package com.example.ejemplokotlin.modelo.Entregas


import java.time.LocalDateTime

data class Entrega(
    val id: Long? = null,
    val id_entregador: Long,
    val numero_recibe: String,
    val mercancia: String,
    val fecha_entrega: String,           // date → String "YYYY-MM-DD"
    val recibido: String = "No",         // enum: 'Sí' | 'No'
    val observaciones: String? = null,
    val createdAt: LocalDateTime? = null,
    val updatedAt: LocalDateTime? = null
)