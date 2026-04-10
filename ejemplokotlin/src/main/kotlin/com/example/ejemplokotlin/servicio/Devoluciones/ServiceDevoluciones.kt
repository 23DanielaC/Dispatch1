package com.example.ejemplokotlin.servicio.Devoluciones


import com.example.ejemplokotlin.modelo.Devoluciones.Devolucion
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.jdbc.core.JdbcTemplate
import org.springframework.stereotype.Service

@Service
class ServiceDevoluciones {

    @Autowired lateinit var jdbcTemplate: JdbcTemplate

    fun listarDevoluciones(): List<Devolucion> {
        val sql = "SELECT * FROM devoluciones"
        return jdbcTemplate.query(sql) { rs, _ ->
            Devolucion(
                id               = rs.getLong("id"),
                fecha_devolucion = rs.getString("fecha_devolucion"),
                razon_devolucion = rs.getString("razon_devolucion"),
                mercancia        = rs.getString("mercancia"),
                createdAt        = rs.getTimestamp("created_at")?.toLocalDateTime(),
                updatedAt        = rs.getTimestamp("updated_at")?.toLocalDateTime()
            )
        }
    }

    fun detalleDevolucion(id: Long): Devolucion? {
        val sql = "SELECT * FROM devoluciones WHERE id = ?"
        return jdbcTemplate.query(sql, arrayOf(id)) { rs, _ ->
            Devolucion(
                id               = rs.getLong("id"),
                fecha_devolucion = rs.getString("fecha_devolucion"),
                razon_devolucion = rs.getString("razon_devolucion"),
                mercancia        = rs.getString("mercancia"),
                createdAt        = rs.getTimestamp("created_at")?.toLocalDateTime(),
                updatedAt        = rs.getTimestamp("updated_at")?.toLocalDateTime()
            )
        }.firstOrNull()
    }

    fun crearDevolucion(devolucion: Devolucion): Int {
        val sql = """
            INSERT INTO devoluciones (fecha_devolucion, razon_devolucion, mercancia)
            VALUES (?, ?, ?)
        """.trimIndent()
        return jdbcTemplate.update(
            sql,
            devolucion.fecha_devolucion,
            devolucion.razon_devolucion,
            devolucion.mercancia
        )
    }

    fun actualizarDevolucion(id: Long, devolucion: Devolucion): Int {
        val sql = """
            UPDATE devoluciones SET
                fecha_devolucion = ?, razon_devolucion = ?, mercancia = ?
            WHERE id = ?
        """.trimIndent()
        return jdbcTemplate.update(
            sql,
            devolucion.fecha_devolucion,
            devolucion.razon_devolucion,
            devolucion.mercancia,
            id
        )
    }

    fun eliminarDevolucion(id: Long): Int {
        val sql = "DELETE FROM devoluciones WHERE id = ?"
        return jdbcTemplate.update(sql, id)
    }
}