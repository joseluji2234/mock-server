package es.gob.justicia.pms.bmchelix.mock.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.JsonNodeFactory;
import es.gob.justicia.pms.bmchelix.mock.model.ConfiguredMockResponse;
import es.gob.justicia.pms.bmchelix.mock.model.MockRouteConfigRequest;
import es.gob.justicia.pms.bmchelix.mock.model.MockRouteKey;
import es.gob.justicia.pms.bmchelix.mock.model.MockRouteView;
import jakarta.annotation.PostConstruct;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class MockResponseRegistry {
    private final Map<MockRouteKey, ConfiguredMockResponse> routes = new ConcurrentHashMap<>();
    private final ObjectMapper objectMapper;

    public MockResponseRegistry(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    @PostConstruct
    void loadDefaults() {
        save(new MockRouteConfigRequest(
                "POST",
                "/api/rx/authentication/loginrequest",
                200,
                MediaType.APPLICATION_JSON_VALUE,
                Map.of("Set-Cookie", "JSESSIONID=mock-session; Path=/; HttpOnly"),
                textNode("mock-login-ok")
        ));

        save(new MockRouteConfigRequest("GET", "/api/metadata/incident", 200, MediaType.APPLICATION_JSON_VALUE, Map.of(), object("""
                {
                  "fields": [],
                  "statusMappings": [],
                  "requiredFields": [
                    {"field":"summary"},
                    {"field":"description"}
                  ],
                  "workNote": []
                }
                """)));

        save(new MockRouteConfigRequest("GET", "/api/metadata/change", 200, MediaType.APPLICATION_JSON_VALUE, Map.of(), object("""
                {
                  "fields": [],
                  "statusMappings": [],
                  "requiredFields": [
                    {"field":"summary"},
                    {"field":"description"}
                  ],
                  "workNote": []
                }
                """)));

        save(new MockRouteConfigRequest("GET", "/api/metadata/problem", 200, MediaType.APPLICATION_JSON_VALUE, Map.of(), object("""
                {
                  "fields": [],
                  "statusMappings": [],
                  "requiredFields": [
                    {"field":"summary"},
                    {"field":"description"}
                  ],
                  "workNote": []
                }
                """)));

        save(new MockRouteConfigRequest("GET", "/api/metadata/{type}", 200, MediaType.APPLICATION_JSON_VALUE, Map.of(), object("""
                {
                  "fields": {},
                  "statusMappings": [],
                  "requiredFields": [],
                  "workNote": {
                    "types": [
                      {
                        "id": 1000,
                        "value": "General Information"
                      }
                    ]
                  }
                }
                """)));

        save(new MockRouteConfigRequest("GET", "/api/attachment/download/{dataSource}/{attachmentFieldId}/{dataSourceId}", 200, MediaType.APPLICATION_OCTET_STREAM_VALUE, Map.of(
                "Content-Disposition", "attachment; filename=\"mock-attachment.txt\""
        ), textNode("Contenido simulado de adjunto BMC Helix")));

        save(new MockRouteConfigRequest("GET", "/api/v2/api/schemaReport", 200, MediaType.APPLICATION_JSON_VALUE, Map.of(), object("""
                {
                  "docname": "Rest API Operations for ITSM Tickets",
                  "version": "v2.0",
                  "valid": true,
                  "resources": [
                    "incident",
                    "change",
                    "problem",
                    "worknote",
                    "person",
                    "foundation",
                    "attachment"
                  ]
                }
                """)));

        save(new MockRouteConfigRequest("GET", "/api/v2/api/validate", 200, MediaType.APPLICATION_JSON_VALUE, Map.of(), object("""
                {
                  "valid": true,
                  "message": "API document validation completed successfully"
                }
                """)));

        save(new MockRouteConfigRequest("POST", "/api/v2/incident", 201, MediaType.APPLICATION_JSON_VALUE, Map.of(), object("""
                {
                  "id": "INC000000000001",
                  "summary": "Incidencia mock",
                  "status": "Assigned"
                }
                """)));

        save(new MockRouteConfigRequest("POST", "/api/v2/change", 201, MediaType.APPLICATION_JSON_VALUE, Map.of(), object("""
                {
                  "id": "CRQ000000000001",
                  "summary": "Cambio mock",
                  "status": "Draft"
                }
                """)));

        save(new MockRouteConfigRequest("POST", "/api/v2/problem", 201, MediaType.APPLICATION_JSON_VALUE, Map.of(), object("""
                {
                  "id": "PBI000000000001",
                  "summary": "Problema mock",
                  "status": "Assigned"
                }
                """)));

        save(new MockRouteConfigRequest("GET", "/api/v2/incident/INC000000000001", 200, MediaType.APPLICATION_JSON_VALUE, Map.of(), object("""
                {
                  "id": "INC000000000001",
                  "summary": "Incidencia mock",
                  "description": "Detalle simulado",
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
                """)));

        save(new MockRouteConfigRequest("GET", "/api/v2/incident/{id}", 200, MediaType.APPLICATION_JSON_VALUE, Map.of(), object("""
                {
                  "id": "INC-TEMPLATE",
                  "summary": "Incidencia mock generica",
                  "description": "Detalle simulado por plantilla",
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
                """)));

        save(new MockRouteConfigRequest("GET", "/api/v2/change/CRQ000000000001", 200, MediaType.APPLICATION_JSON_VALUE, Map.of(), object("""
                {
                  "id": "CRQ000000000001",
                  "summary": "Cambio mock",
                  "description": "Detalle simulado de cambio",
                  "status": "Draft",
                  "statusReason": "Request Created",
                  "priority": "2",
                  "impact": "2",
                  "urgency": "2",
                  "createDate": "2026-04-15T09:15:30Z",
                  "modifiedDate": "2026-04-15T10:00:00Z",
                  "customer": {
                    "loginId": "usuario.justicia",
                    "fullName": "Usuario Justicia"
                  }
                }
                """)));

        save(new MockRouteConfigRequest("GET", "/api/v2/change/{id}", 200, MediaType.APPLICATION_JSON_VALUE, Map.of(), object("""
                {
                  "id": "CRQ-TEMPLATE",
                  "summary": "Cambio mock generico",
                  "description": "Detalle simulado de cambio por plantilla",
                  "status": "Draft",
                  "statusReason": "Request Created",
                  "priority": "2",
                  "impact": "2",
                  "urgency": "2",
                  "createDate": "2026-04-15T09:15:30Z",
                  "modifiedDate": "2026-04-15T10:00:00Z",
                  "customer": {
                    "loginId": "usuario.justicia",
                    "fullName": "Usuario Justicia"
                  }
                }
                """)));

        save(new MockRouteConfigRequest("GET", "/api/v2/problem/PBI000000000001", 200, MediaType.APPLICATION_JSON_VALUE, Map.of(), object("""
                {
                  "id": "PBI000000000001",
                  "summary": "Problema mock",
                  "description": "Detalle simulado de problema",
                  "status": "Assigned",
                  "statusReason": "Initial Assignment",
                  "priority": "2",
                  "impact": "2",
                  "urgency": "2",
                  "createDate": "2026-04-15T09:30:00Z",
                  "modifiedDate": "2026-04-15T10:30:00Z",
                  "customer": {
                    "loginId": "usuario.justicia",
                    "fullName": "Usuario Justicia"
                  }
                }
                """)));

        save(new MockRouteConfigRequest("GET", "/api/v2/problem/{id}", 200, MediaType.APPLICATION_JSON_VALUE, Map.of(), object("""
                {
                  "id": "PBI-TEMPLATE",
                  "summary": "Problema mock generico",
                  "description": "Detalle simulado de problema por plantilla",
                  "status": "Assigned",
                  "statusReason": "Initial Assignment",
                  "priority": "2",
                  "impact": "2",
                  "urgency": "2",
                  "createDate": "2026-04-15T09:30:00Z",
                  "modifiedDate": "2026-04-15T10:30:00Z",
                  "customer": {
                    "loginId": "usuario.justicia",
                    "fullName": "Usuario Justicia"
                  }
                }
                """)));

        save(new MockRouteConfigRequest("PATCH", "/api/v2/incident/{id}", 200, MediaType.APPLICATION_JSON_VALUE, Map.of(), object("""
                {
                  "id": "INC-TEMPLATE",
                  "summary": "Incidencia mock actualizada",
                  "status": "In Progress",
                  "statusReason": "Investigation In Progress"
                }
                """)));

        save(new MockRouteConfigRequest("PATCH", "/api/v2/change/{id}", 200, MediaType.APPLICATION_JSON_VALUE, Map.of(), object("""
                {
                  "id": "CRQ-TEMPLATE",
                  "summary": "Cambio mock actualizado",
                  "status": "Implementation In Progress",
                  "statusReason": "Implementation Started"
                }
                """)));

        save(new MockRouteConfigRequest("PATCH", "/api/v2/problem/{id}", 200, MediaType.APPLICATION_JSON_VALUE, Map.of(), object("""
                {
                  "id": "PBI-TEMPLATE",
                  "summary": "Problema mock actualizado",
                  "status": "Under Investigation",
                  "statusReason": "Root Cause Analysis"
                }
                """)));

        save(new MockRouteConfigRequest("POST", "/api/v2/incident/search", 200, MediaType.APPLICATION_JSON_VALUE, Map.of(), array("""
                [
                  {
                    "id": "INC000000000001",
                    "summary": "Incidencia mock",
                    "status": "Assigned",
                    "priority": "2",
                    "modifiedDate": "2026-04-14T11:00:00Z",
                    "customer": {
                      "loginId": "usuario.justicia",
                      "fullName": "Usuario Justicia"
                    }
                  }
                ]
                """)));

        save(new MockRouteConfigRequest("POST", "/api/v2/change/search", 200, MediaType.APPLICATION_JSON_VALUE, Map.of(), array("""
                [
                  {
                    "id": "CRQ000000000001",
                    "summary": "Cambio mock",
                    "status": "Draft",
                    "priority": "2",
                    "modifiedDate": "2026-04-15T10:00:00Z",
                    "customer": {
                      "loginId": "usuario.justicia",
                      "fullName": "Usuario Justicia"
                    }
                  }
                ]
                """)));

        save(new MockRouteConfigRequest("POST", "/api/v2/problem/search", 200, MediaType.APPLICATION_JSON_VALUE, Map.of(), array("""
                [
                  {
                    "id": "PBI000000000001",
                    "summary": "Problema mock",
                    "status": "Assigned",
                    "priority": "2",
                    "modifiedDate": "2026-04-15T10:30:00Z",
                    "customer": {
                      "loginId": "usuario.justicia",
                      "fullName": "Usuario Justicia"
                    }
                  }
                ]
                """)));

        save(new MockRouteConfigRequest("POST", "/api/v2/foundation/supportGroups", 200, MediaType.APPLICATION_JSON_VALUE, Map.of(), array("""
                [
                  {
                    "id": "SGP000000000001",
                    "name": "Soporte Justicia",
                    "company": "Ministerio de Justicia",
                    "organization": "PMS",
                    "defaultGroup": true,
                    "available": true,
                    "functionalRole": "Infrastructure Change Coordinator"
                  }
                ]
                """)));

        save(new MockRouteConfigRequest("GET", "/api/v2/incident/{id}/recommended/{ticketType}", 200, MediaType.APPLICATION_JSON_VALUE, Map.of(), array("""
                [
                  {
                    "id": "KA000000000001",
                    "type": "knowledge",
                    "summary": "Articulo recomendado mock",
                    "status": "Published",
                    "relevance": 95
                  },
                  {
                    "id": "INC000000000001",
                    "type": "incident",
                    "summary": "Incidencia relacionada mock",
                    "status": "Assigned",
                    "relevance": 88
                  }
                ]
                """)));

        save(new MockRouteConfigRequest("GET", "/api/v2/problem/{id}/recommended/{ticketType}", 200, MediaType.APPLICATION_JSON_VALUE, Map.of(), array("""
                [
                  {
                    "id": "KA000000000002",
                    "type": "knowledge",
                    "summary": "Articulo recomendado para problema mock",
                    "status": "Published",
                    "relevance": 92
                  },
                  {
                    "id": "PBI000000000001",
                    "type": "problem",
                    "summary": "Problema relacionado mock",
                    "status": "Assigned",
                    "relevance": 84
                  }
                ]
                """)));

        save(new MockRouteConfigRequest("GET", "/api/v2/person/permission", 200, MediaType.APPLICATION_JSON_VALUE, Map.of(), object("""
                {
                  "loginId": "usuario.justicia",
                  "firstName": "Usuario",
                  "lastName": "Justicia",
                  "fullName": "Usuario Justicia",
                  "company": "Ministerio de Justicia",
                  "permission": [
                    "Incident Master",
                    "Problem User",
                    "Change User"
                  ],
                  "assigneeSupportGroups": [
                    {
                      "id": "SGP000000000001",
                      "name": "Soporte Justicia",
                      "company": "Ministerio de Justicia",
                      "organization": "PMS",
                      "defaultGroup": true,
                      "available": true,
                      "functionalRole": "Support"
                    }
                  ]
                }
                """)));

        save(new MockRouteConfigRequest("GET", "/api/v2/person/{id}", 200, MediaType.APPLICATION_JSON_VALUE, Map.of(), object("""
                {
                  "loginId": "usuario.justicia",
                  "firstName": "Usuario",
                  "lastName": "Justicia",
                  "fullName": "Usuario Justicia",
                  "company": "Ministerio de Justicia",
                  "permission": [
                    "Incident Master",
                    "Problem User",
                    "Change User"
                  ],
                  "assigneeSupportGroups": [
                    {
                      "id": "SGP000000000001",
                      "name": "Soporte Justicia",
                      "company": "Ministerio de Justicia",
                      "organization": "PMS",
                      "defaultGroup": true,
                      "available": true,
                      "functionalRole": "Support"
                    }
                  ]
                }
                """)));

        save(new MockRouteConfigRequest("GET", "/api/v2/worknote/incident/INC000000000001", 200, MediaType.APPLICATION_JSON_VALUE, Map.of(), array("""
                [
                  {
                    "id": "WN0001",
                    "type": "General Information",
                    "activityType": "Update",
                    "note": "Ticket recibido en el sistema mock",
                    "createDate": "2026-04-14T10:20:00Z",
                    "submitter": "mock-user"
                  }
                ]
                """)));

        save(new MockRouteConfigRequest("GET", "/api/v2/worknote/change/CRQ000000000001", 200, MediaType.APPLICATION_JSON_VALUE, Map.of(), array("""
                [
                  {
                    "id": "WN10001",
                    "type": "General Information",
                    "activityType": "Update",
                    "note": "Cambio registrado en el sistema mock",
                    "createDate": "2026-04-15T09:20:00Z",
                    "submitter": "mock-user"
                  }
                ]
                """)));

        save(new MockRouteConfigRequest("GET", "/api/v2/worknote/problem/PBI000000000001", 200, MediaType.APPLICATION_JSON_VALUE, Map.of(), array("""
                [
                  {
                    "id": "WN20001",
                    "type": "General Information",
                    "activityType": "Update",
                    "note": "Problema registrado en el sistema mock",
                    "createDate": "2026-04-15T09:35:00Z",
                    "submitter": "mock-user"
                  }
                ]
                """)));

        save(new MockRouteConfigRequest("GET", "/api/v2/worknote/{type}/{id}", 200, MediaType.APPLICATION_JSON_VALUE, Map.of(), array("""
                [
                  {
                    "id": "WN-TEMPLATE",
                    "type": "General Information",
                    "activityType": "Update",
                    "note": "Nota de trabajo generica del sistema mock",
                    "createDate": "2026-04-15T09:35:00Z",
                    "submitter": "mock-user",
                    "viewAccess": true,
                    "attachmentCount": 0,
                    "attachments": []
                  }
                ]
                """)));

        save(new MockRouteConfigRequest("POST", "/api/v2/worknote/{type}/{id}", 201, MediaType.APPLICATION_JSON_VALUE, Map.of(), object("""
                {
                  "id": "WN-CREATED",
                  "type": "General Information",
                  "activityType": "Update",
                  "note": "Nota de trabajo creada en el sistema mock",
                  "createDate": "2026-04-15T09:40:00Z",
                  "submitter": "mock-user",
                  "viewAccess": true,
                  "attachmentCount": 0,
                  "attachments": []
                }
                """)));

        save(new MockRouteConfigRequest("POST", "/api/v2/ticket/search", 200, MediaType.APPLICATION_JSON_VALUE, Map.of(), array("""
                [
                  {
                    "id": "INC000000000001",
                    "summary": "Incidencia mock",
                    "status": "Assigned",
                    "priority": "2",
                    "modifiedDate": "2026-04-14T11:00:00Z"
                  },
                  {
                    "id": "CRQ000000000001",
                    "summary": "Cambio mock",
                    "status": "Draft",
                    "priority": "2",
                    "modifiedDate": "2026-04-15T10:00:00Z"
                  },
                  {
                    "id": "PBI000000000001",
                    "summary": "Problema mock",
                    "status": "Assigned",
                    "priority": "2",
                    "modifiedDate": "2026-04-15T10:30:00Z"
                  }
                ]
                """)));
    }

    public ConfiguredMockResponse resolve(String method, String path) {
        MockRouteKey exactKey = new MockRouteKey(method, path);
        ConfiguredMockResponse exact = routes.get(exactKey);
        if (exact != null) {
            return exact;
        }

        return routes.entrySet().stream()
                .filter(entry -> entry.getKey().method().equals(exactKey.method()))
                .filter(entry -> isTemplate(entry.getKey().path()))
                .filter(entry -> matchesTemplate(entry.getKey().path(), exactKey.path()))
                .sorted((left, right) -> Integer.compare(
                        templateSpecificity(right.getKey().path()),
                        templateSpecificity(left.getKey().path())))
                .map(Map.Entry::getValue)
                .findFirst()
                .orElse(null);
    }

    public MockRouteView save(MockRouteConfigRequest request) {
        MockRouteKey key = new MockRouteKey(request.method(), request.path());
        ConfiguredMockResponse response = new ConfiguredMockResponse(
                request.status(),
                request.contentType() == null || request.contentType().isBlank()
                        ? MediaType.APPLICATION_JSON_VALUE
                        : request.contentType(),
                request.headers() == null ? Map.of() : request.headers(),
                request.body()
        );
        routes.put(key, response);
        return toView(key, response);
    }

    public List<MockRouteView> list() {
        return routes.entrySet().stream()
                .map(entry -> toView(entry.getKey(), entry.getValue()))
                .sorted((left, right) -> (left.method() + left.path()).compareTo(right.method() + right.path()))
                .toList();
    }

    public boolean delete(String method, String path) {
        return routes.remove(new MockRouteKey(method, path)) != null;
    }

    public void reset() {
        routes.clear();
        loadDefaults();
    }

    private MockRouteView toView(MockRouteKey key, ConfiguredMockResponse response) {
        return new MockRouteView(
                key.method(),
                key.path(),
                response.status(),
                response.contentType(),
                response.headers(),
                response.body()
        );
    }

    private JsonNode object(String json) {
        return readTree(json);
    }

    private JsonNode array(String json) {
        return readTree(json);
    }

    private JsonNode textNode(String value) {
        return JsonNodeFactory.instance.textNode(value);
    }

    private JsonNode readTree(String json) {
        try {
            return objectMapper.readTree(json);
        } catch (Exception e) {
            throw new IllegalStateException("No se pudo cargar la configuracion inicial del mock", e);
        }
    }

    private boolean isTemplate(String path) {
        return path.contains("{") && path.contains("}");
    }

    private boolean matchesTemplate(String template, String path) {
        String[] templateSegments = template.split("/", -1);
        String[] pathSegments = path.split("/", -1);
        if (templateSegments.length != pathSegments.length) {
            return false;
        }
        for (int i = 0; i < templateSegments.length; i++) {
            String templateSegment = templateSegments[i];
            if (templateSegment.startsWith("{") && templateSegment.endsWith("}")) {
                continue;
            }
            if (!templateSegment.equals(pathSegments[i])) {
                return false;
            }
        }
        return true;
    }

    private int templateSpecificity(String path) {
        return path.replaceAll("\\{[^/]+}", "").length();
    }
}
