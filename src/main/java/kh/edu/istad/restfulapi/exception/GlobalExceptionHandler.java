package kh.edu.istad.restfulapi.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<ApiErrorResponse<?>> handle(ResponseStatusException exception) {
       ApiErrorResponse<?> body = ApiErrorResponse.builder()
               .code(exception.getStatusCode().toString())
               .message(exception.getReason())
               .build();

       return ResponseEntity.status(exception.getStatusCode()).body(body);
    }

}