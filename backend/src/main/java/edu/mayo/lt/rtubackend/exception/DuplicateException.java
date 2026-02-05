package edu.mayo.lt.rtubackend.exception;


//Use for business-rule validation (not bean validation annotations).
public class DuplicateException extends RuntimeException {
    public DuplicateException(String message) {
        super(message);
    }
}

