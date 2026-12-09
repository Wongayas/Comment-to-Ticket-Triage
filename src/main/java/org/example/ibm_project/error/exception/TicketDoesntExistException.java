package org.example.ibm_project.error.exception;

public class TicketDoesntExistException extends RuntimeException {
    public TicketDoesntExistException() {
        super("Sorry, the ticket doesn't exist yet");
    }
}
