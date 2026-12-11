package com.polytech.polytech.entity;

import jakarta.persistence.*;
import java.util.List;

/**
 * Entité qui représente la table "utilisateur" de la base de données.
 * Un utilisateur peut faire des réservations de boîtes.
 */
@Entity                       // Classe liée à une table par JPA.
@Table(name = "utilisateur")  // Nom exact de la table en base.
public class UtilisateurEntity {

    // Clé primaire, générée automatiquement par la base (AUTO_INCREMENT).
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Colonnes simples : le nom de l'attribut = le nom de la colonne.
    private String nom;       // Nom de famille
    private String prenom;    // Prénom
    private String mail;      // Adresse e-mail
    private String password;  // Mot de passe (on ne le renvoie jamais dans les DTO)
    private String username;  // Identifiant de connexion

    // Relation 1-N : un utilisateur peut avoir plusieurs réservations.
    // mappedBy = "utilisateur" : la clé étrangère (utilisateur_id) est dans la table reservation.
    @OneToMany(mappedBy = "utilisateur")
    private List<ReservationEntity> reservations;

    // Constructeur vide obligatoire pour JPA.
    public UtilisateurEntity() {}

    // Getters et Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }
    public String getMail() { return mail; }
    public void setMail(String mail) { this.mail = mail; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public List<ReservationEntity> getReservations() { return reservations; }
    public void setReservations(List<ReservationEntity> reservations) { this.reservations = reservations; }
}
