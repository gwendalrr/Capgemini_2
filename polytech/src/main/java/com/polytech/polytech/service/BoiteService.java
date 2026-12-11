package com.polytech.polytech.service;

import com.polytech.polytech.dto.BoiteDTO;
import com.polytech.polytech.dto.BoiteMapper;
import com.polytech.polytech.entity.BoiteEntity;
import com.polytech.polytech.exception.BadRequestException;
import com.polytech.polytech.exception.NotFoundException;
import com.polytech.polytech.repository.BoiteRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service des boîtes (objet métier) : opérations CRUD + règles métier.
 * Il reçoit et renvoie des DTO, et utilise le mapper pour passer DTO <-> Entity.
 */
@Service        // Composant Spring contenant la logique métier.
@Transactional  // Chaque méthode est une transaction : annulée si une exception est levée.
public class BoiteService {

    private final BoiteRepository boiteRepository;

    // Injection par constructeur : Spring fournit le repository.
    public BoiteService(BoiteRepository boiteRepository) {
        this.boiteRepository = boiteRepository;
    }

    // READ (liste) : toutes les boîtes, converties en DTO.
    public List<BoiteDTO> getAll() {
        return boiteRepository.findAll()
                .stream()
                .map(BoiteMapper::toDTO)
                .toList();
    }

    // READ (unitaire) : une boîte par son id, ou NotFoundException si elle n'existe pas.
    public BoiteDTO getById(Long id) {
        BoiteEntity entity = boiteRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Boîte introuvable avec l'id : " + id));
        return BoiteMapper.toDTO(entity);
    }

    // CREATE : crée une boîte.
    public BoiteDTO create(BoiteDTO dto) {
        verifierQuantite(dto);
        BoiteEntity entity = BoiteMapper.toEntity(dto);
        entity.setId(null); // L'id est généré par la base.
        BoiteEntity saved = boiteRepository.save(entity); // INSERT
        return BoiteMapper.toDTO(saved);
    }

    // UPDATE : modifie une boîte existante (NotFoundException si l'id n'existe pas).
    public BoiteDTO update(Long id, BoiteDTO dto) {
        BoiteEntity existing = boiteRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Boîte introuvable avec l'id : " + id));
        verifierQuantite(dto); // [TP 3] même règle qu'à la création
        existing.setNom(dto.nom());
        existing.setQuantite(dto.quantite());
        existing.setDescription(dto.description());
        BoiteEntity updated = boiteRepository.save(existing); // UPDATE
        return BoiteMapper.toDTO(updated);
    }

    // DELETE : supprime une boîte (NotFoundException si l'id n'existe pas).
    public void delete(Long id) {
        if (!boiteRepository.existsById(id)) {
            throw new NotFoundException("Boîte introuvable avec l'id : " + id);
        }
        boiteRepository.deleteById(id);
    }

    // [TP 3] Règle métier commune à create et update :
    // le corps de la requête est obligatoire et la quantité ne peut pas être négative.
    // Une règle non respectée lève une BadRequestException (-> HTTP 400).
    private void verifierQuantite(BoiteDTO dto) {
        if (dto == null) {
            throw new BadRequestException("Les données de la boîte sont obligatoires");
        }
        if (dto.quantite() != null && dto.quantite() < 0) {
            throw new BadRequestException("La quantité ne peut pas être négative");
        }
    }
}
