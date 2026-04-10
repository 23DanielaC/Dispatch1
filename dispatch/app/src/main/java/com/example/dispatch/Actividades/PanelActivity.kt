package com.example.dispatch.Actividades


import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.example.dispatch.R
import com.example.dispatch.api.RetrofitInstance
import com.example.dispatch.utils.SessionManager

class PanelActivity : AppCompatActivity() {

    private lateinit var session: SessionManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_panel)

        session = SessionManager(this)

        // Saludo con el nombre
        val tvSaludo: TextView = findViewById(R.id.tvSaludo)
        val tvRol: TextView    = findViewById(R.id.tvRol)
        tvSaludo.text = "Hola, ${session.getNombres() ?: "usuario"} "
        tvRol.text    = session.getRol() ?: ""

        // Cards de navegación
        findViewById<LinearLayout>(R.id.cardUsuarios).setOnClickListener {
            startActivity(Intent(this, UsuariosActivity::class.java))
        }

        findViewById<LinearLayout>(R.id.cardEntregas).setOnClickListener {
            startActivity(Intent(this, EntregasActivity::class.java))
        }

        findViewById<LinearLayout>(R.id.cardDevoluciones).setOnClickListener {
            startActivity(Intent(this, DevolucionesActivity::class.java))
        }

        // Cerrar sesión
        findViewById<LinearLayout>(R.id.btnCerrarSesion).setOnClickListener {
            AlertDialog.Builder(this)
                .setTitle("Cerrar sesión")
                .setMessage("¿Segura que deseas salir?")
                .setPositiveButton("Sí") { _, _ ->
                    session.cerrarSesion()
                    RetrofitInstance.token = ""
                    startActivity(Intent(this, LoginActivity::class.java))
                    finish()
                }
                .setNegativeButton("Cancelar", null)
                .show()
        }
    }
}