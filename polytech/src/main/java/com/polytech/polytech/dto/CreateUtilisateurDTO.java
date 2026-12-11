package com.polytech.polytech.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

// DTO pour la création d'un utilisateur (POST), comme le CreateStudentDTO du TD3
// pas d'id (c'est la base qui le donne) mais il faut le password
public record CreateUtilisateurDTO(
        @NotBlank String nom,
        @NotBlank String prenom,
        @NotBlank @Email String mail,
        @NotBlank String username,
        @NotBlank @Size(min = 4) String password
) {}
