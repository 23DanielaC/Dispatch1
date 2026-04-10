package com.example.dispatch.Adapters.devoluciones

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.dispatch.R
import com.example.dispatch.modelos.devoluciones.Devolucion

class DevolucionesAdapter(
    private val lista: MutableList<Devolucion>,
    private val onEditar: (Devolucion) -> Unit,
    private val onEliminar: (Devolucion) -> Unit
) : RecyclerView.Adapter<DevolucionesAdapter.VH>() {

    fun actualizar(nueva: List<Devolucion>) { lista.clear(); lista.addAll(nueva); notifyDataSetChanged() }

    override fun onCreateViewHolder(p: ViewGroup, t: Int) =
        VH(LayoutInflater.from(p.context).inflate(R.layout.item_devolucion, p, false))

    override fun getItemCount() = lista.size

    override fun onBindViewHolder(h: VH, pos: Int) {
        val d = lista[pos]
        h.tvMercancia.text = d.mercancia
        h.tvRazon.text     = d.razon_devolucion
        h.tvFecha.text     = d.fecha_devolucion
        h.btnEditar.setOnClickListener   { onEditar(d) }
        h.btnEliminar.setOnClickListener { onEliminar(d) }
    }

    class VH(v: View) : RecyclerView.ViewHolder(v) {
        val tvMercancia : TextView    = v.findViewById(R.id.tvMercancia)
        val tvRazon     : TextView    = v.findViewById(R.id.tvRazon)
        val tvFecha     : TextView    = v.findViewById(R.id.tvFecha)
        val btnEditar   : FrameLayout = v.findViewById(R.id.btnEditar)
        val btnEliminar : FrameLayout = v.findViewById(R.id.btnEliminar)
    }
}