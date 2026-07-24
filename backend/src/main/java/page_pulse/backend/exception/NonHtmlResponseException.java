package page_pulse.backend.exception;

public class NonHtmlResponseException extends RuntimeException {

    public NonHtmlResponseException(String message) {
        super(message);
    }

}