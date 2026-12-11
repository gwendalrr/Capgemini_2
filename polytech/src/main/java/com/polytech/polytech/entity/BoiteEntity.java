package com.polytech.polytech.entity;

import jakarta.persistence.*;
import java.util.List;

/**
 * Entité qui représente la table "boite" de la base de données.
 * Une boîte est le lieu / équipement qu'un utilisateur peut réserver.
 * Chaque attribut correspond à une colonne de la table.
 */
@Entity                 // Indique à JPA que cette classe est liée à une table.
@Table(name = "boite")  // Nom exact de la table en base.
public class BoiteEntity {

    // Clé primaire de la table.
    // IDENTITY : c'est la base (AUTO_INCREMENT) qui génère l'id à l'insertion.
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Colonnes simples : le nom de l'attribut = le nom de la colonne.
    private String nom;          // Nom de la boîte
    private Integer quantite;    // Quantité disponible
    private String description;  // Description de la boîte

    // Relation 1-1 : une boîte a une seule ligne de coordonnées (latitude / longitude).
    // mappedBy = "boite" : la clé étrangère (boite_id) est dans la table coordonnees,
    // pas ici ; c'est l'attribut "boite" de CoordonneesEntity qui gère le lien.
    // cascade = ALL : enregistrer ou supprimer la boîte fait de même sur ses coordonnées.
    @OneToOne(mappedBy = "boite", cascade = CascadeType.ALL)
    private CoordonneesEntity coordonnees;

    // Relation 1-N : une boîte peut avoir plusieurs réservations.
    // La clé étrangère (boite_id) est dans la table reservation.
    @OneToMany(mappedBy = "boite")
    private List<ReservationEntity> reservations;

    // Constructeur vide obligatoire pour JPA (il crée l'objet puis remplit les champs).
    public BoiteEntity() {}

    // Getters et Setters : permettent de lire et modifier les attributs privés.
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    public Integer getQuantite() { return quantite; }
    public void setQuantite(Integer quantite) { this.quantite = quantite; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public CoordonneesEntity getCoordonnees() { return coordonnees; }
    public void setCoordonnees(CoordonneesEntity coordonnees) { this.coordonnees = coordonnees; }
    public List<ReservationEntity> getReservations() { return reservations; }
    public void setReservations(List<ReservationEntity> reservations) { this.reservations = reservations; }
}
