package es.gob.justicia.pms.bmchelix.mock.service;

import es.gob.justicia.pms.bmchelix.mock.config.MockProperties;
import es.gob.justicia.pms.bmchelix.mock.model.ConfiguredMockResponse;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;

@Service
public class MockResponseExecutor {
    private final MockResponseRegistry registry;
    private final MockProperties properties;

    public MockResponseExecutor(MockResponseRegistry registry, MockProperties properties) {
        this.registry = registry;
        this.properties = properties;
    }

    public ResponseEntity<?> execute(HttpServletRequest request) {
        maybeSleep();
        ConfiguredMockResponse configured = registry.resolve(request.getMethod(), request.getRequestURI());
        if (configured == null) {
            return ResponseEntity.status(404)
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(java.util.Map.of(
                            "error", "mock_not_configured",
                            "method", request.getMethod(),
                            "path", request.getRequestURI(),
                            "message", "No hay respuesta mock configurada para la ruta solicitada"));
        }

        HttpHeaders headers = new HttpHeaders();
        configured.headers().forEach(headers::add);
        headers.set(HttpHeaders.CONTENT_TYPE, configured.contentType());

        Object body = configured.body();
        if (MediaType.APPLICATION_OCTET_STREAM_VALUE.equals(configured.contentType()) && configured.body().isTextual()) {
            body = configured.body().asText().getBytes(StandardCharsets.UTF_8);
        }

        return new ResponseEntity<>(body, headers, HttpStatusCode.valueOf(configured.status()));
    }

    private void maybeSleep() {
        if (properties.simulateLatencyMs() <= 0) {
            return;
        }
        try {
            Thread.sleep(properties.simulateLatencyMs());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
