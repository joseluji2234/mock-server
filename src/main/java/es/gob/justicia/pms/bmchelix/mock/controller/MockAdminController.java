package es.gob.justicia.pms.bmchelix.mock.controller;

import es.gob.justicia.pms.bmchelix.mock.model.MockRouteConfigRequest;
import es.gob.justicia.pms.bmchelix.mock.model.MockRouteView;
import es.gob.justicia.pms.bmchelix.mock.model.MockScenarioView;
import es.gob.justicia.pms.bmchelix.mock.service.MockResponseRegistry;
import es.gob.justicia.pms.bmchelix.mock.service.MockScenarioService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/__admin/mocks")
public class MockAdminController {
    private final MockResponseRegistry registry;
    private final MockScenarioService scenarioService;

    public MockAdminController(MockResponseRegistry registry, MockScenarioService scenarioService) {
        this.registry = registry;
        this.scenarioService = scenarioService;
    }

    @GetMapping
    public List<MockRouteView> list() {
        return registry.list();
    }

    @PostMapping
    public MockRouteView save(@Valid @RequestBody MockRouteConfigRequest request) {
        return registry.save(request);
    }

    @DeleteMapping
    public ResponseEntity<Map<String, Object>> delete(
            @RequestParam String method,
            @RequestParam String path) {
        boolean removed = registry.delete(method, path);
        return ResponseEntity.ok(Map.of("deleted", removed, "method", method, "path", path));
    }

    @PostMapping("/reset")
    public Map<String, Object> reset() {
        registry.reset();
        return Map.of("reset", true);
    }

    @GetMapping("/scenarios")
    public List<MockScenarioView> scenarios() {
        return scenarioService.list();
    }

    @PostMapping("/scenarios/activate")
    public ResponseEntity<Map<String, Object>> activateScenario(@RequestParam String code) {
        boolean activated = scenarioService.apply(code);
        if (!activated) {
            return ResponseEntity.status(404).body(Map.of(
                    "activated", false,
                    "code", code,
                    "message", "Escenario no encontrado"));
        }
        return ResponseEntity.ok(Map.of(
                "activated", true,
                "code", code));
    }
}
