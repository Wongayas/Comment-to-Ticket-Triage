package org.example.ibm_project.error;

import org.example.ibm_project.error.exception.FieldIsEmptyException;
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
        return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(FieldIsEmptyException.class)
    public ResponseEntity<String> fieldIsEmptyException(FieldIsEmptyException e) {
        return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(TicketDoesntExistException.class)
    public ResponseEntity<String> ticketDoesntExistException(TicketDoesntExistException e) {
        return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<String> exception(HttpMessageNotReadableException e) {
        return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
