package edu.mayo.lt.rtubackend.exception;


//Use for business-rule validation (not bean validation annotations).
public class ValidationException extends RuntimeException {
    public ValidationException(String message) {
        super(message);
    }
}

