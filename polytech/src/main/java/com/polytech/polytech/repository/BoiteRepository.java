package com.polytech.polytech.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.polytech.polytech.entity.Boite;

// le CRUD de base (save, findById, findAll, deleteById...) vient de JpaRepository
@Repository
public interface BoiteRepository extends JpaRepository<Boite, Long> {
}
