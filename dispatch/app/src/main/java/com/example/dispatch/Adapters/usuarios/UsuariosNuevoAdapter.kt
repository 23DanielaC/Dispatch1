package com.example.dispatch.Adapters.usuarios

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.dispatch.R
import com.example.dispatch.modelos.usuarios.Usuario


class UsuariosNuevoAdapter(
    private val lista: MutableList<Usuario>,
    private val onEditar: (Usuario) -> Unit,
    private val onEliminar: (Usuario) -> Unit
) : RecyclerView.Adapter<UsuariosNuevoAdapter.VH>() {

    fun actualizar(nueva: List<Usuario>) { lista.clear(); lista.addAll(nueva); notifyDataSetChanged() }

    override fun onCreateViewHolder(p: ViewGroup, t: Int) =
        VH(LayoutInflater.from(p.context).inflate(R.layout.item_usuario, p, false))

    override fun getItemCount() = lista.size

    override fun onBindViewHolder(h: VH, pos: Int) {
        val u = lista[pos]
        h.tvInicial.text = u.name.firstOrNull()?.uppercaseChar()?.toString() ?: "?"
        h.tvName.text    = u.name
        h.tvEmail.text   = u.email
        h.tvRole.text    = u.role
        h.btnEditar.setOnClickListener   { onEditar(u) }
        h.btnEliminar.setOnClickListener { onEliminar(u) }
    }

    class VH(v: View) : RecyclerView.ViewHolder(v) {
        val tvInicial  : TextView    = v.findViewById(R.id.tvInicial)
        val tvName     : TextView    = v.findViewById(R.id.tvName)
        val tvEmail    : TextView    = v.findViewById(R.id.tvEmail)
        val tvRole     : TextView    = v.findViewById(R.id.tvRole)
        val btnEditar  : FrameLayout = v.findViewById(R.id.btnEditar)
        val btnEliminar: FrameLayout = v.findViewById(R.id.btnEliminar)
    }
}