# RiffanMovies

Versión web independiente para convivir con RiffanTV y RiffanHome en el mismo VPS. El código Android decompilado original sigue intacto en `sources/` y `resources/`. La implementación web está en `web/`, sin anuncios ni dependencias IA.

## Inicio local

Requiere Node.js 22+:

```bash
cd web
npm test
npm start
```

Abre http://localhost:8080/riffanmovies/.

## Catálogo propio de RiffanTV

Docker Compose conecta por defecto con `https://riffantv.duckdns.org/api/channel/get_list`, utilizando exclusivamente los filtros `type=movies` y `type=series` y páginas de hasta 500 títulos. Se respetan los metadatos y recuentos devueltos por la API; el catálogo se sincroniza cada cinco minutos cuando se solicita. Los canales y deportes no se importan.

Si el servidor de RiffanTV tiene configurado `EXTERNAL_CATALOG_API_KEY`, coloca **esa misma clave** en el archivo privado `.env` de RiffanMovies:

```dotenv
RIFFANTV_CATALOG_API_KEY=TU_CLAVE
```

Nunca se envía al navegador ni se almacena en Git. La API propia debe estar desplegada antes de arrancar la app. RiffanMovies obtiene los episodios mediante el endpoint público de detalle de RiffanTV y resuelve las fuentes al pulsar reproducir, utilizando `/api/extract/stream`. Solo acepta enlaces de reproducción HTTPS del propio servidor: si el resolutor devuelve una URL privada o externa, no la expone. Para HLS en navegadores sin soporte nativo, utiliza el reproductor HLS.js servido por RiffanTV en `/vendor/hls.min.js` cuando ambas apps comparten el dominio.

## Proveedores independientes (prioridad de reproducción)

`web/providers.mjs` admite adaptadores de GnulaHD, Movidy, BingeTrix y SeriesMetro con endpoints **autorizados por el operador**. El modo Automático consulta en paralelo los proveedores configurados, acepta la primera respuesta directa compatible con el idioma solicitado y recurre a RiffanTV cuando ninguno ofrece una fuente. La ficha y la búsqueda conservan títulos, carátulas, fondos, sinopsis, géneros, puntuación y año que existan en las respuestas. Se completan los datos ausentes de los títulos coincidentes sin cambiar sus identificadores originales.

Para habilitar los adaptadores, configura `RIFFANMOVIES_PROVIDERS_JSON` en el archivo privado `.env` del VPS. Ejemplo de estructura (los dominios y rutas son ilustrativos, no servidores activos):

```dotenv
RIFFANMOVIES_PROVIDERS_JSON='{"gnula":{"origin":"https://tu-servidor.example","catalog":"/catalog","search":"/search","play":"/play","series":"/series","imageOrigins":["https://imagenes.example"],"mediaOrigins":["https://video.example"]}}'
```

Las otras claves admitidas son `movidy`, `bingetrix` y `seriesmetro`. Cada una puede tener su propio origen, rutas, `apiKey` (Bearer opcional) y lista de orígenes HTTPS de vídeo e imágenes. Se pueden usar independientemente los endpoints de catálogo, búsqueda y reproducción:

| Endpoint GET configurado | Parámetros | Respuesta |
|---|---|---|
| catalog | limit=500 | `{items: [...]}` |
| search | q | `{items: [...]}` |
| series | title, tmdbId, mediaType, year, season, language | `{activeSeason, seasons:[{number,name,episodeCount}], episodes:[{number,season,title}]}` |
| play | title, tmdbId, mediaType, year, language, season, episode | `{tracks:[{url,kind,language,mime}]}` |

Las películas/series aceptan `id,title,mediaType,tmdbId,year,poster,backdrop,description,genres,rating`. Las claves alternativas `img`, `posterUrl`, `backdropUrl`, `overview` también se normalizan. Para fuentes HTML autorizadas pueden utilizarse `searchFormat` y `catalogFormat` con `gnula-html`, `movidy-html` o `seriesmetro-html`; el adaptador reconoce enlaces de ficha, títulos, imágenes lazy-load y metadatos estructurados de las tarjetas. No inventa imágenes que no existan. El catálogo independiente se limita a 500 títulos solicitados por proveedor; la búsqueda permite localizar otros títulos.

No se incluyen dominios de terceros activos, descifrado de reproductores, tokens extraídos de HTML ni mecanismos para superar restricciones de acceso. Los streams deben ser directos HLS, MP4 o WebM, reproducibles en el navegador (CORS cuando sea necesario) y pertenecer a un origen configurado. Sin configurar los endpoints, RiffanTV sigue funcionando como única fuente. Las conexiones y carátulas externas requieren una comprobación real una vez configuradas.

### Adaptación del backend Cinemax

La aplicación web conserva su interfaz, su puerto Docker 8080, la ruta `/riffanmovies/` y el respaldo de RiffanTV. Se ha adaptado el contrato de tarjetas y pistas del ZIP Cinemax al servidor Node existente, sin crear un segundo proceso Express ni añadir dependencias de compilación.

- `searchParam` (por defecto `q`), `pageParam` (por defecto `page`) y `catalogPages` (1–5) permiten paginar los catálogos y adaptar la búsqueda a endpoints públicos autorizados. Se aceptan `languages`, `lang`, `quality` y `rawM3u8` además de los campos antiguos.
- `proxyImages: true` entrega carátulas permitidas bajo `/riffanmovies/api/img-proxy`. `proxyMedia: true` permite entregar HLS directo que devuelva el endpoint autorizado, incluidos manifiestos hijos, segmentos, inicialización y claves AES-128 estándar bajo `/riffanmovies/api/hls-proxy/` y `/riffanmovies/api/ts-proxy/`. Ambos están desactivados por defecto. El proxy usa tickets firmados, orígenes permitidos, resolución IPv4 pública fijada a la conexión y límites de tamaño y concurrencia. No acepta una URL arbitraria ni cabeceras de acceso del navegador, ni sigue redirecciones. No implementa extracciones de tokens, descifrado de reproductores de terceros ni DRM.
- `GET /riffanmovies/api/providers` permite distinguir entre proveedores no configurados, pendientes de consulta y el resultado del último intento de catálogo (correcto, parcial o no disponible). No devuelve claves ni dominios privados. La respuesta de `api/catalog` incluye el mismo estado tras consultar el catálogo.
- El reproductor conserva HLS.js existente y dispone de recuperación acotada de errores de red y decodificación.

Ejemplo de configuración para un servidor autorizado, sin clave cuando el operador publica el catálogo y las pistas sin autenticación:

```dotenv
RIFFANMOVIES_PROVIDERS_JSON='{"gnula":{"origin":"https://tu-servidor.example","search":"/search","catalog":"/catalog","play":"/play","series":"/series","searchParam":"q","catalogPages":3,"imageOrigins":["https://imagenes.example"],"mediaOrigins":["https://video.example"],"proxyImages":true,"proxyMedia":true}}'
```

Los dominios .example son ilustrativos. Es necesario configurar los endpoints y orígenes reales autorizados en el VPS; los cuatro nombres de proveedores por sí solos no activan servicios externos. La configuración de un título y una respuesta HTTP correcta no garantizan la reproducción: comprueba también el vídeo real.

## Catálogo de la aplicación Android

El ZIP contiene las clases Java de los modelos de catálogo, pero no una exportación completa de los títulos y vídeos. Se reconocen `HomeVideoPageEntry`, `HomeVideoEntity`, `RecommandVideosEntity`, `VideoInfoModel` y `VideoBean` en los datos JSON: `list`, `hotVideos`, `recommandVideos`, `vod_name`, `vod_pic`, `vod_year`, `vod_blurb`, `vod_tag`, `vod_collection`, `vod_url`, `play_url` y `episodeNum`. El adaptador también acepta el formato web de `deploy/catalog.example.json`.

Coloca la exportación original autorizada en `deploy/catalog.json` (archivo privado excluido de Git); si está en una API JSON HTTPS autorizada y accesible, añade `ORIGINAL_CATALOG_URL=https://...` en `.env`. La conexión admite GET y POST (formulario o JSON) con credenciales autorizadas proporcionadas por el operador y se cachea durante cinco minutos. No descarga contenido de catálogos privados sin credenciales ni implementa protocolos propietarios. Consulta [el análisis técnico de Movies](deploy/MOVIES_API.md) para conocer los puntos de integración identificados en el APK. No se incluyen catálogos ficticios: sin catálogo configurado, la web muestra un estado vacío. Si un título carece de fuente reproducible, aparece deshabilitado el botón de reproducción. Las películas y series con múltiples entradas ambiguas deberán verificarse con muestras del JSON real.

También puede escanear archivos MP4/WebM/M4V/OGV/MOV bajo `media/`, incluyendo subcarpetas, ofreciendo reproducción directa y soporte para peticiones HTTP Range. El reproductor reproduce HLS si el navegador es compatible de forma nativa; no incluye todavía un motor HLS por JavaScript ni transcoding. La compatibilidad con códecs depende del dispositivo. No se incluye ninguna URL de vídeo no verificada.

## Docker en VPS

```bash
mkdir -p media deploy
docker compose up -d --build
curl -fsS http://127.0.0.1:3086/riffanmovies/healthz
```

El servicio tiene un nombre dedicado (`riffanmovies`), se ejecuta sin root y responde exclusivamente en el puerto local 3086. Cambia `RIFFANMOVIES_PORT` en `.env` si ese puerto está ocupado y adapta el proxy.

### Ruta /riffanmovies/ en el dominio existente

La URL objetivo es `https://riffantv.duckdns.org/riffanmovies/`. Si el proxy existente es Nginx en el host, añade las dos reglas de `deploy/nginx-location.conf` dentro del bloque HTTPS de ese dominio, sin reemplazar las reglas de RiffanTV o RiffanHome. Ejecuta `nginx -t` antes de recargar. Si Nginx está en un contenedor o usas Traefik/Dokploy, no apliques directamente la dirección localhost del fragmento: conecta el servicio a la red del proxy y configura un router con la regla PathPrefix(`/riffanmovies/`) sin quitar el prefijo, puerto interno 8080 y middleware de redirección para `/riffanmovies`. Comprueba también que el dominio mantenga su certificado y el router raíz existente.

No se modifica el proxy automáticamente: hay que identificar la configuración real del VPS.

## Actualización

```bash
git pull --ff-only origin main
docker compose up -d --build
curl -fsS http://127.0.0.1:3086/riffanmovies/healthz
```

### Despliegue automático (VPS con systemd)

Instalación única como root en el VPS donde ya está desplegado el proyecto:

```bash
cd /root/Riffanmovies && git pull --ff-only origin main && bash deploy/install-autodeploy.sh
```

El temporizador consulta `origin/main` aproximadamente cada minuto tras finalizar la comprobación anterior. Solo reconstruye el servicio `web` cuando el commit pendiente no se ha desplegado correctamente. No hace force-push, reset, down ni prune; respeta los cambios locales, `.env`, los datos montados y las redes existentes de Traefik. Comprueba el healthcheck de Docker y, si el arranque falla, intenta recuperar la imagen anterior (si la referencia de imagen sigue siendo la misma). Un fallo se registra y se reintenta en el siguiente ciclo. El healthcheck no verifica la disponibilidad de los vídeos ni la respuesta del catálogo externo.

```bash
systemctl list-timers riffanmovies-autodeploy.timer
journalctl -u riffanmovies-autodeploy.service -n 40 --no-pager
```

Para detener las futuras actualizaciones: `systemctl disable --now riffanmovies-autodeploy.timer`. La app sigue funcionando. Si cambias de ubicación del proyecto, adapta la unidad y el instalador. Si se actualizan los scripts de despliegue, vuelve a ejecutar el instalador para instalar la nueva versión. El acceso a GitHub debe funcionar sin interacción con las credenciales ya configuradas en el VPS; no se necesitan webhooks públicos ni guardar claves en el repositorio.

## Acceso

La publicación por defecto es sin autenticación. No expongas archivos que deban permanecer privados ni contenido que no tengas derecho a distribuir. Si lo necesitas, define `RIFFANMOVIES_USER` y `RIFFANMOVIES_PASSWORD` en el fichero `.env` y usa exclusivamente HTTPS. El historial y favoritos se guardan por navegador, no se sincronizan entre dispositivos.
