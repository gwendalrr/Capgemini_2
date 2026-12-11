package com.polytech.polytech.exception;

// levée quand une regle metier est pas respectée (mail deja pris, dates incohérentes...)
// -> renvoie un code 400 (exception demandée dans le TP 3)
// RuntimeException donc pas besoin de "throws" et la transaction est annulée
public class BadRequestException extends RuntimeException {

    public BadRequestException(String message) {
        super(message);
    }
}
