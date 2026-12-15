package com.example.saborlocal

import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.google.firebase.Firebase
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.GenerativeBackend
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.launch

// Activity que recomienda dónde ir según lo que quiere comer, con Gemini.
// ES3: primero lee los restaurantes de la cuenta desde Firestore y después pregunta a la IA.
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

    // Valida que haya texto y comienza el flujo: leer Firestore y luego preguntar a Gemini.
    fun recomendarIaOnClick(view: View) {
        val preferencia = edtPreferenciaIA.text.toString().trim()

        // Con el campo vacío: error en el campo y no se consulta nada (ni Firestore ni Gemini).
        if (preferencia.isEmpty()) {
            edtPreferenciaIA.error = "Cuéntame qué te gustaría comer"
            edtPreferenciaIA.requestFocus()
            return
        }

        // Texto de espera mientras se leen los registros y se consulta a la IA.
        txtRespuestaIA.text = getString(R.string.ia_pensando)
        leerRestaurantes(preferencia)
    }

    // Lee los restaurantes de la cuenta desde Firestore y arma la lista como texto.
    // Se ejecuta cada vez que se toca el botón: siempre lee datos frescos.
    private fun leerRestaurantes(preferencia: String) {
        val uid = FirebaseAuth.getInstance().currentUser!!.uid
        FirebaseFirestore.getInstance()
            .collection("usuarios").document(uid)
            .collection("restaurantes")
            .get()
            .addOnCompleteListener(this) { entregado ->
                if (entregado.isSuccessful) {
                    var lista = ""
                    for (documento in entregado.result) {
                        val nombre = documento.getString("restaurante") ?: ""
                        val tipo = documento.getString("tipoComida") ?: ""
                        lista = lista + "- " + nombre + " (" + tipo + ")\n"
                    }
                    if (lista.isEmpty()) {
                        // Sin registros no se le pregunta a Gemini: no tendría de dónde elegir.
                        txtRespuestaIA.text = getString(R.string.ia_sin_registros)
                    } else {
                        pedirRecomendacion(preferencia, lista)
                    }
                } else {
                    txtRespuestaIA.text =
                        getString(R.string.ia_error, entregado.exception?.message)
                }
            }
    }

    // Crea el modelo con Firebase AI Logic y le envía la instrucción con la lista de restaurantes.
    private fun pedirRecomendacion(preferencia: String, lista: String) {
        txtRespuestaIA.text = getString(R.string.ia_pensando)
        val modelo = Firebase.ai(backend = GenerativeBackend.googleAI())
            .generativeModel(getString(R.string.ia_modelo))
        val instruccion = getString(R.string.ia_instruccion, preferencia, lista)

        lifecycleScope.launch {
            try {
                val respuesta = modelo.generateContent(instruccion)
                txtRespuestaIA.text = respuesta.text
                    ?: getString(R.string.ia_error, "Sin respuesta del modelo")
            } catch (e: Exception) {
                // Sin conexión, sin cuota u otro error: mensaje en la caja y la app no se cierra.
                txtRespuestaIA.text = getString(R.string.ia_error, e.message)
            }
        }
    }

    // Cierra IaActivity y regresa a ListaActivity mediante finish().
    fun volverIaOnClick(view: View) {
        finish()
    }
}