package es.gob.justicia.pms.bmchelix.mock.model;

import com.fasterxml.jackson.databind.JsonNode;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.Map;

public record MockRouteConfigRequest(
        @NotBlank String method,
        @NotBlank String path,
        @Min(100) @Max(599) int status,
        String contentType,
        Map<String, String> headers,
        @NotNull JsonNode body) {
}
