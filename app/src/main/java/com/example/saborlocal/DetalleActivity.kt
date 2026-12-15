package com.example.saborlocal

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

// Activity que muestra en detalle los datos de la fila seleccionada desde ListaActivity.
// ES3: recibe también el id del documento y su botón Eliminar borra con delete() en Firestore.
class DetalleActivity : AppCompatActivity() {

    private lateinit var txtRestauranteDetalle: TextView
    private lateinit var txtTipoDetalle: TextView
    private lateinit var txtPuntajeDetalle: TextView
    private lateinit var txtVisitasDetalle: TextView
    private lateinit var txtComentarioDetalle: TextView
    private lateinit var btnEliminarDetalle: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_detalle)

        // Ajusta los márgenes del contenedor principal para las barras del sistema.
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Vincula los TextViews y el botón eliminar desde activity_detalle.xml mediante findViewById.
        txtRestauranteDetalle = findViewById(R.id.txtRestauranteDetalle)
        txtTipoDetalle = findViewById(R.id.txtTipoDetalle)
        txtPuntajeDetalle = findViewById(R.id.txtPuntajeDetalle)
        txtVisitasDetalle = findViewById(R.id.txtVisitasDetalle)
        txtComentarioDetalle = findViewById(R.id.txtComentarioDetalle)
        btnEliminarDetalle = findViewById(R.id.btnEliminarDetalle)

        // Recupera los extras enviados por el Intent desde la fila de la lista.
        val id = intent.getStringExtra("id") ?: ""
        val nombre = intent.getStringExtra("EXTRA_NOMBRE") ?: "Sin nombre"
        val tipo = intent.getStringExtra("EXTRA_TIPO") ?: "Sin tipo"
        val comuna = intent.getStringExtra("EXTRA_COMUNA") ?: ""
        val comentario = intent.getStringExtra("EXTRA_COMENTARIO") ?: "Sin comentario"
        val visitas = intent.getIntExtra("EXTRA_VISITAS", 0)
        val puntaje = intent.getIntExtra("EXTRA_PUNTAJE", 0)

        // Asigna los valores recibidos a cada componente visual de la pantalla.
        txtRestauranteDetalle.text = nombre
        txtTipoDetalle.text = if (comuna.isEmpty()) tipo else "$tipo · $comuna"
        txtComentarioDetalle.text = comentario
        txtVisitasDetalle.text = "Visitas: $visitas"
        txtPuntajeDetalle.text = "Puntaje: $puntaje / 5"

        // Elimina el documento con delete(), usando el ID recibido en el Intent.
        btnEliminarDetalle.setOnClickListener {
            if (id.isEmpty()) {
                Toast.makeText(this, "Este registro no tiene id en Firestore", Toast.LENGTH_LONG).show()
                return@setOnClickListener
            }
            val uid = FirebaseAuth.getInstance().currentUser!!.uid
            FirebaseFirestore.getInstance()
                .collection("usuarios").document(uid)
                .collection("restaurantes").document(id)
                .delete()
                .addOnCompleteListener(this) { entregado ->
                    if (entregado.isSuccessful) {
                        Toast.makeText(this, "Reseña eliminada", Toast.LENGTH_SHORT).show()
                        // Vuelve a la Lista, que recarga los datos en onResume.
                        finish()
                    } else {
                        Toast.makeText(
                            this,
                            "No se pudo eliminar: ${entregado.exception?.message}",
                            Toast.LENGTH_LONG
                        ).show()
                    }
                }
        }
    }

    // Cierra DetalleActivity y regresa a la lista mediante finish().
    fun volverDetalleOnClick(view: View) {
        finish()
    }
}
