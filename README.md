# UTEQ Informativa — Danna

Proyecto adaptado de PracticaTresSuperBaseDanna. Conserva Gradle 9.6.0, AGP 9.5.2, Kotlin serialization, SDK 37 y Supabase 3.6.0 del original. Se añadió Glide y se retiró el login y directorio de alumnos.

1. Extraer ZIP y abrir la carpeta UTEQInformativa_Danna (contiene settings.gradle.kts).
2. Usar el mismo Gradle JDK que en la práctica anterior. Sincronizar Gradle.
3. En app > res > layout abrir activity_noticias.xml, activity_videos.xml y activity_revistas.xml. Seleccionar Design o Split. Cada XML tiene tools:listitem y los items tienen textos e imágenes de ejemplo (solo vista previa). Si el renderizador API 37 falla, elegir API 35 o 34 en la barra de diseño si está instalada; esto no cambia compileSdk.
4. Crear un proyecto nuevo en Supabase y ejecutar supabase/01_crear_tablas.sql en SQL Editor. Contiene 7 registros de referencia; faltan 23 para tener 10 por sección. Verificar enlaces y completar datos reales.
5. En Storage crear bucket público portadas, subir los JPG de supabase/portadas y ejecutar 02_portadas.sql reemplazando TU-PROYECTO por el identificador real. Las imágenes locales son respaldo.
6. En local.properties (raíz) conservar sdk.dir si existe y añadir SUPABASE_URL y SUPABASE_KEY con los datos del nuevo proyecto (clave publishable o anon, nunca service_role). Ver local.properties.ejemplo.
7. Sincronizar y ejecutar app. Los botones cambian entre tres diseños y consultan hasta 10 registros ordenados. Pulsar Actualizar para repetir consulta.

No se requiere login. RLS permite solo lectura pública. No subir local.properties a GitHub. Las imágenes de referencia no constituyen capturas de ejecución. No se ha compilado en este entorno.
