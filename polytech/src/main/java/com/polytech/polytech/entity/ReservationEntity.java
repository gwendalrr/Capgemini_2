package com.polytech.polytech.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * Entité qui représente la table "reservation" de la base de données.
 * Une réservation relie un utilisateur à une boîte, entre une date de début et une date de fin.
 */
@Entity                       // Classe liée à une table par JPA.
@Table(name = "reservation")  // Nom exact de la table en base.
public class ReservationEntity {

    // Clé primaire, générée automatiquement par la base (AUTO_INCREMENT).
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Colonne "reservation" de la table (valeur numérique liée à la réservation).
    private Integer reservation;

    // @Column(name = ...) : nécessaire quand le nom de la colonne en base (date_debut)
    // est différent du nom de l'attribut Java (dateDebut).
    @Column(name = "date_debut")
    private LocalDateTime dateDebut;  // Début de la réservation (date + heure)

    @Column(name = "date_fin")
    private LocalDateTime dateFin;    // Fin de la réservation (date + heure)

    // Relation N-1 : plusieurs réservations peuvent appartenir au même utilisateur.
    // La clé étrangère est la colonne "utilisateur_id" de cette table (obligatoire).
    @ManyToOne
    @JoinColumn(name = "utilisateur_id", nullable = false)
    private UtilisateurEntity utilisateur;

    // Relation N-1 : plusieurs réservations peuvent concerner la même boîte.
    // La clé étrangère est la colonne "boite_id" de cette table (obligatoire).
    @ManyToOne
    @JoinColumn(name = "boite_id", nullable = false)
    private BoiteEntity boite;

    // Constructeur vide obligatoire pour JPA.
    public ReservationEntity() {}

    // Getters et Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Integer getReservation() { return reservation; }
    public void setReservation(Integer reservation) { this.reservation = reservation; }
    public LocalDateTime getDateDebut() { return dateDebut; }
    public void setDateDebut(LocalDateTime dateDebut) { this.dateDebut = dateDebut; }
    public LocalDateTime getDateFin() { return dateFin; }
    public void setDateFin(LocalDateTime dateFin) { this.dateFin = dateFin; }
    public UtilisateurEntity getUtilisateur() { return utilisateur; }
    public void setUtilisateur(UtilisateurEntity utilisateur) { this.utilisateur = utilisateur; }
    public BoiteEntity getBoite() { return boite; }
    public void setBoite(BoiteEntity boite) { this.boite = boite; }
}
