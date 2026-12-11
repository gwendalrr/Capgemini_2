package com.polytech.polytech.dto;

/**
 * DTO (Data Transfer Object) d'une boîte : c'est l'objet échangé avec l'extérieur
 * (API, front Angular), à la place de l'entité.
 *
 * On utilise un "record" Java : une classe immuable dont le constructeur,
 * les accesseurs (id(), nom()...), equals, hashCode et toString sont générés automatiquement.
 *
 * Il ne contient que les données utiles, sans les relations JPA (coordonnées, réservations),
 * ce qui évite les boucles infinies lors de la conversion en JSON.
 */
public record BoiteDTO(
        Long id,
        String nom,
        Integer quantite,
        String description
) {
}
