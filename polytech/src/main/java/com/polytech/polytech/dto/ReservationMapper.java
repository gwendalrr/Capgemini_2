package com.polytech.polytech.dto;

import com.polytech.polytech.entity.BoiteEntity;
import com.polytech.polytech.entity.ReservationEntity;
import com.polytech.polytech.entity.UtilisateurEntity;

/**
 * Mapper des réservations : convertit ReservationEntity <-> ReservationDTO.
 */
public class ReservationMapper {

    // Entity -> DTO : on remplace les objets Utilisateur et Boite par leurs ids.
    public static ReservationDTO toDTO(ReservationEntity entity) {
        if (entity == null) {
            return null;
        }
        // Opérateur ternaire : si l'utilisateur existe on prend son id, sinon null.
        Long utilisateurId = entity.getUtilisateur() != null ? entity.getUtilisateur().getId() : null;
        Long boiteId = entity.getBoite() != null ? entity.getBoite().getId() : null;
        return new ReservationDTO(
                entity.getId(),
                utilisateurId,
                boiteId,
                entity.getReservation(),
                entity.getDateDebut(),
                entity.getDateFin()
        );
    }

    // DTO -> Entity : le DTO ne contient que des ids, donc le service doit d'abord
    // charger l'utilisateur et la boîte depuis la base et les passer en paramètres.
    public static ReservationEntity toEntity(ReservationDTO dto, UtilisateurEntity utilisateur, BoiteEntity boite) {
        if (dto == null) {
            return null;
        }
        ReservationEntity entity = new ReservationEntity();
        entity.setId(dto.id());
        entity.setUtilisateur(utilisateur);
        entity.setBoite(boite);
        entity.setReservation(dto.reservation());
        entity.setDateDebut(dto.dateDebut());
        entity.setDateFin(dto.dateFin());
        return entity;
    }
}
