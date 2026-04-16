# BMC Helix Mock Server

Servidor mock configurable para simular la API REST de BMC Helix ITSM y probar la integracion PMS sin acceso al entorno real.

## Que ofrece

- Endpoints HTTP compatibles con rutas de Helix relevantes para PMS
- Configuracion dinamica de respuestas por `metodo + path`
- Cambio de `status code`, cabeceras, `content-type` y `body`
- Uso directo desde Postman
- Valores por defecto para login, metadata, alta, consulta, historico y busqueda de `incident`, `change` y `problem`

## Arranque

```bash
cd mock-server
mvn spring-boot:run
```

Puerto por defecto: `8089`

Base URL:

```text
http://localhost:8089
```

## Endpoints mock incluidos

- `POST /api/rx/authentication/loginrequest`
- `GET /api/metadata/incident`
- `GET /api/metadata/change`
- `GET /api/metadata/problem`
- `GET /api/metadata/{type}`
- `GET /api/attachment/download/{dataSource}/{attachmentFieldId}/{dataSourceId}`
- `GET /api/v2/api/schemaReport`
- `GET /api/v2/api/validate`
- `POST /api/v2/incident`
- `POST /api/v2/change`
- `POST /api/v2/problem`
- `GET /api/v2/incident/{id}`
- `GET /api/v2/change/{id}`
- `GET /api/v2/problem/{id}`
- `PATCH /api/v2/incident/{id}`
- `PATCH /api/v2/change/{id}`
- `PATCH /api/v2/problem/{id}`
- `POST /api/v2/incident/search`
- `POST /api/v2/change/search`
- `POST /api/v2/problem/search`
- `POST /api/v2/ticket/search`
- `POST /api/v2/foundation/supportGroups`
- `GET /api/v2/incident/{id}/recommended/{ticketType}`
- `GET /api/v2/problem/{id}/recommended/{ticketType}`
- `GET /api/v2/person/{id}`
- `GET /api/v2/person/permission`
- `GET /api/v2/worknote/incident/{id}`
- `GET /api/v2/worknote/change/{id}`
- `GET /api/v2/worknote/problem/{id}`
- `GET /api/v2/worknote/{type}/{id}`
- `POST /api/v2/worknote/{type}/{id}`

Las rutas exactas configuradas tienen prioridad sobre las rutas con plantilla. Por ejemplo,
`GET /api/v2/incident/INC000000000001` conserva su respuesta concreta, y otros IDs pueden resolverse con
`GET /api/v2/incident/{id}`.

Si una ruta no esta configurada, el mock responde `404` con un JSON indicando que no existe configuracion.

## API de administracion

### Listar configuracion activa

```http
GET /__admin/mocks
```

### Crear o sobrescribir una respuesta mock

```http
POST /__admin/mocks
Content-Type: application/json
```

```json
{
  "method": "GET",
  "path": "/api/v2/incident/INC999",
  "status": 200,
  "contentType": "application/json",
  "headers": {
    "X-Mock-Scenario": "postman-demo"
  },
  "body": {
    "id": "INC999",
    "summary": "Ticket configurado manualmente",
    "status": "Resolved",
    "statusReason": "Solved Permanently"
  }
}
```

### Eliminar una configuracion

```http
DELETE /__admin/mocks?method=GET&path=/api/v2/incident/INC999
```

### Restaurar valores por defecto

```http
POST /__admin/mocks/reset
```

## Escenarios preparados

El mock incluye escenarios de negocio activables con una sola llamada.

### Listar escenarios disponibles

```http
GET /__admin/mocks/scenarios
```

### Activar un escenario

```http
POST /__admin/mocks/scenarios/activate?code=happy-path
```

### Catalogo actual

| Codigo | Descripcion |
|---|---|
| `happy-path` | Flujo nominal completo con alta, consulta, historico y busqueda con resultados |
| `ticket-open` | Ticket existente en estado abierto o asignado para incident, change y problem |
| `ticket-in-progress` | Ticket en curso con varias entradas de historico para incident, change y problem |
| `ticket-resolved` | Ticket resuelto con motivo de cierre para incident, change y problem |
| `search-empty` | Busqueda sin resultados para incident, change y problem |
| `history-empty` | Ticket correcto pero sin worknotes para incident, change y problem |
| `technical-error-500` | Error tecnico del backend Helix para incident, change y problem |
| `not-found-404` | Ticket no encontrado para incident, change y problem |

## Flujo recomendado con Postman

1. Arrancar el mock server.
2. Activar un escenario con `POST /__admin/mocks/scenarios/activate?code=...` o configurar una ruta concreta con `POST /__admin/mocks`.
3. Ejecutar desde Postman las llamadas del cliente PMS contra `http://localhost:8089/api/...`.
4. Cambiar respuestas en caliente si quieres probar errores, tickets cerrados, historicos vacios o timeouts logicos.

## Latencia simulada

Se puede añadir latencia fija por configuracion:

```yaml
bmchelix:
  mock:
    simulateLatencyMs: 1500
```

## Notas

- El mock actual es en memoria. Al reiniciar la aplicacion se pierde la configuracion manual y se restauran los defaults.
- Si quereis, el siguiente paso natural es persistir escenarios en fichero JSON o YAML y cargarlos automaticamente.
