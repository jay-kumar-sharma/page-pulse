package page_pulse.backend.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import page_pulse.backend.dto.AuditRequest;
import page_pulse.backend.dto.AuditResponse;
import page_pulse.backend.service.AuditService;

@RestController
@RequestMapping("/api/v1")
@CrossOrigin(origins = "http://localhost:5174")
@RequiredArgsConstructor
public class AuditController {

    private final AuditService auditService;

    @PostMapping("/audit")
    public ResponseEntity<AuditResponse> audit(
            @Valid @RequestBody AuditRequest request) {

        return ResponseEntity.ok(auditService.audit(request));

    }

}