package com.polytech.polytech.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.polytech.polytech.dto.BoiteDTO;
import com.polytech.polytech.dto.EntityDTOMapper;
import com.polytech.polytech.entity.Boite;
import com.polytech.polytech.entity.Coordonnees;
import com.polytech.polytech.exception.BadRequestException;
import com.polytech.polytech.exception.NotFoundException;
import com.polytech.polytech.repository.BoiteRepository;

// Service des boites (objet métier) : CRUD
@Service
@Transactional
public class BoiteService {

    private final BoiteRepository boiteRepository;
    private final EntityDTOMapper mapper;

    @Autowired
    public BoiteService(BoiteRepository boiteRepository, EntityDTOMapper mapper) {
        this.boiteRepository = boiteRepository;
        this.mapper = mapper;
    }

    public List<BoiteDTO> findAll() {
        return boiteRepository.findAll().stream().map(mapper::toDto).toList();
    }

    public BoiteDTO findById(Long id) {
        return mapper.toDto(getBoite(id));
    }

    public BoiteDTO create(BoiteDTO dto) {
        verifierQuantite(dto.quantite());
        Boite boite = mapper.fromCreate(dto);
        boite.setId(null); // id généré par la base
        majCoordonnees(boite, dto);
        return mapper.toDto(boiteRepository.save(boite));
    }

    public BoiteDTO update(Long id, BoiteDTO dto) {
        Boite existing = getBoite(id);
        verifierQuantite(dto.quantite());

        existing.setNom(dto.nom());
        existing.setQuantite(dto.quantite());
        existing.setDescription(dto.description());
        majCoordonnees(existing, dto);
        // le save est pas obligatoire vu que la classe est @Transactional, mais c'est plus clair
        return mapper.toDto(boiteRepository.save(existing));
    }

    public void delete(Long id) {
        if (!boiteRepository.existsById(id)) {
            throw new NotFoundException("Boite introuvable : " + id);
        }
        boiteRepository.deleteById(id);
    }

    private Boite getBoite(Long id) {
        return boiteRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Boite introuvable : " + id));
    }

    // met a jour (ou crée) les coordonnées GPS de la boite
    // le cascade ALL dans Boite fait que le save de la boite enregistre aussi les coordonnées
    private void majCoordonnees(Boite boite, BoiteDTO dto) {
        if (dto.latitude() == null && dto.longitude() == null) {
            return; // rien envoyé, on garde les anciennes
        }
        if (dto.latitude() == null || dto.longitude() == null) {
            throw new BadRequestException("Il faut la latitude ET la longitude");
        }
        Coordonnees coordonnees = boite.getCoordonnees();
        if (coordonnees == null) {
            coordonnees = new Coordonnees();
            coordonnees.setBoite(boite);
            boite.setCoordonnees(coordonnees);
        }
        coordonnees.setLatitude(dto.latitude());
        coordonnees.setLongitude(dto.longitude());
    }

    // regle metier : pas de quantité negative -> 400
    private void verifierQuantite(Integer quantite) {
        if (quantite != null && quantite < 0) {
            throw new BadRequestException("La quantité ne peut pas etre negative");
        }
    }
}
