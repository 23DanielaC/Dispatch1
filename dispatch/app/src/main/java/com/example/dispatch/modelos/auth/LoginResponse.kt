package com.example.dispatch.modelos.auth

data class LoginResponse(
    val token: String,
    val id: Long,
    val name: String,
    val email: String,
    val role: String
)