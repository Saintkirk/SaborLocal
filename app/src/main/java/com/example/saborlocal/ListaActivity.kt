package com.example.saborlocal

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.auth.FirebaseAuth

// Activity principal que muestra la lista de visitas a restaurantes y la navegación superior.
class ListaActivity : AppCompatActivity() {

    private lateinit var rvRestaurantes: RecyclerView

    // Lista inicial de al menos 5 registros coherentes con reseñas de restaurantes.
    private val listaVisitas = listOf(
        Visita("La Picada de Ñuñoa", "Comida chilena", "Excelentes porciones y sabor casero.", 12),
        Visita("Trattoria Bella", "Comida italiana", "La mejor pasta de la comuna.", 8),
        Visita("Sushi Norte", "Comida asiática", "Sushi fresco y bien presentado.", 3),
        Visita("El Rincón Mapuche", "Comida chilena", "Cazuela y curanto tradicionales.", 15),
        Visita("Pizzería Don Salvatore", "Comida italiana", "Masa madre y horno a leña.", 6)
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_lista)

        // Ajusta los márgenes del contenedor principal para las barras del sistema.
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Obtiene el RecyclerView desde activity_lista.xml y configura su disposición vertical.
        rvRestaurantes = findViewById(R.id.rvRestaurantes)
        rvRestaurantes.layoutManager = LinearLayoutManager(this)

        // Conecta el adaptador y envía los datos de la fila seleccionada a DetalleActivity.
        rvRestaurantes.adapter = VisitaAdapter(listaVisitas) { visita ->
            val intent = Intent(this, DetalleActivity::class.java)
            intent.putExtra("EXTRA_NOMBRE", visita.restaurante)
            intent.putExtra("EXTRA_TIPO", visita.tipoComida)
            intent.putExtra("EXTRA_COMENTARIO", visita.comentario)
            intent.putExtra("EXTRA_PUNTAJE", 5)
            intent.putExtra("EXTRA_VISITAS", visita.visitas)
            startActivity(intent)
        }
    }

    // Abre la pantalla de recomendaciones con IA desde el botón btnIA del encabezado.
    fun abrirIaOnClick(view: View) {
        startActivity(Intent(this, IaActivity::class.java))
    }

    // Abre la pantalla para agregar reseñas desde el botón btnAgregar del encabezado.
    fun abrirAgregarOnClick(view: View) {
        startActivity(Intent(this, AgregarActivity::class.java))
    }

    // Cierra la sesión actual en Firebase y regresa a LoginActivity limpiando la pila.
    fun cerrarSesionOnClick(view: View) {
        FirebaseAuth.getInstance().signOut()
        Toast.makeText(this, "Sesión cerrada", Toast.LENGTH_SHORT).show()
        val intent = Intent(this, LoginActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
        finish()
    }
}