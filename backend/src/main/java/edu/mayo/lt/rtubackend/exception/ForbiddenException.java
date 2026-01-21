package edu.mayo.lt.rtubackend.exception;


//Use for “authenticated but not allowed”.
public class ForbiddenException extends RuntimeException {
    public ForbiddenException(String message) {
        super(message);
    }
}
