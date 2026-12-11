package com.polytech.polytech.dto;

import org.springframework.stereotype.Component;

import com.polytech.polytech.entity.Boite;
import com.polytech.polytech.entity.Coordonnees;
import com.polytech.polytech.entity.Reservation;
import com.polytech.polytech.entity.Utilisateur;

// Mapper entre les entités et les DTO (même principe que EntityDTOMapper de la démo)
// c'est un bean Spring (@Component) donc on peut l'injecter dans les services
// - Entity -> DTO : pour renvoyer les données dans la réponse HTTP
// - DTO -> Entity : pour enregistrer en base ce qu'on reçoit dans la requete

@Component
public class EntityDTOMapper {

    // ----- Entity -> DTO -----

    public UtilisateurDTO toDto(Utilisateur u) {
        if (u == null) return null;
        return new UtilisateurDTO(u.getId(), u.getNom(), u.getPrenom(), u.getMail(), u.getUsername());
    }

    public BoiteDTO toDto(Boite b) {
        if (b == null) return null;
        // une boite a pas forcement de coordonnées, dans ce cas on renvoie null
        Coordonnees c = b.getCoordonnees();
        String latitude = c != null ? c.getLatitude() : null;
        String longitude = c != null ? c.getLongitude() : null;
        return new BoiteDTO(b.getId(), b.getNom(), b.getQuantite(), b.getDescription(), latitude, longitude);
    }

    public ReservationDTO toDto(Reservation r) {
        if (r == null) return null;
        // on renvoie seulement les id de l'utilisateur et de la boite
        Long utilisateurId = r.getUtilisateur() != null ? r.getUtilisateur().getId() : null;
        Long boiteId = r.getBoite() != null ? r.getBoite().getId() : null;
        return new ReservationDTO(r.getId(), utilisateurId, boiteId,
                r.getReservation(), r.getDateDebut(), r.getDateFin());
    }

    // ----- DTO -> Entity -----

    public Utilisateur fromCreate(CreateUtilisateurDTO req) {
        if (req == null) return null;
        Utilisateur u = new Utilisateur(req.nom(), req.prenom(), req.mail(), req.username());
        u.setPassword(req.password());
        return u;
    }

    public Boite fromCreate(BoiteDTO req) {
        if (req == null) return null;
        return new Boite(req.nom(), req.quantite(), req.description());
    }

    // le DTO a que des id, donc le service doit d'abord aller chercher l'utilisateur et la boite en base
    public Reservation fromCreate(ReservationDTO req, Utilisateur utilisateur, Boite boite) {
        if (req == null) return null;
        Reservation r = new Reservation(req.reservation(), req.dateDebut(), req.dateFin());
        r.setUtilisateur(utilisateur);
        r.setBoite(boite);
        return r;
    }
}
