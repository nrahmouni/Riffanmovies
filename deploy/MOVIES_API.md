# Análisis del catálogo Movies (Android)

Los nueve archivos DEX del APK Movie.apk coinciden byte a byte (SHA-256) con los DEX incluidos en la extracción del ZIP original. La aplicación es com.esmoviecine.movie_es, versión V3.0.0 (30000).

## Ruta de comunicación confirmada por código

- `sources/batch-6/z8/b.java`, método b(): URL base de arranque `https://kuht.52s7g.com/`.
- `sources/batch-43/da/b0.java`: cliente Retrofit/OkHttp. Utiliza cabeceras de identificación de dispositivo, token y firma. No reutilizamos las credenciales extraídas ni desactivamos la verificación TLS.
- `sources/batch-27/da/c.java`: consume la inicialización, guarda sys_conf.api_conf y actualiza el dominio de Retrofit mediante sys_conf.api_url2.
- `sources/batch-57/b9/a.java`: interfaz BrowserApiService con las rutas declaradas.
- `sources/batch-52/com/mgs/carparking/netbean/HomeMultipleEntry.java` y `sources/batch-26/com/mgs/carparking/netbean/BlockListEntry.java`: estructura de los módulos del catálogo.

| Ruta | Método | Función |
| --- | --- | --- |
| /api/public/init | POST | Configuración dinámica de la aplicación |
| /api/channel/get_list | POST | Canales/categorías |
| /api/channel/get_info | POST | Secciones del catálogo |
| /api/search/screen | POST | Filtrado de títulos |
| /api/search/result | POST | Resultados de búsqueda |
| /api/vod/info_new | POST | Información de título y fuentes |
| /sunshine/video/showHomePageVideosForPage | POST | Listado paginado de otra interfaz presente en el código |

El dominio de arranque está confirmado por análisis estático; no se ha verificado que esté disponible actualmente ni que admita clientes web. El catálogo es remoto: no está incluido como base de datos de títulos en el APK. Los modelos definen `result`, `block_list`, `vod_info`, `vod_list`, `vod_collection`, `vod_name`, `vod_pic` y `vod_url`. Las fichas pueden llegar sin fuentes hasta una consulta de detalle.

## Segundo APK: PPCine (ppcinees.apk)

El segundo APK es distinto: paquete `com.movievn.cinevi`, versión 4.0.0 (40000), 12 archivos DEX. El análisis estático del código DEX confirma:

- `classes12.dex`, clase `ob.b`, método `b()`: URL base `https://movievn.z3azky.com/`.
- `classes3.dex`, clase `tc.c0`, método `g()`: `https://movievn.m5e7.com/error.png` (imagen de error; no un servidor de catálogo confirmado).
- `classes3.dex`: contiene las mismas rutas `/api/channel/get_list`, `/api/channel/get_info`, `/api/search/result`, `/api/search/screen`, `/api/vod/info_new` y `/api/public/init` de la primera aplicación.

La URL anterior `https://kuht.52s7g.com/` no aparece en los DEX de PPCine 4.0.0. No se encontró una base de datos de títulos estática en el nuevo APK. El servidor de PPCine no se ha verificado en vivo ni se han recuperado credenciales privadas de la app. Se puede seleccionar un endpoint de PPCine en el adaptador si existe autorización para acceder a su API.

## Actualización del catálogo en RiffanMovies

La implementación usa `MOVIE_CATALOG_*`. Hay dos modos disponibles en el servidor Node y en Compose. La URL permanece vacía por defecto. Guarda la configuración privada fuera del repositorio. Usa un origen HTTPS habilitado para la integración. Los dominios de ejemplo no proporcionan datos.

```dotenv
MOVIE_CATALOG_MODE=movie-v3
MOVIE_CATALOG_URL=https://catalog.example/api/channel/get_list
MOVIE_CATALOG_MAX_PAGES=1
MOVIE_CATALOG_TTL_SECONDS=300
```

| Paso | Datos de Movie V3 | Evidencia y límites |
|---|---|---|
| Secciones | `result[].id` y `channel_name` | `b9.a.c` y `HomeTitleEntry` en la interfaz del APK |
| Fichas por sección | `channel_id`, `psize=100`, `pn=1` | `HomeRecommendMultipleListViewModel.w` en classes6.dex. El incremento de página depende del servicio contratado. |
| Módulos | `result[].block_list[].vod_info` o `vod_list[]` | `b9.a.j`, `HomeMultipleEntry` y `BlockListEntry` |
| Ficha | `id`, `videoId`, `vod_name`, `vod_pic`, `vod_year`, `vod_blurb`, `vod_tag` | `RecommandVideosEntity`. La clasificación por nombre de canal, temporadas y número de episodios es heurística. |
| Temporadas y episodios | `series_info`, `vod_collection` | `SeriesInfoEntry` y `VideoBean`. La web muestra los datos presentes en el listado. |

En modo `movie-v3` el servidor envía dos tipos de POST de formulario. Lee las secciones y pide `/api/channel/get_info` por cada ID válido en el mismo origen. Solo admite IPv4 pública y el puerto HTTPS estándar. El parámetro opcional `MOVIE_CATALOG_BODY` se aplica únicamente al listado de secciones. `MOVIE_CATALOG_HEADERS_JSON` admite cabeceras del operador para ambas consultas. El servidor omite enlaces de salto, credenciales móviles y reproducción. La URL debe apuntar al origen final autorizado. El conector no registra dispositivos, genera firmas privadas ni sigue cambios de dominio de la app.

El límite inicial es una página por sección. La lectura termina al agotar las páginas configuradas, recibir una página vacía o repetir los identificadores. Cada actualización admite hasta 48 secciones, 80 peticiones, 20 000 fichas, 32 MiB en total y 25 segundos de lecturas HTTP. Ante 502, 503 o 504 se permite un reintento por petición. Los listados de portada podrían representar solo parte del catálogo.

En modo `direct` se conserva la consulta de una única URL. Las opciones adicionales son `MOVIE_CATALOG_METHOD`, `MOVIE_CATALOG_FORMAT`, `MOVIE_CATALOG_BODY`, `MOVIE_CATALOG_PAGE_PARAM` y `MOVIE_CATALOG_MAX_PAGES`. También se admiten exportaciones autorizadas en `deploy/catalog.json`.

Comprueba `GET /riffanmovies/api/catalog`. El objeto `upstream` incluye estado y recuento de la fuente y, cuando hay títulos, la hora de actualización. La búsqueda filtra las fichas descargadas. El primer acceso tras el TTL de 30 a 3600 segundos actualiza el catálogo. En modo V3, Compose monta un volumen privado para la última copia de metadatos. En Node sin Compose define `MOVIE_CATALOG_CACHE_DIR` en un directorio dedicado con permiso de escritura. Si falla la actualización se permite la copia anterior durante una hora con `stale: true`. La denegación 401 o 403 invalida esa copia.

Las pruebas utilizan respuestas sintéticas. Para validar la integración real hacen falta dos actualizaciones de la fuente permitida con fecha distinta, `upstream.state=fresh`, fichas verificables de ambos tipos y carátulas accesibles.

### Diagnóstico de arranque de Movie V3

En `classes7.dex`, `BaseResponse.isOk()` comprueba si el campo JSON `code` vale 10000. El transporte HTTP se comprueba por separado. El adaptador de canales requiere esa señal de éxito en los dos pasos.

`SplashActivity` inicia varias operaciones. La consulta de secciones puede ejecutarse antes de que aparezca la portada. En la ruta de arranque que pasa por `u9.c.e`, el resultado de configuración decide si se llama a `u9.c.d`. Si la configuración falla, `isConf(false)` retorna. Si falla la siguiente consulta de anuncios, `setAdInfo(null)` también retorna. Ambos casos pueden dejar visible la pantalla inicial. El mero uso de WebView no permite distinguirlos.

`deploy/movie_screen.py` ejecuta una instancia independiente de la aplicación en el contenedor. Activa los mensajes de la app para ese proceso, los filtra en memoria y solo muestra contadores, estados y el código numérico de configuración de la etiqueta `conftime`. El contador de fallos de red incluye otros servicios de la app. Si faltan los marcadores, la prueba es inconclusa. La herramienta solicita el cierre al terminar las muestras. Un proceso que sale correctamente puede haberse quedado en la pantalla inicial.
