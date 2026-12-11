package com.polytech.polytech.entity;

import jakarta.persistence.*;

// Entité de la table coordonnees (position GPS d'une boite)
@Entity
@Table(name = "coordonnees")
public class Coordonnees {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // stockées en varchar dans le script donc String ici
    @Column(name = "latitude", nullable = false)
    private String latitude;

    @Column(name = "longitude", nullable = false)
    private String longitude;

    // One-to-one avec Boite, c'est ce coté qui possede la relation
    // boite_id = clé etrangere vers la table boite
    @OneToOne
    @JoinColumn(name = "boite_id", nullable = false)
    private Boite boite;

    // Constructeurs
    public Coordonnees() {}

    public Coordonnees(String latitude, String longitude) {
        this.latitude = latitude;
        this.longitude = longitude;
    }

    // Getters et Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getLatitude() {
        return latitude;
    }

    public void setLatitude(String latitude) {
        this.latitude = latitude;
    }

    public String getLongitude() {
        return longitude;
    }

    public void setLongitude(String longitude) {
        this.longitude = longitude;
    }

    public Boite getBoite() {
        return boite;
    }

    public void setBoite(Boite boite) {
        this.boite = boite;
    }
}
