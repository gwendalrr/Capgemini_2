package com.polytech.polytech.entity;

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.*;

// Entité de la table boite (les boites a livres de l'open data de Tours)
// c'est notre objet métier
@Entity
@Table(name = "boite")
public class Boite {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nom", nullable = false)
    private String nom;

    // nombre de places / livres dispo
    @Column(name = "quantite", nullable = false)
    private Integer quantite;

    @Column(name = "description")
    private String description;

    // One-to-one avec Coordonnees
    // mappedBy -> la clé etrangere (boite_id) est dans la table coordonnees
    // cascade ALL : si on supprime la boite ça supprime aussi ses coordonnées
    @OneToOne(mappedBy = "boite", cascade = CascadeType.ALL)
    private Coordonnees coordonnees;

    // One-to-many avec Reservation : une boite peut etre réservée plusieurs fois
    @OneToMany(mappedBy = "boite")
    private Set<Reservation> reservations = new HashSet<>();

    // Constructeurs
    public Boite() {}

    public Boite(String nom, Integer quantite, String description) {
        this.nom = nom;
        this.quantite = quantite;
        this.description = description;
    }

    // Getters et Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public Integer getQuantite() {
        return quantite;
    }

    public void setQuantite(Integer quantite) {
        this.quantite = quantite;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Coordonnees getCoordonnees() {
        return coordonnees;
    }

    public void setCoordonnees(Coordonnees coordonnees) {
        this.coordonnees = coordonnees;
    }

    public Set<Reservation> getReservations() {
        return reservations;
    }
}
