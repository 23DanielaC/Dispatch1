package com.example.ejemplokotlin.modelo.Usuarios


import java.time.LocalDateTime

data class Usuario(
    val id: Long? = null,
    val name: String,
    val email: String,
    val password: String,
    val role: String = "Bodeguero",
    val createdAt: LocalDateTime? = null,
    val updatedAt: LocalDateTime? = null
)