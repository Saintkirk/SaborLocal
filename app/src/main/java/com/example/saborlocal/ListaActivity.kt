package com.example.saborlocal

import android.content.Intent
import android.os.Bundle
import android.widget.ImageButton
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.auth.FirebaseAuth

class ListaActivity : AppCompatActivity() {

    private lateinit var btnIA: ImageButton
    private lateinit var btnAgregar: ImageButton
    private lateinit var btnSalir: ImageButton
    private lateinit var rvVisitas: RecyclerView

    // Lista de al menos 5 registros coherentes con la app (Indicador 11)
    private val listaVisitas = listOf(
        Visita("La Picada de Ñuñoa", "Excelentes porciones y sabor casero.", 12),
        Visita("Trattoria Bella", "La mejor pasta de la comuna.", 8),
        Visita("Sushi Norte", "Sushi fresco y bien presentado.", 3),
        Visita("El Rincón Mapuche", "Cazuela y curanto tradicionales.", 15),
        Visita("Pizzería Don Salvatore", "Masa madre y horno a leña.", 6)
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_lista)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Traemos los componentes del XML
        btnIA = findViewById(R.id.btnIA)
        btnAgregar = findViewById(R.id.btnAgregar)
        btnSalir = findViewById(R.id.btnSalir)
        rvVisitas = findViewById(R.id.rvVisitas)

        // --- Navegación del encabezado ---
        btnIA.setOnClickListener {
            startActivity(Intent(this, IaActivity::class.java))
        }

        btnAgregar.setOnClickListener {
            startActivity(Intent(this, AgregarActivity::class.java))
        }

        btnSalir.setOnClickListener {
            // Cerrar sesión en Firebase (Actividad 3)
            FirebaseAuth.getInstance().signOut()

            val intent = Intent(this, LoginActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
        }

        // --- Configurar el RecyclerView (Actividad 2) ---
        rvVisitas.layoutManager = LinearLayoutManager(this)

        // Conectamos el adaptador y definimos qué pasa al tocar la fila (Indicador 13)
        rvVisitas.adapter = VisitaAdapter(listaVisitas) { visita ->
            val intent = Intent(this, DetalleActivity::class.java)
            intent.putExtra("EXTRA_NOMBRE", visita.restaurante)
            intent.putExtra("EXTRA_TIPO", "Reseña")
            intent.putExtra("EXTRA_COMENTARIO", visita.comentario)
            intent.putExtra("EXTRA_PUNTAJE", 5)
            intent.putExtra("EXTRA_VISITAS", visita.visitas)
            startActivity(intent)
        }
    }
}