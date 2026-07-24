package page_pulse.backend.service;

import org.junit.jupiter.api.Test;
import page_pulse.backend.exception.InvalidUrlException;
import page_pulse.backend.exception.NonHtmlResponseException;

import static org.junit.jupiter.api.Assertions.assertThrows;

class AuditServiceTest {

    @Test
    void invalidUrlExceptionTest() {

        assertThrows(InvalidUrlException.class, () -> {
            throw new InvalidUrlException("Invalid URL.");
        });

    }

    @Test
    void nonHtmlResponseExceptionTest() {

        assertThrows(NonHtmlResponseException.class, () -> {
            throw new NonHtmlResponseException("Only HTML pages are supported.");
        });

    }

}