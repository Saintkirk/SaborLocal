package com.example.saborlocal

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

// Activity principal que muestra la lista de visitas a restaurantes y la navegación superior.
// ES3: la lista ya no está escrita en el código: se lee desde Firestore en onResume.
class ListaActivity : AppCompatActivity() {

    private lateinit var rvRestaurantes: RecyclerView
    private lateinit var adapter: VisitaAdapter

    // Lista mutable: se llena desde Firestore cada vez que la pantalla vuelve a primer plano.
    private val listaVisitas = mutableListOf<Visita>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_lista)

        // Ajusta los márgenes del contenedor principal para las barras del sistema.
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Obtiene el RecyclerView desde activity_lista.xml y configura su disposición vertical.
        rvRestaurantes = findViewById(R.id.rvRestaurantes)
        rvRestaurantes.layoutManager = LinearLayoutManager(this)

        // Conecta el adaptador: le pasa la lista vacía, el UID de la sesión y la función
        // que abre el Detalle con TODOS los datos, incluido el id del documento.
        adapter = VisitaAdapter(listaVisitas, FirebaseAuth.getInstance().currentUser!!.uid) { visita ->
            val intent = Intent(this, DetalleActivity::class.java)
            intent.putExtra("id", visita.id)
            intent.putExtra("EXTRA_NOMBRE", visita.restaurante)
            intent.putExtra("EXTRA_TIPO", visita.tipoComida)
            intent.putExtra("EXTRA_COMUNA", visita.comuna)
            intent.putExtra("EXTRA_COMENTARIO", visita.comentario)
            intent.putExtra("EXTRA_PUNTAJE", visita.puntaje)
            intent.putExtra("EXTRA_VISITAS", visita.visitas)
            startActivity(intent)
        }
        rvRestaurantes.adapter = adapter
    }

    // onResume se ejecuta al aparecer la pantalla: al volver de Agregar o Detalle la lista se recarga.
    override fun onResume() {
        super.onResume()
        cargarDesdeFirestore()
    }

    // Lee los documentos de usuarios/UID/restaurantes, ordenados por restaurante, y llena la lista.
    private fun cargarDesdeFirestore() {
        val uid = FirebaseAuth.getInstance().currentUser!!.uid
        FirebaseFirestore.getInstance()
            .collection("usuarios").document(uid)
            .collection("restaurantes")
            .orderBy("restaurante")
            .get()
            .addOnCompleteListener(this) { entregado ->
                if (entregado.isSuccessful) {
                    listaVisitas.clear()
                    for (documento in entregado.result) {
                        // Arma cada Visita a mano con los campos del documento.
                        listaVisitas.add(
                            Visita(
                                documento.id,
                                documento.getString("restaurante") ?: "",
                                documento.getString("tipoComida") ?: "",
                                documento.getString("comuna") ?: "",
                                documento.getString("comentario") ?: "",
                                (documento.getLong("puntaje") ?: 0L).toInt(),
                                (documento.getLong("visitas") ?: 0L).toInt()
                            )
                        )
                    }
                    // Avisa al RecyclerView que los datos cambiaron para que se dibuje de nuevo.
                    adapter.notifyDataSetChanged()
                } else {
                    Toast.makeText(
                        this,
                        "Error al leer: ${entregado.exception?.message}",
                        Toast.LENGTH_LONG
                    ).show()
                }
            }
    }

    // Abre la pantalla de recomendaciones con IA desde el botón btnIA del encabezado.
    fun abrirIaOnClick(view: View) {
        startActivity(Intent(this, IaActivity::class.java))
    }

    // Abre la pantalla para agregar reseñas desde el botón btnAgregar del encabezado.
    fun abrirAgregarOnClick(view: View) {
        startActivity(Intent(this, AgregarActivity::class.java))
    }

    // Cierra la sesión actual en Firebase y regresa a LoginActivity limpiando la pila.
    fun cerrarSesionOnClick(view: View) {
        FirebaseAuth.getInstance().signOut()
        Toast.makeText(this, "Sesión cerrada", Toast.LENGTH_SHORT).show()
        val intent = Intent(this, LoginActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
        finish()
    }
}
