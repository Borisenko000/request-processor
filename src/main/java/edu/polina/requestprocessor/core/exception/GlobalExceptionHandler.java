package edu.polina.requestprocessor.core.exception;

import edu.polina.requestprocessor.api.response.HttpErrorResponse;
import jakarta.persistence.EntityNotFoundException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler({
            IllegalArgumentException.class,
            MissingServletRequestParameterException.class
    })
    public ResponseEntity<HttpErrorResponse> handleIllegalArgumentException(IllegalArgumentException ex) {

        HttpErrorResponse httpErrorResponse = new HttpErrorResponse(
                HttpStatus.BAD_REQUEST.value(),
                ex,
                ex.getMessage()
        );
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(httpErrorResponse);

    }

    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<HttpErrorResponse> handleEntityNotFoundException(EntityNotFoundException ex) {
        HttpErrorResponse httpErrorResponse = new HttpErrorResponse(
                HttpStatus.NOT_FOUND.value(),
                ex,
                ex.getMessage()
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(httpErrorResponse);
    }

    @ExceptionHandler (Exception.class)
    public ResponseEntity<HttpErrorResponse> handleGeneralException(Exception ex) {
        HttpErrorResponse httpErrorResponse = new HttpErrorResponse(
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                ex,
                ex.getMessage()
        );
        return  ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(httpErrorResponse);
    }
}
