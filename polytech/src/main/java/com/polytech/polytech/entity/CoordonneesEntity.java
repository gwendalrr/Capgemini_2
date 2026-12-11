package com.polytech.polytech.entity;

import jakarta.persistence.*;

/**
 * Entité qui représente la table "coordonnees" de la base de données.
 * Elle contient la position GPS (latitude / longitude) d'une boîte.
 */
@Entity                       // Classe liée à une table par JPA.
@Table(name = "coordonnees")  // Nom exact de la table en base.
public class CoordonneesEntity {

    // Clé primaire, générée automatiquement par la base (AUTO_INCREMENT).
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Position GPS de la boîte.
    private String latitude;
    private String longitude;

    // Relation 1-1 avec la boîte.
    // C'est ce côté qui possède la clé étrangère : la colonne "boite_id" de la table coordonnees.
    // nullable = false : des coordonnées doivent toujours être rattachées à une boîte.
    @OneToOne
    @JoinColumn(name = "boite_id", nullable = false)
    private BoiteEntity boite;

    // Constructeur vide obligatoire pour JPA.
    public CoordonneesEntity() {}

    // Getters et Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getLatitude() { return latitude; }
    public void setLatitude(String latitude) { this.latitude = latitude; }
    public String getLongitude() { return longitude; }
    public void setLongitude(String longitude) { this.longitude = longitude; }
    public BoiteEntity getBoite() { return boite; }
    public void setBoite(BoiteEntity boite) { this.boite = boite; }
}
