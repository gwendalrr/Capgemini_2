package com.polytech.polytech.dto;

/**
 * DTO d'un utilisateur (record Java immuable).
 *
 * Important : le mot de passe n'est volontairement PAS présent ici,
 * pour qu'il ne soit jamais renvoyé par l'API.
 */
public record UtilisateurDTO(
        Long id,
        String nom,
        String prenom,
        String mail,
        String username
) {
}
