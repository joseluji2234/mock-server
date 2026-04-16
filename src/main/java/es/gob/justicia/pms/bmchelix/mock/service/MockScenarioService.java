package es.gob.justicia.pms.bmchelix.mock.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import es.gob.justicia.pms.bmchelix.mock.model.MockRouteConfigRequest;
import es.gob.justicia.pms.bmchelix.mock.model.MockScenarioView;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class MockScenarioService {
    private final MockResponseRegistry registry;
    private final ObjectMapper objectMapper;
    private final Map<String, ScenarioDefinition> scenarios = new LinkedHashMap<>();

    public MockScenarioService(MockResponseRegistry registry, ObjectMapper objectMapper) {
        this.registry = registry;
        this.objectMapper = objectMapper;
        loadScenarios();
    }

    public List<MockScenarioView> list() {
        return scenarios.entrySet().stream()
                .map(entry -> new MockScenarioView(entry.getKey(), entry.getValue().description()))
                .toList();
    }

    public boolean apply(String code) {
        ScenarioDefinition definition = scenarios.get(code);
        if (definition == null) {
            return false;
        }
        registry.reset();
        definition.routes().forEach(registry::save);
        return true;
    }

    private void loadScenarios() {
        scenarios.put("happy-path", new ScenarioDefinition(
                "Flujo nominal: login correcto, alta, consulta, historico y busqueda con resultados.",
                List.of(
                        route("POST", "/api/v2/incident", 201, """
                                {
                                  "id": "INC1000001",
                                  "summary": "Alta correcta en mock",
                                  "status": "Assigned"
                                }
                                """),
                        route("GET", "/api/v2/incident/INC1000001", 200, """
                                {
                                  "id": "INC1000001",
                                  "summary": "Alta correcta en mock",
                                  "description": "Escenario happy path",
                                  "status": "Assigned",
                                  "statusReason": "Initial Assignment",
                                  "priority": "2",
                                  "impact": "2",
                                  "urgency": "2",
                                  "createDate": "2026-04-14T10:15:30Z",
                                  "modifiedDate": "2026-04-14T11:00:00Z",
                                  "customer": {
                                    "loginId": "usuario.justicia",
                                    "fullName": "Usuario Justicia"
                                  }
                                }
                                """),
                        route("GET", "/api/v2/worknote/incident/INC1000001", 200, """
                                [
                                  {
                                    "id": "WN1001",
                                    "type": "General Information",
                                    "activityType": "Create",
                                    "note": "Incidencia registrada correctamente",
                                    "createDate": "2026-04-14T10:16:00Z",
                                    "submitter": "mock-user"
                                  },
                                  {
                                    "id": "WN1002",
                                    "type": "General Information",
                                    "activityType": "Update",
                                    "note": "Incidencia asignada al grupo de soporte",
                                    "createDate": "2026-04-14T10:30:00Z",
                                    "submitter": "mock-user"
                                  }
                                ]
                                """),
                        route("POST", "/api/v2/incident/search", 200, """
                                [
                                  {
                                    "id": "INC1000001",
                                    "summary": "Alta correcta en mock",
                                    "status": "Assigned",
                                    "priority": "2",
                                    "modifiedDate": "2026-04-14T11:00:00Z",
                                    "customer": {
                                      "loginId": "usuario.justicia",
                                      "fullName": "Usuario Justicia"
                                    }
                                  }
                                ]
                                """),
                        route("POST", "/api/v2/change", 201, """
                                {
                                  "id": "CRQ1000001",
                                  "summary": "Cambio correcto en mock",
                                  "status": "Draft"
                                }
                                """),
                        route("GET", "/api/v2/change/CRQ1000001", 200, """
                                {
                                  "id": "CRQ1000001",
                                  "summary": "Cambio correcto en mock",
                                  "description": "Escenario happy path de change",
                                  "status": "Draft",
                                  "statusReason": "Request Created",
                                  "priority": "2",
                                  "impact": "2",
                                  "urgency": "2",
                                  "createDate": "2026-04-15T10:15:30Z",
                                  "modifiedDate": "2026-04-15T11:00:00Z",
                                  "customer": {
                                    "loginId": "usuario.justicia",
                                    "fullName": "Usuario Justicia"
                                  }
                                }
                                """),
                        route("GET", "/api/v2/worknote/change/CRQ1000001", 200, """
                                [
                                  {
                                    "id": "WNC1001",
                                    "type": "General Information",
                                    "activityType": "Create",
                                    "note": "Cambio registrado correctamente",
                                    "createDate": "2026-04-15T10:16:00Z",
                                    "submitter": "mock-user"
                                  }
                                ]
                                """),
                        route("POST", "/api/v2/change/search", 200, """
                                [
                                  {
                                    "id": "CRQ1000001",
                                    "summary": "Cambio correcto en mock",
                                    "status": "Draft",
                                    "priority": "2",
                                    "modifiedDate": "2026-04-15T11:00:00Z",
                                    "customer": {
                                      "loginId": "usuario.justicia",
                                      "fullName": "Usuario Justicia"
                                    }
                                  }
                                ]
                                """),
                        route("POST", "/api/v2/problem", 201, """
                                {
                                  "id": "PBI1000001",
                                  "summary": "Problema correcto en mock",
                                  "status": "Assigned"
                                }
                                """),
                        route("GET", "/api/v2/problem/PBI1000001", 200, """
                                {
                                  "id": "PBI1000001",
                                  "summary": "Problema correcto en mock",
                                  "description": "Escenario happy path de problem",
                                  "status": "Assigned",
                                  "statusReason": "Initial Assignment",
                                  "priority": "2",
                                  "impact": "2",
                                  "urgency": "2",
                                  "createDate": "2026-04-15T10:30:00Z",
                                  "modifiedDate": "2026-04-15T11:15:00Z",
                                  "customer": {
                                    "loginId": "usuario.justicia",
                                    "fullName": "Usuario Justicia"
                                  }
                                }
                                """),
                        route("GET", "/api/v2/worknote/problem/PBI1000001", 200, """
                                [
                                  {
                                    "id": "WNP1001",
                                    "type": "General Information",
                                    "activityType": "Create",
                                    "note": "Problema registrado correctamente",
                                    "createDate": "2026-04-15T10:31:00Z",
                                    "submitter": "mock-user"
                                  }
                                ]
                                """),
                        route("POST", "/api/v2/problem/search", 200, """
                                [
                                  {
                                    "id": "PBI1000001",
                                    "summary": "Problema correcto en mock",
                                    "status": "Assigned",
                                    "priority": "2",
                                    "modifiedDate": "2026-04-15T11:15:00Z",
                                    "customer": {
                                      "loginId": "usuario.justicia",
                                      "fullName": "Usuario Justicia"
                                    }
                                  }
                                ]
                                """),
                        route("POST", "/api/v2/ticket/search", 200, """
                                [
                                  {
                                    "id": "INC1000001",
                                    "summary": "Alta correcta en mock",
                                    "status": "Assigned",
                                    "priority": "2",
                                    "modifiedDate": "2026-04-14T11:00:00Z"
                                  },
                                  {
                                    "id": "CRQ1000001",
                                    "summary": "Cambio correcto en mock",
                                    "status": "Draft",
                                    "priority": "2",
                                    "modifiedDate": "2026-04-15T11:00:00Z"
                                  },
                                  {
                                    "id": "PBI1000001",
                                    "summary": "Problema correcto en mock",
                                    "status": "Assigned",
                                    "priority": "2",
                                    "modifiedDate": "2026-04-15T11:15:00Z"
                                  }
                                ]
                                """)
                )));

        scenarios.put("ticket-open", new ScenarioDefinition(
                "Ticket existente en estado abierto o asignado para incident, change y problem.",
                List.of(
                        route("GET", "/api/v2/incident/INC2000001", 200, """
                                {
                                  "id": "INC2000001",
                                  "summary": "Ticket abierto",
                                  "description": "Pendiente de tratamiento",
                                  "status": "Assigned",
                                  "statusReason": "Initial Assignment",
                                  "modifiedDate": "2026-04-14T09:00:00Z"
                                }
                                """),
                        route("GET", "/api/v2/worknote/incident/INC2000001", 200, """
                                [
                                  {
                                    "id": "WN2001",
                                    "type": "General Information",
                                    "activityType": "Create",
                                    "note": "Ticket creado y pendiente",
                                    "createDate": "2026-04-14T09:00:00Z",
                                    "submitter": "mock-user"
                                  }
                                ]
                                """),
                        route("GET", "/api/v2/change/CRQ2000001", 200, """
                                {
                                  "id": "CRQ2000001",
                                  "summary": "Cambio abierto",
                                  "description": "Cambio pendiente de aprobacion",
                                  "status": "Draft",
                                  "statusReason": "Request Created",
                                  "modifiedDate": "2026-04-15T09:15:00Z"
                                }
                                """),
                        route("GET", "/api/v2/worknote/change/CRQ2000001", 200, """
                                [
                                  {
                                    "id": "WNC2001",
                                    "type": "General Information",
                                    "activityType": "Create",
                                    "note": "Cambio creado y pendiente",
                                    "createDate": "2026-04-15T09:15:00Z",
                                    "submitter": "mock-user"
                                  }
                                ]
                                """),
                        route("GET", "/api/v2/problem/PBI2000001", 200, """
                                {
                                  "id": "PBI2000001",
                                  "summary": "Problema abierto",
                                  "description": "Problema pendiente de analisis",
                                  "status": "Assigned",
                                  "statusReason": "Initial Assignment",
                                  "modifiedDate": "2026-04-15T09:30:00Z"
                                }
                                """),
                        route("GET", "/api/v2/worknote/problem/PBI2000001", 200, """
                                [
                                  {
                                    "id": "WNP2001",
                                    "type": "General Information",
                                    "activityType": "Create",
                                    "note": "Problema creado y pendiente",
                                    "createDate": "2026-04-15T09:30:00Z",
                                    "submitter": "mock-user"
                                  }
                                ]
                                """)
                )));

        scenarios.put("ticket-in-progress", new ScenarioDefinition(
                "Ticket en curso con varias entradas de historico para incident, change y problem.",
                List.of(
                        route("GET", "/api/v2/incident/INC3000001", 200, """
                                {
                                  "id": "INC3000001",
                                  "summary": "Ticket en curso",
                                  "description": "Analisis en progreso",
                                  "status": "In Progress",
                                  "statusReason": "Investigation In Progress",
                                  "modifiedDate": "2026-04-14T12:00:00Z"
                                }
                                """),
                        route("GET", "/api/v2/worknote/incident/INC3000001", 200, """
                                [
                                  {
                                    "id": "WN3001",
                                    "type": "General Information",
                                    "activityType": "Create",
                                    "note": "Ticket registrado",
                                    "createDate": "2026-04-14T09:00:00Z",
                                    "submitter": "mock-user"
                                  },
                                  {
                                    "id": "WN3002",
                                    "type": "General Information",
                                    "activityType": "Update",
                                    "note": "Analizando logs de la incidencia",
                                    "createDate": "2026-04-14T11:00:00Z",
                                    "submitter": "tecnico.soporte"
                                  }
                                ]
                                """),
                        route("GET", "/api/v2/change/CRQ3000001", 200, """
                                {
                                  "id": "CRQ3000001",
                                  "summary": "Cambio en curso",
                                  "description": "Cambio en fase de implementacion",
                                  "status": "Implementation In Progress",
                                  "statusReason": "Implementation Started",
                                  "modifiedDate": "2026-04-15T12:15:00Z"
                                }
                                """),
                        route("GET", "/api/v2/worknote/change/CRQ3000001", 200, """
                                [
                                  {
                                    "id": "WNC3001",
                                    "type": "General Information",
                                    "activityType": "Create",
                                    "note": "Cambio aprobado",
                                    "createDate": "2026-04-15T10:00:00Z",
                                    "submitter": "mock-user"
                                  },
                                  {
                                    "id": "WNC3002",
                                    "type": "General Information",
                                    "activityType": "Update",
                                    "note": "Implementacion en curso",
                                    "createDate": "2026-04-15T12:15:00Z",
                                    "submitter": "tecnico.cambios"
                                  }
                                ]
                                """),
                        route("GET", "/api/v2/problem/PBI3000001", 200, """
                                {
                                  "id": "PBI3000001",
                                  "summary": "Problema en curso",
                                  "description": "Analisis de causa raiz en progreso",
                                  "status": "Under Investigation",
                                  "statusReason": "Root Cause Analysis",
                                  "modifiedDate": "2026-04-15T12:30:00Z"
                                }
                                """),
                        route("GET", "/api/v2/worknote/problem/PBI3000001", 200, """
                                [
                                  {
                                    "id": "WNP3001",
                                    "type": "General Information",
                                    "activityType": "Create",
                                    "note": "Problema abierto por recurrencia",
                                    "createDate": "2026-04-15T10:30:00Z",
                                    "submitter": "mock-user"
                                  },
                                  {
                                    "id": "WNP3002",
                                    "type": "General Information",
                                    "activityType": "Update",
                                    "note": "Analisis de causa raiz iniciado",
                                    "createDate": "2026-04-15T12:30:00Z",
                                    "submitter": "tecnico.problemas"
                                  }
                                ]
                                """)
                )));

        scenarios.put("ticket-resolved", new ScenarioDefinition(
                "Ticket resuelto con motivo de cierre para incident, change y problem.",
                List.of(
                        route("GET", "/api/v2/incident/INC4000001", 200, """
                                {
                                  "id": "INC4000001",
                                  "summary": "Ticket resuelto",
                                  "description": "Incidencia corregida",
                                  "status": "Resolved",
                                  "statusReason": "Solved Permanently",
                                  "modifiedDate": "2026-04-14T13:00:00Z"
                                }
                                """),
                        route("GET", "/api/v2/worknote/incident/INC4000001", 200, """
                                [
                                  {
                                    "id": "WN4001",
                                    "type": "General Information",
                                    "activityType": "Resolution",
                                    "note": "Se aplica correccion definitiva",
                                    "createDate": "2026-04-14T13:00:00Z",
                                    "submitter": "tecnico.soporte"
                                  }
                                ]
                                """),
                        route("GET", "/api/v2/change/CRQ4000001", 200, """
                                {
                                  "id": "CRQ4000001",
                                  "summary": "Cambio completado",
                                  "description": "Cambio implantado correctamente",
                                  "status": "Completed",
                                  "statusReason": "Successful",
                                  "modifiedDate": "2026-04-15T13:15:00Z"
                                }
                                """),
                        route("GET", "/api/v2/worknote/change/CRQ4000001", 200, """
                                [
                                  {
                                    "id": "WNC4001",
                                    "type": "General Information",
                                    "activityType": "Resolution",
                                    "note": "Cambio completado correctamente",
                                    "createDate": "2026-04-15T13:15:00Z",
                                    "submitter": "tecnico.cambios"
                                  }
                                ]
                                """),
                        route("GET", "/api/v2/problem/PBI4000001", 200, """
                                {
                                  "id": "PBI4000001",
                                  "summary": "Problema resuelto",
                                  "description": "Causa raiz eliminada",
                                  "status": "Closed",
                                  "statusReason": "Root Cause Removed",
                                  "modifiedDate": "2026-04-15T13:30:00Z"
                                }
                                """),
                        route("GET", "/api/v2/worknote/problem/PBI4000001", 200, """
                                [
                                  {
                                    "id": "WNP4001",
                                    "type": "General Information",
                                    "activityType": "Resolution",
                                    "note": "Problema resuelto y cerrado",
                                    "createDate": "2026-04-15T13:30:00Z",
                                    "submitter": "tecnico.problemas"
                                  }
                                ]
                                """)
                )));

        scenarios.put("search-empty", new ScenarioDefinition(
                "Busqueda sin tickets para el usuario consultado.",
                List.of(
                        route("POST", "/api/v2/incident/search", 200, "[]"),
                        route("POST", "/api/v2/change/search", 200, "[]"),
                        route("POST", "/api/v2/problem/search", 200, "[]"),
                        route("POST", "/api/v2/ticket/search", 200, "[]")
                )));

        scenarios.put("history-empty", new ScenarioDefinition(
                "Detalle correcto pero sin historico visible para incident, change y problem.",
                List.of(
                        route("GET", "/api/v2/incident/INC5000001", 200, """
                                {
                                  "id": "INC5000001",
                                  "summary": "Sin historico",
                                  "description": "Ticket sin worknotes",
                                  "status": "Assigned",
                                  "modifiedDate": "2026-04-14T14:00:00Z"
                                }
                                """),
                        route("GET", "/api/v2/worknote/incident/INC5000001", 200, "[]"),
                        route("GET", "/api/v2/change/CRQ5000001", 200, """
                                {
                                  "id": "CRQ5000001",
                                  "summary": "Cambio sin historico",
                                  "description": "Cambio sin worknotes",
                                  "status": "Draft",
                                  "modifiedDate": "2026-04-15T14:10:00Z"
                                }
                                """),
                        route("GET", "/api/v2/worknote/change/CRQ5000001", 200, "[]"),
                        route("GET", "/api/v2/problem/PBI5000001", 200, """
                                {
                                  "id": "PBI5000001",
                                  "summary": "Problema sin historico",
                                  "description": "Problema sin worknotes",
                                  "status": "Assigned",
                                  "modifiedDate": "2026-04-15T14:20:00Z"
                                }
                                """),
                        route("GET", "/api/v2/worknote/problem/PBI5000001", 200, "[]")
                )));

        scenarios.put("technical-error-500", new ScenarioDefinition(
                "Error tecnico del backend de Helix.",
                List.of(
                        route("POST", "/api/v2/incident", 500, """
                                {
                                  "error": "internal_server_error",
                                  "message": "Fallo interno simulado en BMC Helix"
                                }
                                """),
                        route("GET", "/api/v2/incident/INC9999999", 500, """
                                {
                                  "error": "internal_server_error",
                                  "message": "No se ha podido recuperar el ticket"
                                }
                                """),
                        route("POST", "/api/v2/incident/search", 500, """
                                {
                                  "error": "internal_server_error",
                                  "message": "Error en busqueda de tickets"
                                }
                                """),
                        route("POST", "/api/v2/change", 500, """
                                {
                                  "error": "internal_server_error",
                                  "message": "Fallo interno simulado en BMC Helix para change"
                                }
                                """),
                        route("GET", "/api/v2/change/CRQ9999999", 500, """
                                {
                                  "error": "internal_server_error",
                                  "message": "No se ha podido recuperar el cambio"
                                }
                                """),
                        route("POST", "/api/v2/change/search", 500, """
                                {
                                  "error": "internal_server_error",
                                  "message": "Error en busqueda de cambios"
                                }
                                """),
                        route("POST", "/api/v2/problem", 500, """
                                {
                                  "error": "internal_server_error",
                                  "message": "Fallo interno simulado en BMC Helix para problem"
                                }
                                """),
                        route("GET", "/api/v2/problem/PBI9999999", 500, """
                                {
                                  "error": "internal_server_error",
                                  "message": "No se ha podido recuperar el problema"
                                }
                                """),
                        route("POST", "/api/v2/problem/search", 500, """
                                {
                                  "error": "internal_server_error",
                                  "message": "Error en busqueda de problemas"
                                }
                                """)
                )));

        scenarios.put("not-found-404", new ScenarioDefinition(
                "Ticket no encontrado en Helix para incident, change y problem.",
                List.of(
                        route("GET", "/api/v2/incident/INC404", 404, """
                                {
                                  "error": "ticket_not_found",
                                  "message": "No existe el ticket solicitado"
                                }
                                """),
                        route("GET", "/api/v2/change/CRQ404", 404, """
                                {
                                  "error": "ticket_not_found",
                                  "message": "No existe el cambio solicitado"
                                }
                                """),
                        route("GET", "/api/v2/problem/PBI404", 404, """
                                {
                                  "error": "ticket_not_found",
                                  "message": "No existe el problema solicitado"
                                }
                                """)
                )));
    }

    private MockRouteConfigRequest route(String method, String path, int status, String jsonBody) {
        return new MockRouteConfigRequest(
                method,
                path,
                status,
                MediaType.APPLICATION_JSON_VALUE,
                Map.of(),
                json(jsonBody)
        );
    }

    private JsonNode json(String body) {
        try {
            return objectMapper.readTree(body);
        } catch (Exception e) {
            throw new IllegalStateException("No se ha podido cargar un escenario mock", e);
        }
    }

    private record ScenarioDefinition(String description, List<MockRouteConfigRequest> routes) {
    }
}
