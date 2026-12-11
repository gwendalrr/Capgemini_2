package com.polytech.polytech.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.polytech.polytech.entity.Utilisateur;

@Repository
public interface UtilisateurRepository extends JpaRepository<Utilisateur, Long> {

    // Spring Data génère la requete a partir du nom de la méthode
    // sert pour verifier que le mail / username est unique
    Optional<Utilisateur> findByMail(String mail);

    Optional<Utilisateur> findByUsername(String username);
}
