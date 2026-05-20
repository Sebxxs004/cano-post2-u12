# Mi App - Proyecto Spring Boot (Unidad 12)

![CI/CD Status](https://github.com/<usuario>/<repo>/actions/workflows/ci.yml/badge.svg)

Este repositorio contiene una aplicación Spring Boot contenedorizada y lista para ser desplegada en Railway, así como un pipeline de CI/CD configurado con GitHub Actions, cumpliendo con los requisitos de los laboratorios "Post-Contenido 1" y "Post-Contenido 2".

## Pipeline CI/CD

El pipeline se activa automáticamente en cada push a `main` y realiza:
1. Compilación con Maven y ejecución de pruebas unitarias.
2. Generación de reporte de cobertura JaCoCo.
3. Construcción de la imagen Docker con multi-stage build.
4. Publicación de la imagen en Docker Hub con tags `latest` y `sha-<commit>`.

### Configuración de Secrets en GitHub
Para que el pipeline pueda publicar la imagen, es necesario configurar los siguientes **Secrets** en tu repositorio (`Settings` → `Secrets and variables` → `Actions` → `New repository secret`):
- `DOCKERHUB_USERNAME`: Tu nombre de usuario en Docker Hub.
- `DOCKERHUB_TOKEN`: Tu Access Token generado en Docker Hub (desde `Account Settings` → `Security`).

## Imagen Docker

Puedes probar la imagen publicada localmente descargándola desde Docker Hub:

```bash
docker pull <usuario>/mi-spring-app:latest
docker run -p 8080:8080 -e SPRING_PROFILES_ACTIVE=dev <usuario>/mi-spring-app:latest
```

*(Recuerda reemplazar `<usuario>` con tu nombre de usuario de Docker Hub)*

---

## Construcción y Ejecución Local (Docker Compose)

### Prerrequisitos
- Docker y Docker Compose instalados.

### Pasos

1. Levantar la aplicación y la base de datos PostgreSQL localmente:
   ```bash
   docker compose up -d --build
   ```

2. Verificar que los contenedores están corriendo:
   ```bash
   docker compose ps
   ```

3. Comprobar el estado de salud de la aplicación:
   ```bash
   curl http://localhost:8080/actuator/health
   # Debería retornar: {"status":"UP"}
   ```

4. Probar el endpoint REST:
   ```bash
   curl http://localhost:8080/api/productos
   ```

## Despliegue en Railway

1. Inicia sesión en [Railway](https://railway.app/).
2. Crea un nuevo proyecto: **"Deploy from GitHub repo"** y selecciona este repositorio.
3. En el panel del proyecto, haz clic en **"+ New"** → **"Database"** → **"Add PostgreSQL"**.
4. Ve al servicio de la aplicación, pestaña **"Variables"** y agrega:
   - `SPRING_PROFILES_ACTIVE=prod`
   - `DATABASE_URL=${{Postgres.DATABASE_URL}}`
   - `DB_USER=${{Postgres.PGUSER}}`
   - `DB_PASS=${{Postgres.PGPASSWORD}}`
5. En **"Settings"** → **"Networking"**, haz clic en **"Generate Domain"**.
6. Verifica el despliegue con la URL proporcionada por Railway.
