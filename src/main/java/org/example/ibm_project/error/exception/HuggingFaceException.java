package org.example.ibm_project.error.exception;

public class HuggingFaceException extends RuntimeException {
    public HuggingFaceException(String message) {
        super(message);
    }

    public HuggingFaceException(String message, Throwable e) {
        super(message,e);
    }
}
