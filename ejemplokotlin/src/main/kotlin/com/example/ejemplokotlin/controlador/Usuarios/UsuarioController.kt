package com.example.ejemplokotlin.controlador.Usuarios

import com.example.ejemplokotlin.modelo.Usuarios.Perfil
import com.example.ejemplokotlin.modelo.Usuarios.Usuario
import com.example.ejemplokotlin.servicio.Usuarios.UsuarioService
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/usuarios")
class UsuarioController {

    @Autowired lateinit var usuarioService: UsuarioService

    // GET /usuarios
    @GetMapping
    fun obtenerUsuarios(): List<Usuario> = usuarioService.obtenerUsuarios()

    // GET /usuarios/{id}
    @GetMapping("/{id}")
    fun obtenerUsuario(@PathVariable id: Long): Usuario? =
        usuarioService.obtenerUsuarioPorId(id)

    // POST /usuarios
    @PostMapping
    fun crearUsuario(@RequestBody usuario: Usuario): String {
        val filas = usuarioService.crearUsuario(usuario)
        return if (filas > 0) "Usuario creado con éxito" else "No se pudo crear el usuario"
    }

    // PUT /usuarios/{id}
    @PutMapping("/{id}")
    fun actualizarUsuario(@PathVariable id: Long, @RequestBody usuario: Usuario): String {
        val filas = usuarioService.actualizarUsuario(id, usuario)
        return if (filas > 0) "Usuario actualizado con éxito" else "No se encontró usuario con id $id"
    }

    // DELETE /usuarios/{id}
    @DeleteMapping("/{id}")
    fun eliminarUsuario(@PathVariable id: Long): String {
        val filas = usuarioService.eliminarUsuario(id)
        return if (filas > 0) "Usuario eliminado con éxito" else "No se encontró usuario con id $id"
    }

    // ─── PERFIL ────────────────────────────────────────────────────────────────

    // GET /usuarios/{id}/perfil
    @GetMapping("/{id}/perfil")
    fun obtenerPerfil(@PathVariable id: Long) =
        usuarioService.buscarPerfilPorUserId(id)

    // POST /usuarios/{id}/perfil
    @PostMapping("/{id}/perfil")
    fun crearPerfil(@PathVariable id: Long, @RequestBody perfil: Perfil): String {
        val perfilConId = perfil.copy(user_id = id)
        val filas = usuarioService.crearPerfil(perfilConId)
        return if (filas > 0) "Perfil creado con éxito" else "No se pudo crear el perfil"
    }

    // PUT /usuarios/{id}/perfil
    @PutMapping("/{id}/perfil")
    fun actualizarPerfil(@PathVariable id: Long, @RequestBody perfil: Perfil): String {
        val filas = usuarioService.actualizarPerfil(id, perfil)
        return if (filas > 0) "Perfil actualizado con éxito" else "No se encontró perfil para el usuario con id $id"
    }
}