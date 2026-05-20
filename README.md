# Mi App - Proyecto Spring Boot (Unidad 12)

Este repositorio contiene una aplicación Spring Boot contenedorizada y lista para ser desplegada en Railway, cumpliendo con los requisitos del laboratorio "Post-Contenido 1 — Laboratorio: Contenedorizar la Aplicación Spring Boot y Desplegar en Railway".

## Construcción y Ejecución Local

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

1. Haz un fork o sube este repositorio a tu cuenta de GitHub.
2. Inicia sesión en [Railway](https://railway.app/).
3. Crea un nuevo proyecto: **"Deploy from GitHub repo"** y selecciona este repositorio.
4. En el panel del proyecto, haz clic en **"+ New"** → **"Database"** → **"Add PostgreSQL"**.
5. Ve al servicio de la aplicación, pestaña **"Variables"** y agrega:
   - `SPRING_PROFILES_ACTIVE=prod`
   - `DATABASE_URL=${{Postgres.DATABASE_URL}}`
   - `DB_USER=${{Postgres.PGUSER}}`
   - `DB_PASS=${{Postgres.PGPASSWORD}}`
6. En **"Settings"** → **"Networking"**, haz clic en **"Generate Domain"**.
7. Verifica el despliegue con la URL proporcionada por Railway.

---

**URL Desplegada en Railway:** `[Pendiente de configurar en Railway]`
