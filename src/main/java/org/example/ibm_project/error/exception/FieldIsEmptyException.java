package org.example.ibm_project.error.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class FieldIsEmptyException extends RuntimeException {
    public FieldIsEmptyException() {
        super("Sorry, one or both fields are empty");
    }
}
