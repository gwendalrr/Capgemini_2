package com.polytech.polytech.exception;

// levée quand le username ou le mot de passe est faux a la connexion
// le GlobalExceptionHandler la transforme en 401
public class UnauthorizedException extends RuntimeException {

    public UnauthorizedException(String message) {
        super(message);
    }
}
