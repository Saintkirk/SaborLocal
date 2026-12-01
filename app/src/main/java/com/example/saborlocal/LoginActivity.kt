package com.example.saborlocal

import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.view.View
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.firebase.auth.FirebaseAuth

// Activity de inicio de sesión con validación local, persistencia de sesión y Firebase Auth.
class LoginActivity : AppCompatActivity() {

    private lateinit var edtCorreo: EditText
    private lateinit var edtClave: EditText
    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login)

        // Ajusta los márgenes del contenedor principal para las barras del sistema.
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Inicializa FirebaseAuth y vincula los campos del formulario mediante findViewById.
        auth = FirebaseAuth.getInstance()
        edtCorreo = findViewById(R.id.edtCorreo)
        edtClave = findViewById(R.id.edtClave)

        // Si ya existe una sesión activa, entra directo a ListaActivity y cierra LoginActivity.
        if (auth.currentUser != null) {
            irALista()
        }
    }

    // Valida correo y clave localmente y luego verifica las credenciales en Firebase Authentication.
    fun ingresarOnClick(view: View) {
        val correo = edtCorreo.text.toString().trim()
        val clave = edtClave.text.toString()

        if (correo.isEmpty()) {
            edtCorreo.error = "Ingresa tu correo"
            edtCorreo.requestFocus()
            return
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(correo).matches()) {
            edtCorreo.error = "Formato de correo inválido"
            edtCorreo.requestFocus()
            return
        }

        if (clave.length < 6) {
            edtClave.error = "La clave debe tener al menos 6 caracteres"
            edtClave.requestFocus()
            return
        }

        // Consulta Firebase solo después de superar las validaciones locales.
        auth.signInWithEmailAndPassword(correo, clave)
            .addOnCompleteListener(this) { task ->
                if (task.isSuccessful) {
                    Toast.makeText(this, "Hola, $correo", Toast.LENGTH_SHORT).show()
                    irALista()
                } else {
                    // Ante clave incorrecta o error de credenciales, muestra Toast y mantiene en Login.
                    Toast.makeText(
                        this,
                        "Correo o contraseña incorrectos",
                        Toast.LENGTH_LONG
                    ).show()
                }
            }
    }

    // Abre RegistroActivity desde el enlace de registro en Login.
    fun irRegistroOnClick(view: View) {
        val intent = Intent(this, RegistroActivity::class.java)
        startActivity(intent)
    }

    // Abre ListaActivity y cierra LoginActivity para que el botón atrás no regrese al Login.
    private fun irALista() {
        val intent = Intent(this, ListaActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
        finish()
    }
}