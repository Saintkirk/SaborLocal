package com.example.saborlocal

import android.content.Intent
import android.os.Bundle
import android.widget.ImageButton
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ListaActivity : AppCompatActivity() {

    private lateinit var btnIA: ImageButton
    private lateinit var btnAgregar: ImageButton
    private lateinit var btnSalir: ImageButton

    // Botones de las tarjetas estáticas (para la Actividad 1)
    private lateinit var btnVerRestaurante1: ImageButton // Nota: En tu XML es un Button, pero usamos View para ser genéricos
    private lateinit var btnVerRestaurante2: android.widget.Button
    private lateinit var btnVerRestaurante3: android.widget.Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_lista)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Traemos los botones del encabezado
        btnIA = findViewById(R.id.btnIA)
        btnAgregar = findViewById(R.id.btnAgregar)
        btnSalir = findViewById(R.id.btnSalir)

        // Traemos los botones de las tarjetas estáticas
        btnVerRestaurante1 = findViewById(R.id.btnVerRestaurante1)
        btnVerRestaurante2 = findViewById(R.id.btnVerRestaurante2)
        btnVerRestaurante3 = findViewById(R.id.btnVerRestaurante3)

        // --- Navegación del encabezado ---

        // Abre la IA
        btnIA.setOnClickListener {
            startActivity(Intent(this, IaActivity::class.java))
        }

        // Abre Agregar
        btnAgregar.setOnClickListener {
            startActivity(Intent(this, AgregarActivity::class.java))
        }

        // Cierra la sesión (Para la Actividad 1, esto simula cerrar sesión y volver al Login)
        btnSalir.setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
        }

        // --- Interacción con las filas (Tarjetas estáticas para la Actividad 1) ---
        // En la Actividad 2, esto se reemplazará por el RecyclerView.

        btnVerRestaurante1.setOnClickListener {
            abrirDetalle("La Picada de Ñuñoa", "Comida Chilena", "Excelentes porciones y sabor casero.", 5, 12)
        }

        btnVerRestaurante2.setOnClickListener {
            abrirDetalle("Trattoria Bella", "Comida Italiana", "La mejor pasta de la comuna.", 4, 8)
        }

        btnVerRestaurante3.setOnClickListener {
            abrirDetalle("Sushi Norte", "Comida Asiática", "Sushi fresco y bien presentado.", 5, 3)
        }
    }

    // Función auxiliar para abrir el Detalle con los datos de la fila (Indicador 13)
    private fun abrirDetalle(nombre: String, tipo: String, comentario: String, puntaje: Int, visitas: Int) {
        val intent = Intent(this, DetalleActivity::class.java)
        intent.putExtra("EXTRA_NOMBRE", nombre)
        intent.putExtra("EXTRA_TIPO", tipo)
        intent.putExtra("EXTRA_COMENTARIO", comentario)
        intent.putExtra("EXTRA_PUNTAJE", puntaje)
        intent.putExtra("EXTRA_VISITAS", visitas)
        startActivity(intent)
    }
}