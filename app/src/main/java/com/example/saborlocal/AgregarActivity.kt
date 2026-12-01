package com.example.saborlocal

import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.ImageButton
import android.widget.Spinner
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class AgregarActivity : AppCompatActivity() {

    private lateinit var edtNombreRestaurante: EditText
    private lateinit var spnTipoComida: Spinner
    private lateinit var btnGuardarResena: View
    private lateinit var btnVolverAgregar: ImageButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_agregar)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Traemos los componentes del XML
        edtNombreRestaurante = findViewById(R.id.edtNombreRestaurante)
        spnTipoComida = findViewById(R.id.spnTipoComida)
        btnGuardarResena = findViewById(R.id.btnGuardarResena)
        btnVolverAgregar = findViewById(R.id.btnVolverAgregar)

        // Programamos el botón de volver (como es ImageButton, usamos setOnClickListener)
        btnVolverAgregar.setOnClickListener {
            finish()
        }

        // Programamos el botón de guardar/buscar
        btnGuardarResena.setOnClickListener {
            val nombre = edtNombreRestaurante.text.toString().trim()

            // Validación de campo vacío (Indicador 14)
            if (nombre.isEmpty()) {
                edtNombreRestaurante.error = "Ingresa el nombre del restaurante"
                edtNombreRestaurante.requestFocus()
                return@setOnClickListener
            }

            // Si es válido, mostramos el Toast con la opción del Spinner y lo buscado
            val tipoComida = spnTipoComida.selectedItem.toString()
            Toast.makeText(this, "Buscando: $nombre ($tipoComida)", Toast.LENGTH_LONG).show()

            // Por ahora solo mostramos el Toast. En la ES2 final podrías limpiar el campo o volver.
        }
    }
}