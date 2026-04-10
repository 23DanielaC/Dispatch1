package com.example.ejemplokotlin.servicio.Entregas



import com.example.ejemplokotlin.modelo.Entregas.Entrega
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.jdbc.core.JdbcTemplate
import org.springframework.stereotype.Service

@Service
class ServiceEntregas {

    @Autowired lateinit var jdbcTemplate: JdbcTemplate

    fun listarEntregas(): List<Entrega> {
        val sql = "SELECT * FROM entregas"
        return jdbcTemplate.query(sql) { rs, _ ->
            Entrega(
                id             = rs.getLong("id"),
                id_entregador  = rs.getLong("id_entregador"),
                numero_recibe  = rs.getString("numero_recibe"),
                mercancia      = rs.getString("mercancia"),
                fecha_entrega  = rs.getString("fecha_entrega"),
                recibido       = rs.getString("recibido") ?: "No",
                observaciones  = rs.getString("observaciones"),
                createdAt      = rs.getTimestamp("created_at")?.toLocalDateTime(),
                updatedAt      = rs.getTimestamp("updated_at")?.toLocalDateTime()
            )
        }
    }

    fun detalleEntrega(id: Long): Entrega? {
        val sql = "SELECT * FROM entregas WHERE id = ?"
        return jdbcTemplate.query(sql, arrayOf(id)) { rs, _ ->
            Entrega(
                id             = rs.getLong("id"),
                id_entregador  = rs.getLong("id_entregador"),
                numero_recibe  = rs.getString("numero_recibe"),
                mercancia      = rs.getString("mercancia"),
                fecha_entrega  = rs.getString("fecha_entrega"),
                recibido       = rs.getString("recibido") ?: "No",
                observaciones  = rs.getString("observaciones"),
                createdAt      = rs.getTimestamp("created_at")?.toLocalDateTime(),
                updatedAt      = rs.getTimestamp("updated_at")?.toLocalDateTime()
            )
        }.firstOrNull()
    }

    fun crearEntrega(entrega: Entrega): Int {
        val sql = """
            INSERT INTO entregas 
            (id_entregador, numero_recibe, mercancia, fecha_entrega, recibido, observaciones)
            VALUES (?, ?, ?, ?, ?, ?)
        """.trimIndent()
        return jdbcTemplate.update(
            sql,
            entrega.id_entregador,
            entrega.numero_recibe,
            entrega.mercancia,
            entrega.fecha_entrega,
            entrega.recibido,
            entrega.observaciones
        )
    }

    fun actualizarEntrega(id: Long, entrega: Entrega): Int {
        val sql = """
            UPDATE entregas SET
                id_entregador = ?, numero_recibe = ?, mercancia = ?,
                fecha_entrega = ?, recibido = ?, observaciones = ?
            WHERE id = ?
        """.trimIndent()
        return jdbcTemplate.update(
            sql,
            entrega.id_entregador,
            entrega.numero_recibe,
            entrega.mercancia,
            entrega.fecha_entrega,
            entrega.recibido,
            entrega.observaciones,
            id
        )
    }

    fun eliminarEntrega(id: Long): Int {
        val sql = "DELETE FROM entregas WHERE id = ?"
        return jdbcTemplate.update(sql, id)
    }
}