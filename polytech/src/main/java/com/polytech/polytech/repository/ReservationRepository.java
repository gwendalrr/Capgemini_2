package com.polytech.polytech.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.polytech.polytech.entity.Reservation;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    // toutes les reservations d'un utilisateur (WHERE utilisateur_id = ?)
    List<Reservation> findByUtilisateurId(Long utilisateurId);
}
