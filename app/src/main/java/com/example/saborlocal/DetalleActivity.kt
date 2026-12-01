package com.example.saborlocal

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

// Activity que muestra en detalle los datos de la fila seleccionada desde ListaActivity.
class DetalleActivity : AppCompatActivity() {

    private lateinit var txtRestauranteDetalle: TextView
    private lateinit var txtTipoDetalle: TextView
    private lateinit var txtPuntajeDetalle: TextView
    private lateinit var txtVisitasDetalle: TextView
    private lateinit var txtComentarioDetalle: TextView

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

        // Vincula los TextViews de detalle desde activity_detalle.xml mediante findViewById.
        txtRestauranteDetalle = findViewById(R.id.txtRestauranteDetalle)
        txtTipoDetalle = findViewById(R.id.txtTipoDetalle)
        txtPuntajeDetalle = findViewById(R.id.txtPuntajeDetalle)
        txtVisitasDetalle = findViewById(R.id.txtVisitasDetalle)
        txtComentarioDetalle = findViewById(R.id.txtComentarioDetalle)

        // Recupera los extras enviados por el Intent desde la fila de la lista.
        val nombre = intent.getStringExtra("EXTRA_NOMBRE") ?: "Sin nombre"
        val tipo = intent.getStringExtra("EXTRA_TIPO") ?: "Sin tipo"
        val comentario = intent.getStringExtra("EXTRA_COMENTARIO") ?: "Sin comentario"
        val visitas = intent.getIntExtra("EXTRA_VISITAS", 0)
        val puntaje = intent.getIntExtra("EXTRA_PUNTAJE", 0)

        // Asigna los valores recibidos a cada componente visual de la pantalla.
        txtRestauranteDetalle.text = nombre
        txtTipoDetalle.text = tipo
        txtComentarioDetalle.text = comentario
        txtVisitasDetalle.text = "Visitas: $visitas"
        txtPuntajeDetalle.text = "Puntaje: $puntaje / 5"
    }

    // Cierra DetalleActivity y regresa a la lista mediante finish().
    fun volverDetalleOnClick(view: View) {
        finish()
    }
}