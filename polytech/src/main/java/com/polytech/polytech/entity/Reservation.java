package com.polytech.polytech.entity;

import java.time.LocalDateTime;

import jakarta.persistence.*;

// Entité de la table reservation
// fait le lien entre un utilisateur et une boite
@Entity
@Table(name = "reservation")
public class Reservation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "reservation", nullable = false)
    private Integer reservation;

    // nom de colonne different de l'attribut java donc @Column obligatoire
    @Column(name = "date_debut", nullable = false)
    private LocalDateTime dateDebut;

    @Column(name = "date_fin", nullable = false)
    private LocalDateTime dateFin;

    // Many-to-one avec Utilisateur
    // chaque reservation appartient a un seul utilisateur
    @ManyToOne
    @JoinColumn(name = "utilisateur_id", nullable = false)
    //clé etrangere dans reservation
    private Utilisateur utilisateur;

    // Many-to-one avec Boite, pareil
    @ManyToOne
    @JoinColumn(name = "boite_id", nullable = false)
    private Boite boite;

    // Constructeurs
    public Reservation() {}

    public Reservation(Integer reservation, LocalDateTime dateDebut, LocalDateTime dateFin) {
        this.reservation = reservation;
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
    }

    // Getters et Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getReservation() {
        return reservation;
    }

    public void setReservation(Integer reservation) {
        this.reservation = reservation;
    }

    public LocalDateTime getDateDebut() {
        return dateDebut;
    }

    public void setDateDebut(LocalDateTime dateDebut) {
        this.dateDebut = dateDebut;
    }

    public LocalDateTime getDateFin() {
        return dateFin;
    }

    public void setDateFin(LocalDateTime dateFin) {
        this.dateFin = dateFin;
    }

    public Utilisateur getUtilisateur() {
        return utilisateur;
    }

    public void setUtilisateur(Utilisateur utilisateur) {
        this.utilisateur = utilisateur;
    }

    public Boite getBoite() {
        return boite;
    }

    public void setBoite(Boite boite) {
        this.boite = boite;
    }
}
