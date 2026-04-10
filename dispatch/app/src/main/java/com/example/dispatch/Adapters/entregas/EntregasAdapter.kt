package com.example.dispatch.Adapters.entregas

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.dispatch.R
import com.example.dispatch.modelos.entregas.Entrega


// ── Adapter ────────────────────────────────────────────────────────────────────
class EntregasAdapter(
    private val lista: MutableList<Entrega>,
    private val onEditar: (Entrega) -> Unit,
    private val onEliminar: (Entrega) -> Unit
) : RecyclerView.Adapter<EntregasAdapter.VH>() {

    fun actualizar(nuevaLista: List<Entrega>) { lista.clear(); lista.addAll(nuevaLista); notifyDataSetChanged() }

    override fun onCreateViewHolder(p: ViewGroup, t: Int) =
        VH(LayoutInflater.from(p.context).inflate(R.layout.item_entrega, p, false))

    override fun getItemCount() = lista.size

    override fun onBindViewHolder(h: VH, pos: Int) {
        val e = lista[pos]
        h.tvMercancia.text    = e.mercancia
        h.tvEntregador.text   = "Entregador: ${e.id_entregador}"
        h.tvFecha.text        = e.fecha_entrega
        h.tvRecibido.text     = e.recibido
        h.tvRecibido.setBackgroundResource(
            if (e.recibido == "Sí") R.drawable.bg_badge_recibido else R.drawable.bg_badge_pendiente
        )
        h.btnEditar.setOnClickListener  { onEditar(e) }
        h.btnEliminar.setOnClickListener { onEliminar(e) }
    }

    class VH(v: View) : RecyclerView.ViewHolder(v) {
        val tvMercancia  : TextView    = v.findViewById(R.id.tvMercancia)
        val tvEntregador : TextView    = v.findViewById(R.id.tvEntregador)
        val tvFecha      : TextView    = v.findViewById(R.id.tvFecha)
        val tvRecibido   : TextView    = v.findViewById(R.id.tvRecibido)
        val btnEditar    : FrameLayout = v.findViewById(R.id.btnEditar)
        val btnEliminar  : FrameLayout = v.findViewById(R.id.btnEliminar)
    }
}