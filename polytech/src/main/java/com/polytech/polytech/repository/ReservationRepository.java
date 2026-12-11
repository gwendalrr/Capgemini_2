package com.polytech.polytech.repository;

import com.polytech.polytech.entity.ReservationEntity;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repository des réservations : accès à la table "reservation".
 * Les méthodes CRUD sont héritées de JpaRepository.
 */
public interface ReservationRepository extends JpaRepository<ReservationEntity, Long> {
}
