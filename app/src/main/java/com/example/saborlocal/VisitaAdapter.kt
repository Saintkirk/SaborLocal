package com.example.saborlocal

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

// Adaptador que vincula cada Visita con item_visita.xml, incrementa visitas y abre el detalle.
class VisitaAdapter(
    private val lista: List<Visita>,
    private val onFilaClick: (Visita) -> Unit
) : RecyclerView.Adapter<VisitaAdapter.VisitaViewHolder>() {

    // Mantiene las referencias de las vistas de cada tarjeta de visita.
    class VisitaViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val txtRestaurante: TextView = view.findViewById(R.id.txtRestaurante)
        val txtComentario: TextView = view.findViewById(R.id.txtComentario)
        val txtVisitas: TextView = view.findViewById(R.id.txtVisitas)
        val btnMasVisita: Button = view.findViewById(R.id.btnMasVisita)
    }

    // Infla el layout item_visita.xml para crear cada ViewHolder.
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VisitaViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_visita, parent, false)
        return VisitaViewHolder(view)
    }

    // Devuelve la cantidad total de elementos en la lista.
    override fun getItemCount(): Int = lista.size

    // Asigna los datos de la visita y configura los listeners de fila y botón de incremento.
    override fun onBindViewHolder(holder: VisitaViewHolder, position: Int) {
        val visita = lista[position]

        holder.txtRestaurante.text = visita.restaurante
        holder.txtComentario.text = visita.comentario
        holder.txtVisitas.text = "Visitas: ${visita.visitas}"

        // Incrementa el contador mutable de visitas y actualiza el texto en pantalla.
        holder.btnMasVisita.setOnClickListener {
            visita.visitas += 1
            holder.txtVisitas.text = "Visitas: ${visita.visitas}"
        }

        // Notifica la visita seleccionada para navegar hacia DetalleActivity.
        holder.itemView.setOnClickListener {
            onFilaClick(visita)
        }
    }
}