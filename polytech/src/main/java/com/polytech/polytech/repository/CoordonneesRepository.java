package com.polytech.polytech.repository;

import com.polytech.polytech.entity.CoordonneesEntity;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repository des coordonnées GPS : accès à la table "coordonnees".
 * Les méthodes CRUD sont héritées de JpaRepository.
 */
public interface CoordonneesRepository extends JpaRepository<CoordonneesEntity, Long> {
}
