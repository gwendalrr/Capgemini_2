package com.polytech.polytech.exception;

import java.io.Serial;

/**
 * Exception levée quand les données envoyées par le client ne respectent pas
 * une règle métier : champ obligatoire vide, mail invalide, mail déjà utilisé,
 * quantité négative, date de fin avant la date de début...
 *
 * C'est l'exception demandée au TP 3 : le GlobalExceptionHandler la transforme
 * en réponse HTTP 400 (Bad Request = "ta requête est incorrecte").
 *
 * Comme NotFoundException, elle hérite de RuntimeException : pas besoin de "throws",
 * et elle annule la transaction en cours (@Transactional dans les services).
 */
public class BadRequestException extends RuntimeException {

    // Numéro de version utilisé par Java pour la sérialisation des exceptions.
    @Serial
    private static final long serialVersionUID = 1L;

    // Le message explique au client ce qui ne va pas (ex. "Le champ nom est obligatoire").
    public BadRequestException(String message) {
        super(message);
    }
}
