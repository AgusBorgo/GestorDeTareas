# Gestor de Tareas

API REST para administrar tareas, hecha con **Java 21** y **Spring Boot**.
Usa estructuras de datos propias (pila, cola y lista ordenada por fecha).

## Endpoints

| Método | Ruta | Qué hace |
|---|---|---|
| GET | `/tasks` | Lista las tareas |
| POST | `/tasks` | Agrega una tarea |
| PUT | `/tasks/{title}/status?status=COMPLETA` | Cambia el estado (`PENDIENTE`, `COMPLETA` o `INCOMPLETA`) |
| DELETE | `/tasks/{title}` | Elimina una tarea |
| POST | `/tasks/save` | Guarda las tareas en archivos |
| POST | `/tasks/load` | Carga las tareas guardadas |

Ejemplo para agregar una tarea:

```json
{
  "title": "Estudiar SQL",
  "description": "JOIN y GROUP BY",
  "date": { "day": 15, "month": 1, "year": 2027 }
}
```

## Cómo correrlo

Requisito: Java 21.

- Windows: `mvnw.cmd spring-boot:run`
- Mac o Linux: `./mvnw spring-boot:run`

Queda en http://localhost:8081/tasks

---

Hecho por **Agustina Borgoña**.
