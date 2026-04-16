package es.gob.justicia.pms.bmchelix.mock.controller;

import es.gob.justicia.pms.bmchelix.mock.service.MockResponseExecutor;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class BmcHelixMockController {
    private final MockResponseExecutor executor;

    public BmcHelixMockController(MockResponseExecutor executor) {
        this.executor = executor;
    }

    @PostMapping("/rx/authentication/loginrequest")
    public ResponseEntity<?> login(HttpServletRequest request) {
        return executor.execute(request);
    }

    @GetMapping("/metadata/incident")
    public ResponseEntity<?> incidentMetadata(HttpServletRequest request) {
        return executor.execute(request);
    }

    @GetMapping("/metadata/change")
    public ResponseEntity<?> changeMetadata(HttpServletRequest request) {
        return executor.execute(request);
    }

    @GetMapping("/metadata/problem")
    public ResponseEntity<?> problemMetadata(HttpServletRequest request) {
        return executor.execute(request);
    }

    @GetMapping("/metadata/{type}")
    public ResponseEntity<?> metadata(HttpServletRequest request) {
        return executor.execute(request);
    }

    @GetMapping("/attachment/download/{dataSource}/{attachmentFieldId}/{dataSourceId}")
    public ResponseEntity<?> downloadAttachment(HttpServletRequest request) {
        return executor.execute(request);
    }

    @GetMapping("/v2/api/schemaReport")
    public ResponseEntity<?> schemaReport(HttpServletRequest request) {
        return executor.execute(request);
    }

    @GetMapping("/v2/api/validate")
    public ResponseEntity<?> validateApi(HttpServletRequest request) {
        return executor.execute(request);
    }

    @PostMapping("/v2/incident")
    public ResponseEntity<?> createIncident(HttpServletRequest request) {
        return executor.execute(request);
    }

    @PostMapping("/v2/change")
    public ResponseEntity<?> createChange(HttpServletRequest request) {
        return executor.execute(request);
    }

    @PostMapping("/v2/problem")
    public ResponseEntity<?> createProblem(HttpServletRequest request) {
        return executor.execute(request);
    }

    @GetMapping("/v2/incident/{id}")
    public ResponseEntity<?> getIncident(HttpServletRequest request) {
        return executor.execute(request);
    }

    @GetMapping("/v2/change/{id}")
    public ResponseEntity<?> getChange(HttpServletRequest request) {
        return executor.execute(request);
    }

    @GetMapping("/v2/problem/{id}")
    public ResponseEntity<?> getProblem(HttpServletRequest request) {
        return executor.execute(request);
    }

    @PatchMapping("/v2/incident/{id}")
    public ResponseEntity<?> patchIncident(HttpServletRequest request) {
        return executor.execute(request);
    }

    @PatchMapping("/v2/change/{id}")
    public ResponseEntity<?> patchChange(HttpServletRequest request) {
        return executor.execute(request);
    }

    @PatchMapping("/v2/problem/{id}")
    public ResponseEntity<?> patchProblem(HttpServletRequest request) {
        return executor.execute(request);
    }

    @PostMapping("/v2/incident/search")
    public ResponseEntity<?> searchIncident(HttpServletRequest request) {
        return executor.execute(request);
    }

    @PostMapping("/v2/change/search")
    public ResponseEntity<?> searchChange(HttpServletRequest request) {
        return executor.execute(request);
    }

    @PostMapping("/v2/problem/search")
    public ResponseEntity<?> searchProblem(HttpServletRequest request) {
        return executor.execute(request);
    }

    @PostMapping("/v2/ticket/search")
    public ResponseEntity<?> searchAnyTicket(HttpServletRequest request) {
        return executor.execute(request);
    }

    @PostMapping("/v2/foundation/supportGroups")
    public ResponseEntity<?> supportGroups(HttpServletRequest request) {
        return executor.execute(request);
    }

    @GetMapping("/v2/incident/{id}/recommended/{ticketType}")
    public ResponseEntity<?> recommendedForIncident(HttpServletRequest request) {
        return executor.execute(request);
    }

    @GetMapping("/v2/problem/{id}/recommended/{ticketType}")
    public ResponseEntity<?> recommendedForProblem(HttpServletRequest request) {
        return executor.execute(request);
    }

    @GetMapping("/v2/person/permission")
    public ResponseEntity<?> personPermission(HttpServletRequest request) {
        return executor.execute(request);
    }

    @GetMapping("/v2/person/{id}")
    public ResponseEntity<?> person(HttpServletRequest request) {
        return executor.execute(request);
    }

    @GetMapping("/v2/worknote/incident/{id}")
    public ResponseEntity<?> incidentHistory(HttpServletRequest request) {
        return executor.execute(request);
    }

    @GetMapping("/v2/worknote/change/{id}")
    public ResponseEntity<?> changeHistory(HttpServletRequest request) {
        return executor.execute(request);
    }

    @GetMapping("/v2/worknote/problem/{id}")
    public ResponseEntity<?> problemHistory(HttpServletRequest request) {
        return executor.execute(request);
    }

    @GetMapping("/v2/worknote/{type}/{id}")
    public ResponseEntity<?> worknoteHistory(HttpServletRequest request) {
        return executor.execute(request);
    }

    @PostMapping("/v2/worknote/{type}/{id}")
    public ResponseEntity<?> createWorknote(HttpServletRequest request) {
        return executor.execute(request);
    }
}
