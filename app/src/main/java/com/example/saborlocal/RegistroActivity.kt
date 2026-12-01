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

class RegistroActivity : AppCompatActivity() {

    private lateinit var edtNombreRegistro: EditText
    private lateinit var edtCorreoRegistro: EditText
    private lateinit var edtClaveRegistro: EditText
    private lateinit var edtRepetirClaveRegistro: EditText
    private lateinit var rgComida: RadioGroup
    private lateinit var chkTerminosRegistro: CheckBox

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_registro)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        edtNombreRegistro = findViewById(R.id.edtNombreRegistro)
        edtCorreoRegistro = findViewById(R.id.edtCorreoRegistro)
        edtClaveRegistro = findViewById(R.id.edtClaveRegistro)
        edtRepetirClaveRegistro = findViewById(R.id.edtRepetirClaveRegistro)
        rgComida = findViewById(R.id.rgComida)
        chkTerminosRegistro = findViewById(R.id.chkTerminosRegistro)
    }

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

        val opcionSeleccionadaId = rgComida.checkedRadioButtonId
        val comidaPreferida = if (opcionSeleccionadaId != -1) {
            findViewById<RadioButton>(opcionSeleccionadaId).text.toString()
        } else {
            "Sin preferencia"
        }

        Toast.makeText(
            this,
            "Registro válido: $nombre ($comidaPreferida)",
            Toast.LENGTH_SHORT
        ).show()

        finish()
    }

    fun volverRegistroOnClick(view: View) {
        finish()
    }

    fun irAlLoginOnClick(view: View) {
        finish()
    }
}