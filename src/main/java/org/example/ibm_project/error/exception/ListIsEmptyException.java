package org.example.ibm_project.error.exception;

public class ListIsEmptyException extends RuntimeException {
    public ListIsEmptyException() {
        super("Sorry, the list is empty");
    }
}
