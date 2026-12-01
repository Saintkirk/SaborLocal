package com.example.saborlocal

import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

// Activity que valida la preferencia ingresada y muestra una recomendación de ejemplo.
class IaActivity : AppCompatActivity() {

    private lateinit var edtPreferenciaIA: EditText
    private lateinit var txtRespuestaIA: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_ia)

        // Ajusta los márgenes del contenedor principal para las barras del sistema.
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Vincula el campo de preferencia y el área de respuesta mediante findViewById.
        edtPreferenciaIA = findViewById(R.id.edtPreferenciaIA)
        txtRespuestaIA = findViewById(R.id.txtRespuestaIA)
    }

    // Valida que haya texto ingresado y escribe una sugerencia de ejemplo en txtRespuestaIA.
    fun recomendarIaOnClick(view: View) {
        val preferencia = edtPreferenciaIA.text.toString().trim()

        // Evita recomendar con el campo vacío marcando error y enfocando el EditText.
        if (preferencia.isEmpty()) {
            edtPreferenciaIA.error = "Cuéntame qué te gustaría comer"
            edtPreferenciaIA.requestFocus()
            return
        }

        // Escribe una respuesta de ejemplo coherente con los restaurantes de la app.
        val respuestaEjemplo = "Basado en tu preferencia de '$preferencia', te recomiendo visitar " +
                "'La Picada de Ñuñoa' para un plato típico, o 'Trattoria Bella' si buscas algo italiano."
        txtRespuestaIA.text = respuestaEjemplo
    }

    // Cierra IaActivity y regresa a ListaActivity mediante finish().
    fun volverIaOnClick(view: View) {
        finish()
    }
}