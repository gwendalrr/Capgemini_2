package com.polytech.polytech.entity;

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.*;

// Entité de la table utilisateur
@Entity
@Table(name = "utilisateur")
public class Utilisateur {

    // clé primaire, auto incrémentée par la base
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nom", nullable = false)
    private String nom;

    @Column(name = "prenom", nullable = false)
    private String prenom;

    @Column(name = "mail", nullable = false)
    private String mail;

    // le mdp n'est jamais renvoyé par l'API (pas dans UtilisateurDTO)
    @Column(name = "password", nullable = false)
    private String password;

    @Column(name = "username", nullable = false)
    private String username;

    // One-to-many avec Reservation : un utilisateur peut avoir plusieurs reservations
    // mappedBy -> c'est Reservation qui a la clé etrangere (utilisateur_id)
    @OneToMany(mappedBy = "utilisateur")
    private Set<Reservation> reservations = new HashSet<>();

    // Constructeurs
    public Utilisateur() {}

    public Utilisateur(String nom, String prenom, String mail, String username) {
        this.nom = nom;
        this.prenom = prenom;
        this.mail = mail;
        this.username = username;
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

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getMail() {
        return mail;
    }

    public void setMail(String mail) {
        this.mail = mail;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public Set<Reservation> getReservations() {
        return reservations;
    }
}
