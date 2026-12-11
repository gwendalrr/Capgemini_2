package com.polytech.polytech.exception;

import java.time.LocalDateTime;
import java.util.stream.Collectors;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import com.polytech.polytech.dto.ErreurDTO;

// Gestion des exceptions pour tous les controllers
// comme ça pas besoin de faire des try/catch dans chaque méthode (comme dans la démo)
// et toutes les erreurs ont le meme format JSON
@RestControllerAdvice
public class GlobalExceptionHandler {

    // 404 : id pas trouvé
    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<ErreurDTO> handleNotFound(NotFoundException e) {
        return buildResponse(HttpStatus.NOT_FOUND, e.getMessage());
    }

    // 401 : mauvais username / mot de passe a la connexion
    @ExceptionHandler(UnauthorizedException.class)
    public ResponseEntity<ErreurDTO> handleUnauthorized(UnauthorizedException e) {
        return buildResponse(HttpStatus.UNAUTHORIZED, e.getMessage());
    }

    // 400 : regle metier pas respectée
    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<ErreurDTO> handleBadRequest(BadRequestException e) {
        return buildResponse(HttpStatus.BAD_REQUEST, e.getMessage());
    }

    // 400 : un champ du DTO est pas valide (@NotBlank, @Email... avec @Valid)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErreurDTO> handleValidation(MethodArgumentNotValidException e) {
        String message = e.getBindingResult().getFieldErrors().stream()
                .map(err -> err.getField() + " : " + err.getDefaultMessage())
                .collect(Collectors.joining(", "));
        return buildResponse(HttpStatus.BAD_REQUEST, message);
    }

    // 400 : JSON mal écrit (virgule en trop, date au mauvais format...)
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErreurDTO> handleJsonInvalide(HttpMessageNotReadableException e) {
        return buildResponse(HttpStatus.BAD_REQUEST, "Le JSON envoyé est invalide");
    }

    // 400 : mauvais type dans l'url, ex /api/boites/abc
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ErreurDTO> handleMauvaisType(MethodArgumentTypeMismatchException e) {
        return buildResponse(HttpStatus.BAD_REQUEST,
                "Valeur invalide pour " + e.getName() + " : " + e.getValue());
    }

    // 409 : la base refuse (ex : supprimer une boite qui a encore des reservations, clé etrangere)
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ErreurDTO> handleConflit(DataIntegrityViolationException e) {
        return buildResponse(HttpStatus.CONFLICT,
                "Impossible, il y a encore des données liées (des reservations par ex)");
    }

    private ResponseEntity<ErreurDTO> buildResponse(HttpStatus status, String message) {
        ErreurDTO erreur = new ErreurDTO(status.value(), status.getReasonPhrase(), message, LocalDateTime.now());
        return ResponseEntity.status(status).body(erreur);
    }
}
