package org.example.ibm_project.error.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class ListIsEmptyException extends RuntimeException {
    public ListIsEmptyException() {
        super("Sorry, the list is empty");
    }
}
