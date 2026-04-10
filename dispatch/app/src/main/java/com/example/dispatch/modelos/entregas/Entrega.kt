package com.example.dispatch.modelos.entregas

import java.io.Serializable

data class Entrega(
    val id: Long? = null,
    val id_entregador: Long,
    val numero_recibe: String,
    val mercancia: String,
    val fecha_entrega: String,
    val recibido: String = "No",        // 'Sí' | 'No'
    val observaciones: String? = null
) : Serializable