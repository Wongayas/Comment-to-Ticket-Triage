package org.example.ibm_project.error.exception;

public class InvalidResponseException extends RuntimeException {
    public InvalidResponseException(String message) {
        super(message);
    }

    public InvalidResponseException(String message, Throwable e) {
        super(message, e);
    }
}
