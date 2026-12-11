package com.polytech.polytech.dto;

import com.polytech.polytech.entity.BoiteEntity;

/**
 * Mapper des boîtes : convertit une BoiteEntity en BoiteDTO, et inversement.
 * Les méthodes sont "static" : on les appelle directement, sans créer d'objet
 * (ex. BoiteMapper.toDTO(entity)).
 */
public class BoiteMapper {

    // Entity -> DTO : utilisé pour renvoyer des données vers l'extérieur.
    public static BoiteDTO toDTO(BoiteEntity entity) {
        if (entity == null) {
            return null;
        }
        return new BoiteDTO(
                entity.getId(),
                entity.getNom(),
                entity.getQuantite(),
                entity.getDescription()
        );
    }

    // DTO -> Entity : utilisé pour enregistrer en base des données reçues de l'extérieur.
    public static BoiteEntity toEntity(BoiteDTO dto) {
        if (dto == null) {
            return null;
        }
        BoiteEntity entity = new BoiteEntity();
        entity.setId(dto.id());
        entity.setNom(dto.nom());
        entity.setQuantite(dto.quantite());
        entity.setDescription(dto.description());
        return entity;
    }
}
