package com.example.dispatch.Actividades

import android.os.Bundle
import android.view.*
import android.widget.*
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.dispatch.Adapters.usuarios.UsuariosNuevoAdapter
import com.example.dispatch.R
import com.example.dispatch.api.RetrofitInstance
import com.example.dispatch.modelos.usuarios.Usuario
import okhttp3.ResponseBody
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import android.view.LayoutInflater
import com.example.dispatch.api.usuarios.ApiUsuarios

class UsuariosActivity : AppCompatActivity() {

    private lateinit var recycler: RecyclerView
    private lateinit var adapter: UsuariosNuevoAdapter
    private lateinit var  api: ApiUsuarios

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_usuarios)

        api = RetrofitInstance.apiUsuarios

        recycler = findViewById(R.id.recyclerUsuarios)
        recycler.layoutManager = LinearLayoutManager(this)
        adapter = UsuariosNuevoAdapter(
            mutableListOf(),
            onEditar   = { mostrarFormulario(it) },
            onEliminar = { confirmarEliminar(it) }
        )
        recycler.adapter = adapter

        findViewById<View>(R.id.btnBack).setOnClickListener { finish() }
        findViewById<View>(R.id.btnNuevo).setOnClickListener { mostrarFormulario(null) }

        cargar()
    }

    private fun cargar() {
        api.getAll().enqueue(object : Callback<List<Usuario>> {
            override fun onResponse(c: Call<List<Usuario>>, r: Response<List<Usuario>>) {
                if (r.isSuccessful) adapter.actualizar(r.body() ?: emptyList())
            }
            override fun onFailure(c: Call<List<Usuario>>, t: Throwable) {
                Toast.makeText(this@UsuariosActivity, "Error: ${t.message}", Toast.LENGTH_SHORT).show()
            }
        })
    }

    private fun mostrarFormulario(usuario: Usuario?) {
        val view = LayoutInflater.from(this).inflate(R.layout.dialog_usuario_form, null)

        // ✅ IDs correctos — los del dialog_usuario_form.xml
        val etName      = view.findViewById<EditText>(R.id.etName)
        val etEmail     = view.findViewById<EditText>(R.id.etEmail)
        val etPassword  = view.findViewById<EditText>(R.id.etPassword)
        val spinnerRole = view.findViewById<Spinner>(R.id.spinnerRole)

        val roles = listOf("Administrador", "Bodeguero", "Conductor")
        spinnerRole.adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            roles
        )

        // Si es edición, prellenar los campos
        usuario?.let {
            etName.setText(it.name)
            etEmail.setText(it.email)
            etPassword.hint = "Dejar vacío para no cambiar"
            spinnerRole.setSelection(roles.indexOf(it.role).coerceAtLeast(0))
        }

        val dialog = AlertDialog.Builder(this)
            .setView(view)
            .create()

        view.findViewById<Button>(R.id.btnCancelar).setOnClickListener {
            dialog.dismiss()
        }

        view.findViewById<Button>(R.id.btnGuardar).setOnClickListener {
            val passActual = etPassword.text.toString()

            if (etName.text.isBlank() || etEmail.text.isBlank()) {
                Toast.makeText(this, "Nombre y email son obligatorios", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val nuevo = Usuario(
                id       = usuario?.id,
                name     = etName.text.toString(),
                email    = etEmail.text.toString(),
                password = if (passActual.isBlank()) (usuario?.password ?: "") else passActual,
                role     = spinnerRole.selectedItem.toString()
            )

            val call = if (usuario == null) api.create(nuevo) else api.update(usuario.id!!, nuevo)

            call.enqueue(object : Callback<ResponseBody> {
                override fun onResponse(c: Call<ResponseBody>, r: Response<ResponseBody>) {
                    if (r.isSuccessful) {
                        dialog.dismiss()
                        cargar()
                        Toast.makeText(
                            this@UsuariosActivity,
                            if (usuario == null) "Usuario creado ✓" else "Usuario actualizado ✓",
                            Toast.LENGTH_SHORT
                        ).show()
                    } else {
                        Toast.makeText(this@UsuariosActivity, "Error ${r.code()}", Toast.LENGTH_SHORT).show()
                    }
                }
                override fun onFailure(c: Call<ResponseBody>, t: Throwable) {
                    Toast.makeText(this@UsuariosActivity, "Error: ${t.message}", Toast.LENGTH_SHORT).show()
                }
            })
        }

        dialog.show()
    }

    private fun confirmarEliminar(u: Usuario) {
        AlertDialog.Builder(this)
            .setTitle("Eliminar usuario")
            .setMessage("¿Eliminar a ${u.name}?")
            .setPositiveButton("Eliminar") { _, _ ->
                api.delete(u.id!!).enqueue(object : Callback<ResponseBody> {
                    override fun onResponse(c: Call<ResponseBody>, r: Response<ResponseBody>) {
                        if (r.isSuccessful) {
                            cargar()
                            Toast.makeText(this@UsuariosActivity, "Usuario eliminado ✓", Toast.LENGTH_SHORT).show()
                        }
                    }
                    override fun onFailure(c: Call<ResponseBody>, t: Throwable) {
                        Toast.makeText(this@UsuariosActivity, "Error: ${t.message}", Toast.LENGTH_SHORT).show()
                    }
                })
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }
}