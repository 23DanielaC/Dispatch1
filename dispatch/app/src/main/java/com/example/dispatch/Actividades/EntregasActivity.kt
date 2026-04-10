package com.example.dispatch.Actividades

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.widget.*
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.dispatch.Adapters.entregas.EntregasAdapter
import com.example.dispatch.R
import com.example.dispatch.api.RetrofitInstance
import com.example.dispatch.api.entregas.ApiEntregas
import com.example.dispatch.api.usuarios.ApiUsuarios
import com.example.dispatch.modelos.entregas.Entrega
import okhttp3.ResponseBody
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class EntregasActivity : AppCompatActivity() {

    private lateinit var recycler: RecyclerView
    private lateinit var adapter: EntregasAdapter
    private lateinit var  api: ApiEntregas

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_entregas)

        // actualización módulo de entregas

        api = RetrofitInstance.apiEntregas
        recycler = findViewById(R.id.recyclerEntregas)
        recycler.layoutManager = LinearLayoutManager(this)
        adapter = EntregasAdapter(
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
        api.getAll().enqueue(object : Callback<List<Entrega>> {
            override fun onResponse(c: Call<List<Entrega>>, r: Response<List<Entrega>>) {
                if (r.isSuccessful) adapter.actualizar(r.body() ?: emptyList())
            }
            override fun onFailure(c: Call<List<Entrega>>, t: Throwable) {
                Toast.makeText(this@EntregasActivity, "Error: ${t.message}", Toast.LENGTH_SHORT).show()
            }
        })
    }

    private fun mostrarFormulario(entrega: Entrega?) {
        val view = LayoutInflater.from(this).inflate(R.layout.dialog_entrega_form, null)

        // IDs del dialog_entrega_form.xml
        val etEntregador    = view.findViewById<EditText>(R.id.etEntregador)
        val etRecibe        = view.findViewById<EditText>(R.id.etNumeroRecibe)
        val etMercancia     = view.findViewById<EditText>(R.id.etMercancia)
        val etFecha         = view.findViewById<EditText>(R.id.etFecha)
        val spinnerRecibido = view.findViewById<Spinner>(R.id.spinnerRecibido)
        val etObservaciones = view.findViewById<EditText>(R.id.etObservaciones)

        val opciones = listOf("No", "Sí")
        spinnerRecibido.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, opciones)

        entrega?.let {
            etEntregador.setText(it.id_entregador.toString())
            etRecibe.setText(it.numero_recibe)
            etMercancia.setText(it.mercancia)
            etFecha.setText(it.fecha_entrega)
            spinnerRecibido.setSelection(if (it.recibido == "Sí") 1 else 0)
            etObservaciones.setText(it.observaciones ?: "")
        }

        val dialog = AlertDialog.Builder(this)
            .setView(view)
            .create()

        view.findViewById<Button>(R.id.btnCancelar).setOnClickListener { dialog.dismiss() }

        view.findViewById<Button>(R.id.btnGuardar).setOnClickListener {
            if (etMercancia.text.isBlank() || etFecha.text.isBlank()) {
                Toast.makeText(this, "Mercancía y fecha son obligatorias", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val nueva = Entrega(
                id            = entrega?.id,
                id_entregador = etEntregador.text.toString().toLongOrNull() ?: 0L,
                numero_recibe = etRecibe.text.toString(),
                mercancia     = etMercancia.text.toString(),
                fecha_entrega = etFecha.text.toString(),
                recibido      = spinnerRecibido.selectedItem.toString(),
                observaciones = etObservaciones.text.toString().ifBlank { null }
            )
            val call = if (entrega == null) api.create(nueva) else api.update(entrega.id!!, nueva)
            call.enqueue(object : Callback<ResponseBody> {
                override fun onResponse(c: Call<ResponseBody>, r: Response<ResponseBody>) {
                    if (r.isSuccessful) {
                        dialog.dismiss()
                        cargar()
                        Toast.makeText(
                            this@EntregasActivity,
                            if (entrega == null) "Entrega creada ✓" else "Entrega actualizada ✓",
                            Toast.LENGTH_SHORT
                        ).show()
                    } else {
                        Toast.makeText(this@EntregasActivity, "Error ${r.code()}", Toast.LENGTH_SHORT).show()
                    }
                }
                override fun onFailure(c: Call<ResponseBody>, t: Throwable) {
                    Toast.makeText(this@EntregasActivity, "Error: ${t.message}", Toast.LENGTH_SHORT).show()
                }
            })
        }
        dialog.show()
    }

    private fun confirmarEliminar(entrega: Entrega) {
        AlertDialog.Builder(this)
            .setTitle("Eliminar entrega")
            .setMessage("¿Eliminar la entrega #${entrega.id}?")
            .setPositiveButton("Eliminar") { _, _ ->
                api.delete(entrega.id!!).enqueue(object : Callback<ResponseBody> {
                    override fun onResponse(c: Call<ResponseBody>, r: Response<ResponseBody>) {
                        if (r.isSuccessful) {
                            cargar()
                            Toast.makeText(this@EntregasActivity, "Entrega eliminada ✓", Toast.LENGTH_SHORT).show()
                        }
                    }
                    override fun onFailure(c: Call<ResponseBody>, t: Throwable) {}
                })
            }
            .setNegativeButton("Cancelar", null).show()
    }
}