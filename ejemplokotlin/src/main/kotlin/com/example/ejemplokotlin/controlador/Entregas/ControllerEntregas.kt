package com.example.ejemplokotlin.controlador.Entregas


import com.example.ejemplokotlin.modelo.Entregas.Entrega
import com.example.ejemplokotlin.servicio.Entregas.ServiceEntregas
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/entregas")
class ControllerEntregas {

    @Autowired lateinit var serviceEntregas: ServiceEntregas

    // GET /entregas
    @GetMapping
    fun listarEntregas(): List<Entrega> = serviceEntregas.listarEntregas()

    // GET /entregas/{id}
    @GetMapping("/{id}")
    fun detalleEntrega(@PathVariable id: Long): Entrega? =
        serviceEntregas.detalleEntrega(id)

    // POST /entregas
    @PostMapping
    fun crearEntrega(@RequestBody entrega: Entrega): String {
        val filas = serviceEntregas.crearEntrega(entrega)
        return if (filas > 0) "Entrega creada con éxito" else "No se pudo crear la entrega"
    }

    // PUT /entregas/{id}
    @PutMapping("/{id}")
    fun actualizarEntrega(@PathVariable id: Long, @RequestBody entrega: Entrega): String {
        val filas = serviceEntregas.actualizarEntrega(id, entrega)
        return if (filas > 0) "Entrega actualizada con éxito" else "No se encontró la entrega con id $id"
    }

    // DELETE /entregas/{id}
    @DeleteMapping("/{id}")
    fun eliminarEntrega(@PathVariable id: Long): String {
        val filas = serviceEntregas.eliminarEntrega(id)
        return if (filas > 0) "Entrega eliminada con éxito" else "No se encontró la entrega con id $id"
    }
}