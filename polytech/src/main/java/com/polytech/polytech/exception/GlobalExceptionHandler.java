package com.polytech.polytech.exception;

import java.time.LocalDateTime;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

/**
 * Gestionnaire global des exceptions (TP 3).
 *
 * @RestControllerAdvice : cette classe "surveille" tous les controllers. Quand une
 * exception sort d'un controller (ou d'un service appelé par un controller), Spring
 * cherche ici une méthode @ExceptionHandler qui correspond au type de l'exception,
 * et c'est sa ResponseEntity qui est renvoyée au client à la place d'une erreur 500.
 *
 * Résultat : les controllers restent simples (pas de try/catch partout) et toutes
 * les erreurs ont le même format JSON (ErreurDTO).
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    // 404 Not Found : l'id demandé n'existe pas en base.
    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<ErreurDTO> gererNotFound(NotFoundException e) {
        return construireReponse(HttpStatus.NOT_FOUND, e.getMessage());
    }

    // 400 Bad Request : une règle métier n'est pas respectée (exception demandée par le TP 3).
    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<ErreurDTO> gererBadRequest(BadRequestException e) {
        return construireReponse(HttpStatus.BAD_REQUEST, e.getMessage());
    }

    // 400 Bad Request : le JSON envoyé est illisible (virgule oubliée, date mal écrite...).
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErreurDTO> gererJsonIllisible(HttpMessageNotReadableException e) {
        return construireReponse(HttpStatus.BAD_REQUEST, "Le corps de la requête (JSON) est invalide");
    }

    // 400 Bad Request : un paramètre de l'URL a le mauvais type (ex. /api/boites/abc au lieu d'un nombre).
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ErreurDTO> gererMauvaisType(MethodArgumentTypeMismatchException e) {
        return construireReponse(HttpStatus.BAD_REQUEST,
                "Le paramètre '" + e.getName() + "' a une valeur invalide : " + e.getValue());
    }

    // 409 Conflict : la base refuse l'opération à cause d'une contrainte
    // (ex. supprimer une boîte ou un utilisateur qui a encore des réservations : clé étrangère).
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ErreurDTO> gererConflit(DataIntegrityViolationException e) {
        return construireReponse(HttpStatus.CONFLICT,
                "Opération impossible : des données liées existent encore (par exemple des réservations)");
    }

    // Méthode utilitaire : fabrique la ResponseEntity avec le bon code HTTP et un ErreurDTO en corps.
    private ResponseEntity<ErreurDTO> construireReponse(HttpStatus status, String message) {
        ErreurDTO erreur = new ErreurDTO(status.value(), status.getReasonPhrase(), message, LocalDateTime.now());
        return ResponseEntity.status(status).body(erreur);
    }
}
