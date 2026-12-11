package com.polytech.polytech.dto;

import java.time.LocalDateTime;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

// DTO d'une reservation
// on met juste les id de l'utilisateur et de la boite, pas les objets entiers
public record ReservationDTO(
        Long id,
        @NotNull Long utilisateurId,
        @NotNull Long boiteId,
        // @Positive : il faut reserver au moins 1 place, sinon 400
        @NotNull @Positive Integer reservation,
        @NotNull LocalDateTime dateDebut,
        @NotNull LocalDateTime dateFin
) {}
