package com.example.ejemplokotlin.modelo.Usuarios


import java.time.LocalDateTime

data class Perfil(
    val id: Long? = null,
    val user_id: Long,
    val nombres: String,
    val apellidos: String,
    val direccion: String,
    val telefono: String,
    val eps: String,
    val fondo_pensiones: String,
    val referencias_laborales: String? = null,
    val referencias_personales: String? = null,
    val createdAt: LocalDateTime? = null,
    val updatedAt: LocalDateTime? = null
)