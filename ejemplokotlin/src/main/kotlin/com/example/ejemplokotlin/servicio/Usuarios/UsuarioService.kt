package com.example.ejemplokotlin.servicio.Usuarios



import com.example.ejemplokotlin.modelo.Usuarios.Perfil
import com.example.ejemplokotlin.modelo.Usuarios.Usuario
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.jdbc.core.JdbcTemplate
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.stereotype.Service

@Service
class UsuarioService {

    @Autowired lateinit var jdbcTemplate: JdbcTemplate
    @Autowired lateinit var passwordEncoder: PasswordEncoder

    // ─── USUARIOS ──────────────────────────────────────────────────────────────

    fun obtenerUsuarios(): List<Usuario> {
        val sql = "SELECT * FROM users"
        return jdbcTemplate.query(sql) { rs, _ ->
            Usuario(
                id        = rs.getLong("id"),
                name      = rs.getString("name"),
                email     = rs.getString("email"),
                password  = rs.getString("password"),
                role      = rs.getString("role"),
                createdAt = rs.getTimestamp("created_at")?.toLocalDateTime(),
                updatedAt = rs.getTimestamp("updated_at")?.toLocalDateTime()
            )
        }
    }

    fun obtenerUsuarioPorId(id: Long): Usuario? {
        val sql = "SELECT * FROM users WHERE id = ?"
        return jdbcTemplate.query(sql, arrayOf(id)) { rs, _ ->
            Usuario(
                id        = rs.getLong("id"),
                name      = rs.getString("name"),
                email     = rs.getString("email"),
                password  = rs.getString("password"),
                role      = rs.getString("role"),
                createdAt = rs.getTimestamp("created_at")?.toLocalDateTime(),
                updatedAt = rs.getTimestamp("updated_at")?.toLocalDateTime()
            )
        }.firstOrNull()
    }

    fun buscarPorEmail(email: String): Usuario? {
        val sql = "SELECT * FROM users WHERE email = ? LIMIT 1"
        return jdbcTemplate.query(sql, arrayOf(email)) { rs, _ ->
            Usuario(
                id        = rs.getLong("id"),
                name      = rs.getString("name"),
                email     = rs.getString("email"),
                password  = rs.getString("password"),
                role      = rs.getString("role"),
                createdAt = rs.getTimestamp("created_at")?.toLocalDateTime(),
                updatedAt = rs.getTimestamp("updated_at")?.toLocalDateTime()
            )
        }.firstOrNull()
    }

    fun crearUsuario(usuario: Usuario): Int {
        val sql = """
            INSERT INTO users (name, email, password, role)
            VALUES (?, ?, ?, ?)
        """.trimIndent()
        val passwordEncriptado = passwordEncoder.encode(usuario.password)
        return jdbcTemplate.update(sql, usuario.name, usuario.email, passwordEncriptado, usuario.role)
    }

    fun actualizarUsuario(id: Long, usuario: Usuario): Int {
        val passwordFinal = if (usuario.password.startsWith("\$2y\$") || usuario.password.startsWith("\$2a\$")) {
            usuario.password
        } else {
            passwordEncoder.encode(usuario.password)
        }
        val sql = """
            UPDATE users SET name = ?, email = ?, password = ?, role = ?
            WHERE id = ?
        """.trimIndent()
        return jdbcTemplate.update(sql, usuario.name, usuario.email, passwordFinal, usuario.role, id)
    }

    fun eliminarUsuario(id: Long): Int {
        val sql = "DELETE FROM users WHERE id = ?"
        return jdbcTemplate.update(sql, id)
    }

    // ─── PERFIL ────────────────────────────────────────────────────────────────

    fun buscarPerfilPorUserId(userId: Long): Perfil? {
        val sql = "SELECT * FROM perfil WHERE user_id = ? LIMIT 1"
        return jdbcTemplate.query(sql, arrayOf(userId)) { rs, _ ->
            Perfil(
                id                     = rs.getLong("id"),
                user_id                = rs.getLong("user_id"),
                nombres                = rs.getString("nombres"),
                apellidos              = rs.getString("apellidos"),
                direccion              = rs.getString("direccion"),
                telefono               = rs.getString("telefono"),
                eps                    = rs.getString("eps"),
                fondo_pensiones        = rs.getString("fondo_pensiones"),
                referencias_laborales  = rs.getString("referencias_laborales"),
                referencias_personales = rs.getString("referencias_personales"),
                createdAt              = rs.getTimestamp("created_at")?.toLocalDateTime(),
                updatedAt              = rs.getTimestamp("updated_at")?.toLocalDateTime()
            )
        }.firstOrNull()
    }

    fun crearPerfil(perfil: Perfil): Int {
        val sql = """
            INSERT INTO perfil 
            (user_id, nombres, apellidos, direccion, telefono, eps, fondo_pensiones, referencias_laborales, referencias_personales)
            VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)
        """.trimIndent()
        return jdbcTemplate.update(
            sql,
            perfil.user_id, perfil.nombres, perfil.apellidos,
            perfil.direccion, perfil.telefono, perfil.eps,
            perfil.fondo_pensiones, perfil.referencias_laborales, perfil.referencias_personales
        )
    }

    fun actualizarPerfil(userId: Long, perfil: Perfil): Int {
        val sql = """
            UPDATE perfil SET
                nombres = ?, apellidos = ?, direccion = ?, telefono = ?,
                eps = ?, fondo_pensiones = ?, referencias_laborales = ?, referencias_personales = ?
            WHERE user_id = ?
        """.trimIndent()
        return jdbcTemplate.update(
            sql,
            perfil.nombres, perfil.apellidos, perfil.direccion, perfil.telefono,
            perfil.eps, perfil.fondo_pensiones, perfil.referencias_laborales, perfil.referencias_personales,
            userId
        )
    }
}