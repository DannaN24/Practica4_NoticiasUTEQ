
# Práctica 4 - Noticias UTEQ

## Descripción

En esta práctica se desarrolló una aplicación móvil para consultar las noticias, videos y revistas de la Universidad Técnica Estatal de Quevedo (UTEQ).

La aplicación fue desarrollada en Android Studio utilizando Kotlin y XML, con una conexión a Supabase que permite obtener la información almacenada en la base de datos. Además, se implementó un diseño sencillo y organizado, utilizando los colores institucionales, iconos y tarjetas personalizadas para mejorar la presentación de la información.

## Objetivo

Desarrollar una aplicación Android conectada a Supabase que permita consultar y visualizar información institucional mediante listados personalizados, aplicando los conocimientos adquiridos durante las clases.

## Capturas de pantalla

<div align="center">
  <table>
    <tr>
      <th>Noticias</th>
      <th>Videos</th>
      <th>Revistas</th>
    </tr>
    <tr>
      <td><img src="capturas/noticias.png" width="250"/></td>
      <td><img src="capturas/videos.png" width="250"/></td>
      <td><img src="capturas/revistas.png" width="250"/></td>
    </tr>
  </table>
</div>

## Funcionalidades

- Visualización de las últimas 10 noticias institucionales.
- Visualización de los últimos 10 videos publicados.
- Consulta de las últimas 10 revistas mensuales.
- Carga de imágenes desde Internet mediante Glide.
- Ordenamiento de las publicaciones por fecha descendente.
- Apertura de noticias, videos y revistas mediante enlaces externos.
- Actualización de la información desde Supabase.
- Navegación entre las tres interfaces.
- Diseño personalizado con iconos, tarjetas y colores institucionales.

## Tecnologías utilizadas

| Tecnología | Descripción |
|---|---|
| Android Studio | Entorno de desarrollo |
| Kotlin | Lenguaje de programación |
| XML | Diseño de interfaces |
| Supabase | Conexión y almacenamiento de datos |
| PostgreSQL | Base de datos |
| Glide | Carga de imágenes |
| ListView | Visualización de listados |
| BaseAdapter | Adaptadores personalizados |
| Intent | Apertura de enlaces externos |
| Gradle | Gestión de dependencias |

## Base de datos

Para esta práctica se utilizaron tres tablas en Supabase:

| Tabla | Cantidad de registros |
|---|---:|
| noticias | 37 |
| videos_youtube | 100 |
| revistas | 70 |
| **Total** | **207** |

La información fue importada mediante los scripts SQL proporcionados por el docente. La aplicación realiza las consultas correspondientes para mostrar únicamente los 10 registros más recientes de cada sección.

## Ejecución del proyecto

1. Abrir el proyecto en Android Studio.
2. Sincronizar las dependencias de Gradle.
3. Configurar la URL y la clave pública de Supabase en el archivo `local.properties`.
4. Ejecutar la aplicación en un emulador o dispositivo Android.

Por seguridad, el archivo `local.properties` no debe subirse al repositorio.

## Resultados

Se logró establecer la conexión entre Android Studio y Supabase, permitiendo visualizar correctamente las noticias, videos y revistas institucionales. También se personalizaron las interfaces para presentar la información de una manera más atractiva, organizada y fácil de utilizar.
