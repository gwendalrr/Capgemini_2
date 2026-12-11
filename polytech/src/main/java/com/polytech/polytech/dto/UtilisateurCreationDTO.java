package com.polytech.polytech.dto;

/**
 * DTO reçu par l'API pour CRÉER un utilisateur (TP 3).
 *
 * Pourquoi un DTO à part ? UtilisateurDTO ne contient volontairement pas le mot de passe
 * (on ne veut jamais le RENVOYER). Mais à la création, le client doit bien l'ENVOYER.
 * Ce record sert donc uniquement en entrée de POST /api/utilisateurs.
 *
 * Exemple de JSON attendu :
 * { "nom": "Dupont", "prenom": "Léa", "mail": "lea@mail.fr", "username": "lea", "password": "secret" }
 */
public record UtilisateurCreationDTO(
        String nom,
        String prenom,
        String mail,
        String username,
        String password
) {

    // Convertit ce DTO d'entrée en UtilisateurDTO (sans id ni mot de passe),
    // le format attendu par UtilisateurService.create(dto, motDePasse).
    public UtilisateurDTO versUtilisateurDTO() {
        return new UtilisateurDTO(null, nom, prenom, mail, username);
    }
}
