package es.gob.justicia.pms.bmchelix.mock.model;

import com.fasterxml.jackson.databind.JsonNode;

import java.util.Map;

public record MockRouteView(
        String method,
        String path,
        int status,
        String contentType,
        Map<String, String> headers,
        JsonNode body) {
}
