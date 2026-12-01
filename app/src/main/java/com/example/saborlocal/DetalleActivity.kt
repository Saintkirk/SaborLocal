package com.example.saborlocal

import android.os.Bundle
import android.widget.ImageButton
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class DetalleActivity : AppCompatActivity() {

    private lateinit var txtRestauranteDetalle: TextView
    private lateinit var txtTipoDetalle: TextView
    private lateinit var txtPuntajeDetalle: TextView
    private lateinit var txtVisitasDetalle: TextView
    private lateinit var txtComentarioDetalle: TextView
    private lateinit var btnVolverDetalle: ImageButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_detalle)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Traemos los TextViews del XML
        txtRestauranteDetalle = findViewById(R.id.txtRestauranteDetalle)
        txtTipoDetalle = findViewById(R.id.txtTipoDetalle)
        txtPuntajeDetalle = findViewById(R.id.txtPuntajeDetalle)
        txtVisitasDetalle = findViewById(R.id.txtVisitasDetalle)
        txtComentarioDetalle = findViewById(R.id.txtComentarioDetalle)
        btnVolverDetalle = findViewById(R.id.btnVolverDetalle)

        // Leemos los datos que nos envió la Lista (Indicador 13)
        val nombre = intent.getStringExtra("EXTRA_NOMBRE") ?: "Sin nombre"
        val tipo = intent.getStringExtra("EXTRA_TIPO") ?: "Sin tipo"
        val comentario = intent.getStringExtra("EXTRA_COMENTARIO") ?: "Sin comentario"
        val visitas = intent.getIntExtra("EXTRA_VISITAS", 0)
        val puntaje = intent.getIntExtra("EXTRA_PUNTAJE", 0)

        // Mostramos los datos en pantalla
        txtRestauranteDetalle.text = nombre
        txtTipoDetalle.text = tipo
        txtComentarioDetalle.text = comentario
        txtVisitasDetalle.text = "Visitas: $visitas"
        txtPuntajeDetalle.text = "Puntaje: $puntaje / 5"

        // Programamos el botón de volver
        btnVolverDetalle.setOnClickListener {
            finish()
        }
    }
}