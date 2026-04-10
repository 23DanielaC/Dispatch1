package com.example.ejemplokotlin.controlador.Devoluciones



import com.example.ejemplokotlin.modelo.Devoluciones.Devolucion
import com.example.ejemplokotlin.servicio.Devoluciones.ServiceDevoluciones
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/devoluciones")
class ControllerDevoluciones {

    @Autowired lateinit var serviceDevoluciones: ServiceDevoluciones

    // GET /devoluciones
    @GetMapping
    fun listarDevoluciones(): List<Devolucion> = serviceDevoluciones.listarDevoluciones()

    // GET /devoluciones/{id}
    @GetMapping("/{id}")
    fun detalleDevolucion(@PathVariable id: Long): Devolucion? =
        serviceDevoluciones.detalleDevolucion(id)

    // POST /devoluciones
    @PostMapping
    fun crearDevolucion(@RequestBody devolucion: Devolucion): String {
        val filas = serviceDevoluciones.crearDevolucion(devolucion)
        return if (filas > 0) "Devolución creada con éxito" else "No se pudo crear la devolución"
    }

    // PUT /devoluciones/{id}
    @PutMapping("/{id}")
    fun actualizarDevolucion(@PathVariable id: Long, @RequestBody devolucion: Devolucion): String {
        val filas = serviceDevoluciones.actualizarDevolucion(id, devolucion)
        return if (filas > 0) "Devolución actualizada con éxito" else "No se encontró la devolución con id $id"
    }

    // DELETE /devoluciones/{id}
    @DeleteMapping("/{id}")
    fun eliminarDevolucion(@PathVariable id: Long): String {
        val filas = serviceDevoluciones.eliminarDevolucion(id)
        return if (filas > 0) "Devolución eliminada con éxito" else "No se encontró la devolución con id $id"
    }
}