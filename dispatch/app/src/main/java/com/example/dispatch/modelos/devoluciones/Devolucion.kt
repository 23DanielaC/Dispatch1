package com.example.dispatch.modelos.devoluciones

import java.io.Serializable

data class Devolucion(
    val id: Long? = null,
    val fecha_devolucion: String,
    val razon_devolucion: String,
    val mercancia: String
) : Serializable