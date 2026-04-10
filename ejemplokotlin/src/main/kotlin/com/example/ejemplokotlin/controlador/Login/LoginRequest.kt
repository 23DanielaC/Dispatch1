package com.example.ejemplokotlin.controlador.Login

data class LoginRequest(
    val login: String,      // email
    val password: String
)