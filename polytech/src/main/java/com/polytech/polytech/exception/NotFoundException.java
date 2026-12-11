package com.polytech.polytech.exception;

// levée quand on cherche un id qui existe pas en base
// le GlobalExceptionHandler la transforme en 404
public class NotFoundException extends RuntimeException {

    public NotFoundException(String message) {
        super(message);
    }
}
