package com.example.saborlocal

import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Spinner
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

// Activity que permite registrar una nueva reseña de restaurante con validación local.
// ES3: al guardar, crea un documento en usuarios/UID/restaurantes con add().
class AgregarActivity : AppCompatActivity() {

    private lateinit var edtNombreRestaurante: EditText
    private lateinit var edtComuna: EditText
    private lateinit var edtComentario: EditText
    private lateinit var spnTipoComida: Spinner
    private lateinit var rgPuntaje: RadioGroup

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
        edtComuna = findViewById(R.id.edtComuna)
        edtComentario = findViewById(R.id.edtComentario)
        spnTipoComida = findViewById(R.id.spnTipoComida)
        rgPuntaje = findViewById(R.id.rgPuntaje)
    }

    // Valida cada campo y, si todo está bien, guarda la reseña en Firestore.
    fun guardarResenaOnClick(view: View) {
        val nombre = edtNombreRestaurante.text.toString().trim()
        val comuna = edtComuna.text.toString().trim()
        val comentario = edtComentario.text.toString().trim()

        // Validación campo por campo: .error + requestFocus + return.
        if (nombre.isEmpty()) {
            edtNombreRestaurante.error = "Ingresa el nombre del restaurante"
            edtNombreRestaurante.requestFocus()
            return
        }

        if (comuna.isEmpty()) {
            edtComuna.error = "Ingresa la comuna"
            edtComuna.requestFocus()
            return
        }

        if (comentario.isEmpty()) {
            edtComentario.error = "Escribe tu comentario"
            edtComentario.requestFocus()
            return
        }

        // Lee el tipo de comida del Spinner y el puntaje del RadioGroup.
        val tipoComida = spnTipoComida.selectedItem?.toString().orEmpty()
        val idSeleccionado = rgPuntaje.checkedRadioButtonId
        val puntaje = if (idSeleccionado != -1) {
            findViewById<RadioButton>(idSeleccionado).text.toString().toInt()
        } else {
            0
        }

        // El formulario no pregunta visitas: "Parte en 0" según la pauta.
        val uid = FirebaseAuth.getInstance().currentUser!!.uid
        val datos = mapOf(
            "restaurante" to nombre,
            "tipoComida" to tipoComida,
            "comuna" to comuna,
            "comentario" to comentario,
            "puntaje" to puntaje.toLong(),
            "visitas" to 0L
        )

        // add() crea el documento con ID automático en usuarios/UID/restaurantes.
        FirebaseFirestore.getInstance()
            .collection("usuarios").document(uid)
            .collection("restaurantes")
            .add(datos)
            .addOnCompleteListener(this) { entregado ->
                if (entregado.isSuccessful) {
                    Toast.makeText(this, "Reseña guardada", Toast.LENGTH_SHORT).show()
                    // Recién cuando Firestore confirma, cierra y vuelve a la Lista.
                    finish()
                } else {
                    // Si falla, el formulario sigue abierto y muestra el motivo.
                    Toast.makeText(
                        this,
                        "No se pudo guardar: ${entregado.exception?.message}",
                        Toast.LENGTH_LONG
                    ).show()
                }
            }
    }

    // Cierra esta pantalla y vuelve a ListaActivity mediante finish().
    fun volverAgregarOnClick(view: View) {
        finish()
    }
}