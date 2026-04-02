package py.natwest.assignment.exceptions;

import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;

public record ExceptionResponse(
        String message,
        HttpStatus status,
        LocalDateTime timestamp
) {

    // This constructor should call the all-args constructor to initialize current timestamp with status and message
    public ExceptionResponse(String message, HttpStatus status) {
        this(message, status, LocalDateTime.now());
    }
}
