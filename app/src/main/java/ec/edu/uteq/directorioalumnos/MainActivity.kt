package ec.edu.uteq.directorioalumnos

import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.activity.enableEdgeToEdge
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import ec.edu.uteq.directorioalumnos.data.SupabaseManager
import androidx.lifecycle.lifecycleScope
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.query.Order
import kotlinx.coroutines.Job
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {
    private lateinit var lista: ListView
    private lateinit var mensaje: TextView
    private lateinit var cargando: ProgressBar
    private lateinit var encabezado: ImageView
    private var consulta: Job? = null
    private var tablaActual = "noticias"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        cargar("noticias")
    }

    private fun cargar(tabla: String) {
        consulta?.cancel()
        tablaActual = tabla
        val pantalla = when (tabla) {
            "videos_youtube" -> R.layout.activity_videos
            "revistas" -> R.layout.activity_revistas
            else -> R.layout.activity_noticias
        }
        setContentView(pantalla)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { vista, insets ->
            val barras = insets.getInsets(WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout())
            val margen = (12 * resources.displayMetrics.density).toInt()
            vista.setPadding(barras.left + margen, barras.top + margen,
                barras.right + margen, barras.bottom + margen)
            insets
        }
        ViewCompat.requestApplyInsets(findViewById(R.id.main))
        lista = findViewById(R.id.lista)
        mensaje = findViewById(R.id.mensaje)
        cargando = findViewById(R.id.cargando)
        encabezado = findViewById(R.id.encabezado)
        findViewById<Button>(R.id.btnNoticias).setOnClickListener { cargar("noticias") }
        findViewById<Button>(R.id.btnVideos).setOnClickListener { cargar("videos_youtube") }
        findViewById<Button>(R.id.btnRevistas).setOnClickListener { cargar("revistas") }
        findViewById<TextView>(R.id.reintentar).setOnClickListener { cargar(tablaActual) }
        val indicador = cargando
        encabezado.setImageResource(if (tabla == "videos_youtube") R.drawable.logo_videos else R.drawable.logo_uteq)
        lista.adapter = null
        mensaje.text = ""
        cargando.visibility = View.VISIBLE
        consulta = lifecycleScope.launch {
            try {
                // Supabase ordena los registros y devuelve solamente diez.
                val datos = SupabaseManager.client.from(tabla).select {
                    if (tabla == "revistas") {
                        order("anio", Order.DESCENDING)
                        order("mes", Order.DESCENDING)
                    } else {
                        order("fecha_publicacion", Order.DESCENDING)
                    }
                    order("id", Order.DESCENDING)
                    limit(10)
                }.decodeList<Publicacion>()
                lista.adapter = PublicacionAdapter(this@MainActivity, datos, tabla)
                if (datos.isEmpty()) mensaje.text = "No hay registros en esta sección."
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                mensaje.text = "No se pudo consultar Supabase. Revisa la conexión y las claves.\n${e.message ?: ""}"
            } finally {
                indicador.visibility = View.GONE
            }
        }
    }
}
