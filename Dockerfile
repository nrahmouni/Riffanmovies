FROM node:22-alpine
WORKDIR /app
COPY web/package.json web/package-lock.json ./
RUN npm ci --omit=dev --ignore-scripts --no-audit --no-fund && npm cache clean --force
COPY --chown=node:node web/ ./
ENV NODE_ENV=production PORT=8080 BASE_PATH=/riffanmovies/ MEDIA_ROOT=/media CATALOG_FILE=/config/catalog.json
USER node
RUN mkdir -m 700 /home/node/.riffanmovies
EXPOSE 8080
HEALTHCHECK --interval=30s --timeout=5s --start-period=10s --retries=3 CMD node -e "fetch('http://127.0.0.1:8080'+(process.env.BASE_PATH||'/riffanmovies/').replace(/\/?$/,'/')+'healthz').then(r=>process.exit(r.ok?0:1)).catch(()=>process.exit(1))"
CMD ["node", "server.mjs"]
