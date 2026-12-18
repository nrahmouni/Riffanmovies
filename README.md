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
