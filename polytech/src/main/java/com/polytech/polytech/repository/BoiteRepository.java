package com.polytech.polytech.repository;

import com.polytech.polytech.entity.BoiteEntity;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repository des boîtes (l'objet métier du projet) : accès à la table "boite".
 *
 * JpaRepository<BoiteEntity, Long> fournit déjà toutes les opérations CRUD
 * (save, findById, findAll, existsById, deleteById...). Spring génère l'implémentation.
 */
public interface BoiteRepository extends JpaRepository<BoiteEntity, Long> {
}
