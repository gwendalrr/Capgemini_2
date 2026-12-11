package com.polytech.polytech.exception;

import java.time.LocalDateTime;

/**
 * Corps JSON renvoyé au client quand une erreur se produit.
 *
 * Exemple de réponse pour un id inexistant :
 * {
 *   "status": 404,
 *   "erreur": "Not Found",
 *   "message": "Boîte introuvable avec l'id : 99",
 *   "date": "2026-11-27T15:00:00"
 * }
 *
 * C'est un record (comme les autres DTO) : immuable, constructeur et accesseurs générés.
 */
public record ErreurDTO(
        int status,          // Code HTTP (400, 404, 409...)
        String erreur,       // Libellé du code HTTP ("Bad Request", "Not Found"...)
        String message,      // Explication lisible de l'erreur
        LocalDateTime date   // Moment où l'erreur s'est produite
) {
}
