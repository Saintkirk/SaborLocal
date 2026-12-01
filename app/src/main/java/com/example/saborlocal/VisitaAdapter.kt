package com.example.saborlocal

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class VisitaAdapter(
    private val lista: List<Visita>,
    private val onFilaClick: (Visita) -> Unit
) : RecyclerView.Adapter<VisitaAdapter.VisitaViewHolder>() {

    class VisitaViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val txtRestaurante: TextView = view.findViewById(R.id.txtRestaurante)
        val txtComentario: TextView = view.findViewById(R.id.txtComentario)
        val txtVisitas: TextView = view.findViewById(R.id.txtVisitas)
        val btnMasVisita: Button = view.findViewById(R.id.btnMasVisita)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VisitaViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_visita, parent, false)
        return VisitaViewHolder(view)
    }

    override fun getItemCount(): Int = lista.size

    override fun onBindViewHolder(holder: VisitaViewHolder, position: Int) {
        val visita = lista[position]

        holder.txtRestaurante.text = visita.restaurante
        holder.txtComentario.text = visita.comentario
        holder.txtVisitas.text = "Visitas: ${visita.visitas}"

        holder.btnMasVisita.setOnClickListener {
            visita.visitas += 1
            holder.txtVisitas.text = "Visitas: ${visita.visitas}"
        }

        holder.itemView.setOnClickListener {
            onFilaClick(visita)
        }
    }
}