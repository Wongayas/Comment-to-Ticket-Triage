package org.example.ibm_project.error.exception;

public class FieldIsEmptyException extends RuntimeException {
    public FieldIsEmptyException() {
        super("Sorry, one or both fields are empty");
    }
}
