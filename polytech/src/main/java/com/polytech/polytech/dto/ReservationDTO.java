package com.polytech.polytech.dto;

import java.time.LocalDateTime;

import jakarta.validation.constraints.NotNull;

// DTO d'une reservation
// on met juste les id de l'utilisateur et de la boite, pas les objets entiers
public record ReservationDTO(
        Long id,
        @NotNull Long utilisateurId,
        @NotNull Long boiteId,
        @NotNull Integer reservation,
        @NotNull LocalDateTime dateDebut,
        @NotNull LocalDateTime dateFin
) {}
