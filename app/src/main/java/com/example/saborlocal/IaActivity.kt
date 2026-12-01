package com.example.saborlocal

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class IaActivity : AppCompatActivity() {

    private lateinit var edtPreferenciaIA: EditText
    private lateinit var btnRecomendarIA: Button
    private lateinit var txtRespuestaIA: TextView
    private lateinit var btnVolverIA: ImageButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_ia)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Traemos los componentes del XML
        edtPreferenciaIA = findViewById(R.id.edtPreferenciaIA)
        btnRecomendarIA = findViewById(R.id.btnRecomendarIA)
        txtRespuestaIA = findViewById(R.id.txtRespuestaIA)
        btnVolverIA = findViewById(R.id.btnVolverIA)

        // Programamos el botón de volver
        btnVolverIA.setOnClickListener {
            finish()
        }

        // Programamos el botón de recomendar
        btnRecomendarIA.setOnClickListener {
            val preferencia = edtPreferenciaIA.text.toString().trim()

            // Validación de campo vacío (Indicador 14)
            if (preferencia.isEmpty()) {
                edtPreferenciaIA.error = "Cuéntame qué te gustaría comer"
                edtPreferenciaIA.requestFocus()
                return@setOnClickListener
            }

            // Si hay datos, escribimos un texto de ejemplo en el área de respuesta
            val respuestaEjemplo = "Basado en tu preferencia de '$preferencia', te recomiendo visitar " +
                    "'La Picada de Ñuñoa' para un plato típico, o 'Trattoria Bella' si buscas algo italiano."
            txtRespuestaIA.text = respuestaEjemplo
        }
    }
}