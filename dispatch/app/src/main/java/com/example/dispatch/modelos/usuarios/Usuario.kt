package com.example.dispatch.modelos.usuarios



import java.io.Serializable


data class Usuario(
    val id: Long? = null,
    val name: String,
    val email: String,
    val password: String,
    val role: String = "Bodeguero"
) : Serializable



