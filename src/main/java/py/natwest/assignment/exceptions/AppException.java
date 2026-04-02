package py.natwest.assignment.exceptions;

import org.springframework.http.HttpStatus;

public class AppException extends RuntimeException {

    private final String message;
    private final HttpStatus status;

    public AppException(String message, HttpStatus status) {
        this.message = message;
        this.status = status;
    }

    public AppException(String message) {
        this.message = message;
        this.status = HttpStatus.INTERNAL_SERVER_ERROR;
    }

    @Override
    public String getMessage() {
        return message;
    }

    public HttpStatus getStatus() {
        return status;
    }
}
