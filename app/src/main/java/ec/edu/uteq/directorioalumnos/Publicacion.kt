package ec.edu.uteq.directorioalumnos

import kotlinx.serialization.Serializable

// Los campos opcionales permiten reutilizar el modelo en las tres tablas.
@Serializable
data class Publicacion(
    val id: Long = 0,
    val titulo: String,
    val imagen: String = "",
    val enlace: String,
    val categoria: String = "",
    val fecha_publicacion: String = "",
    val anio: Int = 0,
    val mes: Int = 0
)
