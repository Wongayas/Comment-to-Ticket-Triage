package org.example.ibm_project.error;

import org.example.ibm_project.error.exception.HuggingFaceException;
import org.example.ibm_project.error.exception.InvalidResponseException;
import org.example.ibm_project.error.exception.ListIsEmptyException;
import org.example.ibm_project.error.exception.TicketDoesntExistException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(ListIsEmptyException.class)
    public ResponseEntity<String> listIsEmptyException(ListIsEmptyException e) {
        return ResponseEntity.badRequest().body(e.getMessage());
    }

    @ExceptionHandler(TicketDoesntExistException.class)
    public ResponseEntity<String> ticketDoesntExistException(TicketDoesntExistException e) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<String> exception(HttpMessageNotReadableException e) {
        return ResponseEntity.badRequest().body("Invalid request body");
    }

    @ExceptionHandler(HuggingFaceException.class)
    public ResponseEntity<String> exception(HuggingFaceException e) {
        return ResponseEntity.status(HttpStatus.BAD_GATEWAY).body(e.getMessage());
    }

    @ExceptionHandler(InvalidResponseException.class)
    public ResponseEntity<String> exception(InvalidResponseException e) {
        return ResponseEntity.status(HttpStatus.BAD_GATEWAY).body("AI returned an invalid response");
    }
}
