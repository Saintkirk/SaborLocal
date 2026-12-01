package com.example.saborlocal

import android.os.Bundle
import android.util.Patterns
import android.view.View
import android.widget.CheckBox
import android.widget.EditText
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseAuthUserCollisionException

// Activity encargada de validar los datos de registro y crear la cuenta en Firebase Authentication.
class RegistroActivity : AppCompatActivity() {

    private lateinit var edtNombreRegistro: EditText
    private lateinit var edtCorreoRegistro: EditText
    private lateinit var edtClaveRegistro: EditText
    private lateinit var edtRepetirClaveRegistro: EditText
    private lateinit var rgComida: RadioGroup
    private lateinit var chkTerminosRegistro: CheckBox
    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_registro)

        // Ajusta los márgenes del contenedor principal para las barras del sistema.
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Inicializa FirebaseAuth y vincula los controles de activity_registro.xml con findViewById.
        auth = FirebaseAuth.getInstance()
        edtNombreRegistro = findViewById(R.id.edtNombreRegistro)
        edtCorreoRegistro = findViewById(R.id.edtCorreoRegistro)
        edtClaveRegistro = findViewById(R.id.edtClaveRegistro)
        edtRepetirClaveRegistro = findViewById(R.id.edtRepetirClaveRegistro)
        rgComida = findViewById(R.id.rgComida)
        chkTerminosRegistro = findViewById(R.id.chkTerminosRegistro)
    }

    // Valida los campos del formulario y, si todo es correcto, registra al usuario en Firebase.
    fun crearCuentaOnClick(view: View) {
        val nombre = edtNombreRegistro.text.toString().trim()
        val correo = edtCorreoRegistro.text.toString().trim()
        val clave = edtClaveRegistro.text.toString()
        val repetirClave = edtRepetirClaveRegistro.text.toString()

        if (nombre.isEmpty()) {
            edtNombreRegistro.error = "Ingresa tu nombre"
            edtNombreRegistro.requestFocus()
            return
        }

        if (correo.isEmpty() || !Patterns.EMAIL_ADDRESS.matcher(correo).matches()) {
            edtCorreoRegistro.error = "Ingresa un correo válido"
            edtCorreoRegistro.requestFocus()
            return
        }

        if (clave.length < 6) {
            edtClaveRegistro.error = "La clave debe tener al menos 6 caracteres"
            edtClaveRegistro.requestFocus()
            return
        }

        if (clave != repetirClave) {
            edtRepetirClaveRegistro.error = "Las claves no coinciden"
            edtRepetirClaveRegistro.requestFocus()
            return
        }

        if (!chkTerminosRegistro.isChecked) {
            Toast.makeText(this, "Debes aceptar los términos y condiciones", Toast.LENGTH_SHORT).show()
            return
        }

        // Lee la comida preferida seleccionada en el RadioGroup.
        val opcionSeleccionadaId = rgComida.checkedRadioButtonId
        val comidaPreferida = if (opcionSeleccionadaId != -1) {
            findViewById<RadioButton>(opcionSeleccionadaId).text.toString()
        } else {
            "Sin preferencia"
        }

        // Crea la cuenta real en Firebase Authentication solo tras pasar las validaciones.
        auth.createUserWithEmailAndPassword(correo, clave)
            .addOnCompleteListener(this) { task ->
                if (task.isSuccessful) {
                    // Cierra la sesión automática del registro para que el ingreso ocurra desde LoginActivity.
                    auth.signOut()
                    Toast.makeText(
                        this,
                        "Cuenta creada, $nombre. Te gusta: $comidaPreferida",
                        Toast.LENGTH_SHORT
                    ).show()
                    finish()
                } else {
                    val exception = task.exception
                    if (exception is FirebaseAuthUserCollisionException) {
                        edtCorreoRegistro.error = "Este correo ya tiene una cuenta"
                        edtCorreoRegistro.requestFocus()
                    } else {
                        val mensajeError = exception?.localizedMessage ?: "No se pudo crear la cuenta"
                        Toast.makeText(this, mensajeError, Toast.LENGTH_LONG).show()
                    }
                }
            }
    }

    // Cierra RegistroActivity y regresa a la pantalla anterior mediante finish().
    fun volverRegistroOnClick(view: View) {
        finish()
    }

    // Cierra RegistroActivity para volver a LoginActivity mediante finish().
    fun irAlLoginOnClick(view: View) {
        finish()
    }
}