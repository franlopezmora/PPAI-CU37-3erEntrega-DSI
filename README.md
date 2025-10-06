<h1 align="center">PPAI CU37 – Backend Java + Frontend React</h1>
<p align="center">
  <i>Diseño de Sistemas de Información · UTN FRC</i><br>
  <b>Implementación del caso de uso “Cerrar Orden de Inspección”</b>
</p>

---

## Descripción

Este repositorio contiene una implementación simplificada del caso de uso “Cerrar Orden de Inspección” con:

- Backend en Java (Spring Boot 3, Maven)
- Frontend en React + Vite + TypeScript + Tailwind CSS

Todo el contenido previo en C# fue removido para dejar un repo limpio y consistente.

---

## Requisitos

- Java 17+ (JDK)
- Maven 3.9+
- Node.js 18+ y npm

---

## Levantar el proyecto

### 1) Backend (Spring Boot)

```bash
cd backend
mvn spring-boot:run
# Servirá en http://localhost:8080
```

Endpoints disponibles:
- GET `/health`
- GET `/api/ordenes/eligibles`
- GET `/api/motivos`
- POST `/api/ordenes/{numero}/cerrar`

Nota: si el puerto 8080 está en uso, puedes levantar en otro puerto:
```bash
mvn spring-boot:run -Dspring-boot.run.jvmArguments="-Dserver.port=8081"
```

### 2) Frontend (Vite)

```bash
cd frontend
npm install
npm run dev -- --host
# Abre http://localhost:5174 (o el puerto que indique Vite)
```

El proxy del dev server reenvía `/api` al backend en `http://localhost:8080` (ver `frontend/vite.config.ts`).

---

## Estructura

| Carpeta / Archivo | Descripción |
|-------------------|-------------|
| `backend/` | Aplicación Spring Boot (controladores, servicios y dominio) |
| `frontend/` | React + Vite + Tailwind; UI para cerrar órdenes |
| `README.md` | Este documento |

---

## Scripts útiles

Backend:
```bash
mvn clean package -DskipTests
mvn spring-boot:run
```

Frontend:
```bash
npm run dev
npm run build
npm run preview
```

---

## Notas

- `.gitignore` ignora `backend/target/` (artefactos de Maven).
- Si cambias el puerto del backend, actualiza el `proxy` en `frontend/vite.config.ts`.

