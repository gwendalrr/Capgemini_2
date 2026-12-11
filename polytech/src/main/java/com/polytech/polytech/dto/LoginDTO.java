package com.polytech.polytech.dto;

import jakarta.validation.constraints.NotBlank;

// ce que le front envoie pour se connecter (formulaire de connexion du TP3 front)
public record LoginDTO(
        @NotBlank String username,
        @NotBlank String password
) {}
