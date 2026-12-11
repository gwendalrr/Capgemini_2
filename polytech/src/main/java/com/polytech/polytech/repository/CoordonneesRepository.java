package com.polytech.polytech.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.polytech.polytech.entity.Coordonnees;

@Repository
public interface CoordonneesRepository extends JpaRepository<Coordonnees, Long> {
}
