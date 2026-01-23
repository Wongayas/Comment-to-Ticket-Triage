package org.example.ibm_project.error.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class TicketDoesntExistException extends RuntimeException {
    public TicketDoesntExistException() {
        super("Sorry, the ticket doesn't exist yet");
    }
}
