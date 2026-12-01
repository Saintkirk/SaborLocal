package com.example.saborlocal

import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.Spinner
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

// Activity que permite buscar/registrar una nueva reseña de restaurante con validación local.
class AgregarActivity : AppCompatActivity() {

    private lateinit var edtNombreRestaurante: EditText
    private lateinit var spnTipoComida: Spinner

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_agregar)

        // Ajusta los márgenes del contenedor principal para las barras del sistema.
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Vincula los campos del formulario desde activity_agregar.xml mediante findViewById.
        edtNombreRestaurante = findViewById(R.id.edtNombreRestaurante)
        spnTipoComida = findViewById(R.id.spnTipoComida)
    }

    // Valida el nombre del restaurante y muestra un Toast con el tipo de comida seleccionado.
    fun guardarResenaOnClick(view: View) {
        val nombre = edtNombreRestaurante.text.toString().trim()

        // Validación de campo vacío con error, foco y retorno temprano.
        if (nombre.isEmpty()) {
            edtNombreRestaurante.error = "Ingresa el nombre del restaurante"
            edtNombreRestaurante.requestFocus()
            return
        }

        // Obtiene la opción seleccionada del Spinner y muestra el mensaje de confirmación.
        val tipoComida = spnTipoComida.selectedItem?.toString().orEmpty()
        Toast.makeText(this, "Buscando: $nombre ($tipoComida)", Toast.LENGTH_LONG).show()
    }

    // Cierra esta pantalla y vuelve a ListaActivity mediante finish().
    fun volverAgregarOnClick(view: View) {
        finish()
    }
}