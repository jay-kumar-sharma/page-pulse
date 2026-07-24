package page_pulse.backend.service;

import page_pulse.backend.dto.AuditRequest;
import page_pulse.backend.dto.AuditResponse;

public interface AuditService {

    AuditResponse audit(AuditRequest request);

}