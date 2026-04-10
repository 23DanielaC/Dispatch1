package com.example.ejemplokotlin.controlador.Login

import com.example.ejemplokotlin.security.JwtUtil
import com.example.ejemplokotlin.servicio.Usuarios.UsuarioService
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestHeader
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/auth")
class AuthController {

    @Autowired
    lateinit var usuarioService: UsuarioService
    @Autowired
    lateinit var jwtUtil: JwtUtil
    @Autowired
    lateinit var passwordEncoder: PasswordEncoder

    // POST /auth/login
    @PostMapping("/login")
    fun login(@RequestBody request: LoginRequest): ResponseEntity<*> {

        // 1. Buscar por email
        val usuario = usuarioService.buscarPorEmail(request.login)
            ?: return ResponseEntity
                .status(HttpStatus.UNAUTHORIZED)
                .body(mapOf("error" to "Usuario no encontrado"))

        // 2. Verificar contraseña (BCrypt desde Laravel)
        if (!passwordEncoder.matches(request.password, usuario.password)) {
            return ResponseEntity
                .status(HttpStatus.UNAUTHORIZED)
                .body(mapOf("error" to "Contraseña incorrecta"))
        }

        // 3. Generar token JWT con email + rol
        val token = jwtUtil.generarToken(usuario.email, usuario.role)

        // 4. Responder con token y datos básicos
        return ResponseEntity.ok(mapOf(
            "token" to token,
            "id"    to usuario.id,
            "name"  to usuario.name,
            "email" to usuario.email,
            "role"  to usuario.role
        ))
    }

    // GET /auth/me  → datos del usuario autenticado
    @GetMapping("/me")
    fun me(@RequestHeader("Authorization") authHeader: String): ResponseEntity<*> {

        if (!authHeader.startsWith("Bearer ")) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(mapOf("error" to "Token no proporcionado"))
        }

        val token = authHeader.substring(7)
        val email = jwtUtil.validarToken(token)
        val rolNombre = jwtUtil.getRol(token)

        val usuario = usuarioService.buscarPorEmail(email)
            ?: return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(mapOf("error" to "Usuario no encontrado"))

        // También traemos el perfil si existe
        val perfil = usuarioService.buscarPerfilPorUserId(usuario.id!!)

        return ResponseEntity.ok(mapOf(
            "id"       to usuario.id,
            "name"     to usuario.name,
            "email"    to usuario.email,
            "role"     to rolNombre,
            "perfil"   to perfil
        ))
    }
}