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

## Conexión autorizada

RiffanMovies admite un fichero exportado del catálogo original en deploy/catalog.json, o una URL HTTPS aprobada por el proveedor. En .env se puede configurar ORIGINAL_CATALOG_URL, ORIGINAL_CATALOG_METHOD (GET/POST), ORIGINAL_CATALOG_FORMAT (form/json), ORIGINAL_CATALOG_BODY, ORIGINAL_CATALOG_PAGE_PARAM y ORIGINAL_CATALOG_MAX_PAGES (1-100).
ORIGINAL_CATALOG_HEADERS_JSON permite aportar credenciales válidas proporcionadas oficialmente para esta integración; nunca se deben versionar credenciales. Si la API requiere una firma especial no disponible para clientes web, se necesita acceso oficial o una exportación autorizada.

El adaptador no simula dispositivos, no fabrica firmas, no repite tokens de la app ni descarga contenido protegido. La reproducción depende de que la fuente autorizada sea compatible y accesible por el navegador. La consulta de detalle autenticada no está implementada automáticamente, por lo que las entradas sin fuentes requieren una exportación enriquecida o un API autorizado que las incluya.
