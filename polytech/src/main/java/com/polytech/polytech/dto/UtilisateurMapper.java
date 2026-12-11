package com.polytech.polytech.dto;

import com.polytech.polytech.entity.UtilisateurEntity;

/**
 * Mapper des utilisateurs : convertit UtilisateurEntity <-> UtilisateurDTO.
 * Le mot de passe n'est pas copié (il n'existe pas dans le DTO) : le service le gère à part.
 */
public class UtilisateurMapper {

    // Entity -> DTO (pour renvoyer vers l'extérieur, sans le mot de passe).
    public static UtilisateurDTO toDTO(UtilisateurEntity entity) {
        if (entity == null) {
            return null;
        }
        return new UtilisateurDTO(
                entity.getId(),
                entity.getNom(),
                entity.getPrenom(),
                entity.getMail(),
                entity.getUsername()
        );
    }

    // DTO -> Entity (pour enregistrer en base).
    public static UtilisateurEntity toEntity(UtilisateurDTO dto) {
        if (dto == null) {
            return null;
        }
        UtilisateurEntity entity = new UtilisateurEntity();
        entity.setId(dto.id());
        entity.setNom(dto.nom());
        entity.setPrenom(dto.prenom());
        entity.setMail(dto.mail());
        entity.setUsername(dto.username());
        return entity;
    }
}
