package com.polytech.polytech.dto;

import java.time.LocalDateTime;

/**
 * DTO d'une réservation (record Java immuable).
 *
 * Au lieu de contenir les objets Utilisateur et Boite complets (comme l'entité),
 * il ne contient que leurs ids (utilisateurId, boiteId) : c'est plus léger
 * et évite les boucles lors de la conversion en JSON.
 */
public record ReservationDTO(
        Long id,
        Long utilisateurId,        // id de l'utilisateur qui réserve
        Long boiteId,              // id de la boîte réservée
        Integer reservation,
        LocalDateTime dateDebut,
        LocalDateTime dateFin
) {
}
