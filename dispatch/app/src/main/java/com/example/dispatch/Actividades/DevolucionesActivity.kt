package com.example.dispatch.Actividades

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.widget.*
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.dispatch.Adapters.devoluciones.DevolucionesAdapter
import com.example.dispatch.R
import com.example.dispatch.api.RetrofitInstance
import com.example.dispatch.api.devoluciones.ApiDevoluciones
import com.example.dispatch.api.usuarios.ApiUsuarios
import com.example.dispatch.modelos.devoluciones.Devolucion
import okhttp3.ResponseBody
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class DevolucionesActivity : AppCompatActivity() {

    private lateinit var recycler: RecyclerView
    private lateinit var adapter: DevolucionesAdapter
    private lateinit var  api: ApiDevoluciones

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_devoluciones)

        api = RetrofitInstance.apiDevoluciones
        recycler = findViewById(R.id.recyclerDevoluciones)
        recycler.layoutManager = LinearLayoutManager(this)
        adapter = DevolucionesAdapter(
            mutableListOf(),
            onEditar   = { mostrarFormulario(it) },
            onEliminar = { confirmarEliminar(it) }
        )
        recycler.adapter = adapter

        findViewById<View>(R.id.btnBack).setOnClickListener { finish() }
        findViewById<View>(R.id.btnNueva).setOnClickListener { mostrarFormulario(null) }

        cargar()
    }

    private fun cargar() {
        api.getAll().enqueue(object : Callback<List<Devolucion>> {
            override fun onResponse(c: Call<List<Devolucion>>, r: Response<List<Devolucion>>) {
                if (r.isSuccessful) adapter.actualizar(r.body() ?: emptyList())
            }
            override fun onFailure(c: Call<List<Devolucion>>, t: Throwable) {
                Toast.makeText(this@DevolucionesActivity, "Error: ${t.message}", Toast.LENGTH_SHORT).show()
            }
        })
    }

    private fun mostrarFormulario(devolucion: Devolucion?) {
        val view = LayoutInflater.from(this).inflate(R.layout.dialog_devolucion_form, null)

        // IDs del dialog_devolucion_form.xml
        val etFecha     = view.findViewById<EditText>(R.id.etFecha)
        val etRazon     = view.findViewById<EditText>(R.id.etRazon)
        val etMercancia = view.findViewById<EditText>(R.id.etMercancia)

        devolucion?.let {
            etFecha.setText(it.fecha_devolucion)
            etRazon.setText(it.razon_devolucion)
            etMercancia.setText(it.mercancia)
        }

        val dialog = AlertDialog.Builder(this)
            .setView(view)
            .create()

        view.findViewById<Button>(R.id.btnCancelar).setOnClickListener { dialog.dismiss() }

        view.findViewById<Button>(R.id.btnGuardar).setOnClickListener {
            if (etFecha.text.isBlank() || etRazon.text.isBlank() || etMercancia.text.isBlank()) {
                Toast.makeText(this, "Todos los campos son obligatorios", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val nueva = Devolucion(
                id               = devolucion?.id,
                fecha_devolucion = etFecha.text.toString(),
                razon_devolucion = etRazon.text.toString(),
                mercancia        = etMercancia.text.toString()
            )
            val call = if (devolucion == null) api.create(nueva) else api.update(devolucion.id!!, nueva)
            call.enqueue(object : Callback<ResponseBody> {
                override fun onResponse(c: Call<ResponseBody>, r: Response<ResponseBody>) {
                    if (r.isSuccessful) {
                        dialog.dismiss()
                        cargar()
                        Toast.makeText(
                            this@DevolucionesActivity,
                            if (devolucion == null) "Devolución creada ✓" else "Devolución actualizada ✓",
                            Toast.LENGTH_SHORT
                        ).show()
                    } else {
                        Toast.makeText(this@DevolucionesActivity, "Error ${r.code()}", Toast.LENGTH_SHORT).show()
                    }
                }
                override fun onFailure(c: Call<ResponseBody>, t: Throwable) {
                    Toast.makeText(this@DevolucionesActivity, "Error: ${t.message}", Toast.LENGTH_SHORT).show()
                }
            })
        }
        dialog.show()
    }

    private fun confirmarEliminar(d: Devolucion) {
        AlertDialog.Builder(this)
            .setTitle("Eliminar devolución")
            .setMessage("¿Eliminar la devolución #${d.id}?")
            .setPositiveButton("Eliminar") { _, _ ->
                api.delete(d.id!!).enqueue(object : Callback<ResponseBody> {
                    override fun onResponse(c: Call<ResponseBody>, r: Response<ResponseBody>) {
                        if (r.isSuccessful) {
                            cargar()
                            Toast.makeText(this@DevolucionesActivity, "Devolución eliminada ✓", Toast.LENGTH_SHORT).show()
                        }
                    }
                    override fun onFailure(c: Call<ResponseBody>, t: Throwable) {}
                })
            }
            .setNegativeButton("Cancelar", null).show()
    }
}

