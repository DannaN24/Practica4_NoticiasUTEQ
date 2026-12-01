-- Después de subir los archivos al bucket público portadas, reemplaza TU-PROYECTO.
UPDATE public.noticias SET imagen = 'https://TU-PROYECTO.supabase.co/storage/v1/object/public/portadas/noticia_1.jpg' WHERE enlace LIKE '%potencia-futuro%';
UPDATE public.noticias SET imagen = 'https://TU-PROYECTO.supabase.co/storage/v1/object/public/portadas/noticia_2.jpg' WHERE enlace LIKE '%iv-cohorte%';
UPDATE public.revistas SET imagen = 'https://TU-PROYECTO.supabase.co/storage/v1/object/public/portadas/revista_6.jpg' WHERE anio=2025 AND mes=6;
UPDATE public.revistas SET imagen = 'https://TU-PROYECTO.supabase.co/storage/v1/object/public/portadas/revista_5.jpg' WHERE anio=2025 AND mes=5;
UPDATE public.revistas SET imagen = 'https://TU-PROYECTO.supabase.co/storage/v1/object/public/portadas/revista_4.jpg' WHERE anio=2025 AND mes=4;
-- La última portada está recortada en la captura original: reemplazar por la completa si es posible.
