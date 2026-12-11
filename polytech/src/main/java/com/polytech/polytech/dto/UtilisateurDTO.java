package com.polytech.polytech.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

// DTO renvoyé par l'API pour un utilisateur (et reçu pour le PUT)
// pas de password ici exprès, on veut jamais le renvoyer
public record UtilisateurDTO(
        Long id,
        @NotBlank String nom,
        @NotBlank String prenom,
        @NotBlank @Email String mail,
        @NotBlank String username
) {}
