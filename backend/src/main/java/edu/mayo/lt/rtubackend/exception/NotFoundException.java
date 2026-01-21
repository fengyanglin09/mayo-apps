package edu.mayo.lt.rtubackend.exception;


//Use for “resource doesn’t exist”.

public class NotFoundException extends RuntimeException {
    public NotFoundException(String message) {
        super(message);
    }

    public static NotFoundException of(String resourceName, Object id) {
        return new NotFoundException(resourceName + " not found: " + id);
    }
}
