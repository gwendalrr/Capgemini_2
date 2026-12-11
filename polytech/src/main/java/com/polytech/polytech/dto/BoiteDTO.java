package com.polytech.polytech.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

// DTO d'une boite, sans les relations (coordonnees, reservations)
// sinon on a des boucles infinies quand Spring transforme en JSON
public record BoiteDTO(
        Long id,
        @NotBlank String nom,
        @NotNull Integer quantite,
        String description,
        // coordonnées GPS (table coordonnees), rajoutées pour le TP2 front :
        // le sujet affiche une colonne PointGeo et demande latitude / longitude dans le formulaire
        String latitude,
        String longitude
) {}
