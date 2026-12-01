package ec.edu.uteq.directorioalumnos

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import com.bumptech.glide.Glide

class PublicacionAdapter(
    private val contexto: Context,
    private val datos: List<Publicacion>,
    private val tabla: String
) : BaseAdapter() {
    override fun getCount() = datos.size
    override fun getItem(position: Int) = datos[position]
    override fun getItemId(position: Int) = datos[position].id

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val revista = tabla == "revistas"
        val diseno = when (tabla) {
            "revistas" -> R.layout.item_revista
            "videos_youtube" -> R.layout.item_video
            else -> R.layout.item_noticia
        }
        val vista = convertView ?: LayoutInflater.from(contexto).inflate(diseno, parent, false)
        val dato = getItem(position)
        vista.findViewById<TextView>(R.id.titulo).text = dato.titulo
        vista.findViewById<TextView>(R.id.fecha).text = if (revista)
            "Año: ${dato.anio}  Mes: ${dato.mes}" else "Publicado el: ${dato.fecha_publicacion}"
        val categoria = vista.findViewById<TextView>(R.id.categoria)
        categoria?.text = dato.categoria
        categoria?.setTextColor(if (dato.categoria == "Académica") 0xFF756300.toInt() else 0xFF24623D.toInt())
        categoria?.visibility = if (tabla == "noticias") View.VISIBLE else View.GONE
        val enlace = vista.findViewById<TextView>(R.id.enlace)
        enlace.text = when (tabla) {
            "revistas" -> "Abrir revista"
            "videos_youtube" -> "Ver video"
            else -> "Leer noticia"
        }
        enlace.contentDescription = "${enlace.text}: ${dato.titulo}"
        enlace.setOnClickListener { abrir(dato.enlace) }
        val imagen = vista.findViewById<ImageView>(R.id.imagen)
        // Glide carga las imágenes por URL. Las imágenes locales sirven de respaldo.
        val respaldo = when {
            tabla == "noticias" && dato.enlace.contains("potencia-futuro") -> R.drawable.noticia_1
            tabla == "noticias" && dato.enlace.contains("iv-cohorte") -> R.drawable.noticia_2
            tabla == "videos_youtube" && dato.enlace.contains("yn9Lolo9Nig") -> R.drawable.video_1
            tabla == "videos_youtube" && dato.enlace.contains("7qrloFOZaNQ") -> R.drawable.video_2
            revista && dato.anio == 2025 && dato.mes == 6 -> R.drawable.revista_6
            revista && dato.anio == 2025 && dato.mes == 5 -> R.drawable.revista_5
            revista && dato.anio == 2025 && dato.mes == 4 -> R.drawable.revista_4
            else -> R.drawable.logo_uteq
        }
        Glide.with(contexto).load(dato.imagen.takeIf { it.isNotBlank() }).placeholder(respaldo).error(respaldo).into(imagen)
        imagen.setOnClickListener { abrir(dato.enlace) }
        return vista
    }

    private fun abrir(url: String) {
        try {
            val uri = Uri.parse(url)
            require(uri.scheme == "https" || uri.scheme == "http")
            contexto.startActivity(Intent(Intent.ACTION_VIEW, uri))
        } catch (e: Exception) {
            Toast.makeText(contexto, "No se pudo abrir el enlace", Toast.LENGTH_SHORT).show()
        }
    }
}
