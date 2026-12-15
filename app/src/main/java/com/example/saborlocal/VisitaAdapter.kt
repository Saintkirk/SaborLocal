package com.example.saborlocal

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.firestore.FirebaseFirestore

// Adaptador que vincula cada Visita con item_visita.xml, incrementa visitas en Firestore y abre el detalle.
// ES3: recibe el UID para armar la ruta usuarios/UID/restaurantes y guardar el +1 con update().
class VisitaAdapter(
    private val lista: MutableList<Visita>,
    private val uid: String,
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

        // Guarda el +1 en Firestore con update(), usando el ID del documento.
        // Solo cuando Firestore confirma, actualiza el número en pantalla.
        holder.btnMasVisita.setOnClickListener {
            FirebaseFirestore.getInstance()
                .collection("usuarios").document(uid)
                .collection("restaurantes").document(visita.id)
                .update("visitas", visita.visitas + 1)
                .addOnCompleteListener { entrega ->
                    if (entrega.isSuccessful) {
                        visita.visitas += 1
                        holder.txtVisitas.text = "Visitas: ${visita.visitas}"
                    } else {
                        Toast.makeText(
                            holder.itemView.context,
                            "No se pudo guardar: ${entrega.exception?.message}",
                            Toast.LENGTH_LONG
                        ).show()
                    }
                }
        }

        // Notifica la visita seleccionada para navegar hacia DetalleActivity.
        holder.itemView.setOnClickListener {
            onFilaClick(visita)
        }
    }
}
