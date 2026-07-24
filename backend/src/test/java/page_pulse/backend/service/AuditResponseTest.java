package page_pulse.backend.service;

import org.junit.jupiter.api.Test;
import page_pulse.backend.dto.AuditResponse;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AuditResponseTest {

    @Test
    void auditResponseSetterGetterTest() {

        AuditResponse response = new AuditResponse();

        response.setStatus(200);
        response.setTitle("Example Domain");

        assertEquals(200, response.getStatus());
        assertEquals("Example Domain", response.getTitle());

    }

}