package com.polytech.polytech.exception;

import java.io.Serial;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

/**
 * Exception levée quand on cherche un élément par son id et qu'il n'existe pas en base.
 *
 * @ResponseStatus : si cette exception remonte jusqu'à un controller (TP 3),
 * Spring renvoie automatiquement une réponse HTTP 404 (Not Found).
 * [TP 3] En pratique, c'est GlobalExceptionHandler qui l'intercepte en premier et renvoie
 * un 404 avec un corps JSON (ErreurDTO) qui contient le message.
 *
 * Elle hérite de RuntimeException (exception "non vérifiée") : pas besoin d'écrire
 * "throws NotFoundException" sur les méthodes, et elle annule la transaction en cours.
 */
@ResponseStatus(value = HttpStatus.NOT_FOUND, reason = "Ressource introuvable")
public class NotFoundException extends RuntimeException {

    // Numéro de version utilisé par Java pour la sérialisation des exceptions.
    @Serial
    private static final long serialVersionUID = 1L;

    // Le message explique ce qui n'a pas été trouvé (ex. "Boîte introuvable avec l'id : 5").
    public NotFoundException(String message) {
        super(message);
    }
}
