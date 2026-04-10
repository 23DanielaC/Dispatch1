package com.example.dispatch.modelos.auth

data class MeResponse(
    val id: Long,
    val name: String,
    val email: String,
    val role: String,
    val perfil: PerfilResponse?
)