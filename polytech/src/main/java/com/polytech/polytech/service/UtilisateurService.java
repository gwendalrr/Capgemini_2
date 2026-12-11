package com.polytech.polytech.service;

import com.polytech.polytech.dto.UtilisateurDTO;
import com.polytech.polytech.dto.UtilisateurMapper;
import com.polytech.polytech.entity.UtilisateurEntity;
import com.polytech.polytech.exception.BadRequestException;
import com.polytech.polytech.exception.NotFoundException;
import com.polytech.polytech.repository.UtilisateurRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service des utilisateurs : contient la logique métier (CRUD + règles de validation).
 *
 * Circuit : Controller (TP 3) -> Service -> Mapper (DTO <-> Entity) -> Repository -> base.
 * Le service reçoit et renvoie des DTO ; il ne manipule les entités qu'en interne.
 */
@Service        // Spring crée une instance unique de cette classe et peut l'injecter ailleurs.
@Transactional  // Chaque méthode s'exécute dans une transaction : en cas d'exception, tout est annulé.
public class UtilisateurService {

    // Repository utilisé pour accéder à la table "utilisateur".
    private final UtilisateurRepository utilisateurRepository;

    // Injection par constructeur : Spring fournit automatiquement le repository.
    public UtilisateurService(UtilisateurRepository utilisateurRepository) {
        this.utilisateurRepository = utilisateurRepository;
    }

    // READ (liste) : récupère tous les utilisateurs et les convertit en DTO.
    public List<UtilisateurDTO> getAll() {
        return utilisateurRepository.findAll()
                .stream()
                .map(UtilisateurMapper::toDTO)
                .toList();
    }

    // READ (unitaire) : récupère un utilisateur par son id.
    // findById renvoie un Optional ; s'il est vide, on lève une NotFoundException (-> 404).
    public UtilisateurDTO getById(Long id) {
        UtilisateurEntity entity = utilisateurRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Utilisateur introuvable avec l'id : " + id));
        return UtilisateurMapper.toDTO(entity);
    }

    // CREATE : crée un nouvel utilisateur après avoir vérifié les règles métier.
    // Le mot de passe est passé à part car il n'est volontairement pas dans le DTO.
    public UtilisateurDTO create(UtilisateurDTO dto, String rawPassword) {
        // 1) Vérification du format des données.
        verifierFormat(dto);
        // 2) Vérification de la cohérence : mail et username doivent être uniques.
        if (utilisateurRepository.existsByMail(dto.mail())) {
            throw new BadRequestException("Ce mail est déjà utilisé : " + dto.mail());
        }
        if (utilisateurRepository.existsByUsername(dto.username())) {
            throw new BadRequestException("Ce username est déjà utilisé : " + dto.username());
        }

        UtilisateurEntity entity = UtilisateurMapper.toEntity(dto);
        entity.setId(null); // On force l'id à null : c'est la base qui le génère.
        entity.setPassword(rawPassword != null ? rawPassword : "changeme");
        UtilisateurEntity saved = utilisateurRepository.save(entity); // INSERT en base
        return UtilisateurMapper.toDTO(saved);
    }

    // UPDATE : met à jour un utilisateur existant.
    public UtilisateurDTO update(Long id, UtilisateurDTO dto) {
        UtilisateurEntity existing = utilisateurRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Utilisateur introuvable avec l'id : " + id));

        verifierFormat(dto);
        // Unicité : on vérifie qu'aucun AUTRE utilisateur (id différent) n'a déjà ce mail / username.
        if (utilisateurRepository.existsByMailAndIdNot(dto.mail(), id)) {
            throw new BadRequestException("Ce mail est déjà utilisé : " + dto.mail());
        }
        if (utilisateurRepository.existsByUsernameAndIdNot(dto.username(), id)) {
            throw new BadRequestException("Ce username est déjà utilisé : " + dto.username());
        }

        existing.setNom(dto.nom());
        existing.setPrenom(dto.prenom());
        existing.setMail(dto.mail());
        existing.setUsername(dto.username());
        UtilisateurEntity updated = utilisateurRepository.save(existing); // UPDATE en base
        return UtilisateurMapper.toDTO(updated);
    }

    // DELETE : supprime un utilisateur, ou lève une NotFoundException s'il n'existe pas.
    public void delete(Long id) {
        if (!utilisateurRepository.existsById(id)) {
            throw new NotFoundException("Utilisateur introuvable avec l'id : " + id);
        }
        utilisateurRepository.deleteById(id);
    }

    /**
     * Règles de format communes à la création et à la mise à jour :
     *  - nom, prénom, mail et username sont obligatoires (ni null, ni vides) ;
     *  - le mail doit contenir un "@".
     */
    private void verifierFormat(UtilisateurDTO dto) {
        if (dto == null) {
            throw new BadRequestException("Les données de l'utilisateur sont obligatoires");
        }
        verifierObligatoire(dto.nom(), "nom");
        verifierObligatoire(dto.prenom(), "prénom");
        verifierObligatoire(dto.mail(), "mail");
        verifierObligatoire(dto.username(), "username");
        if (!dto.mail().contains("@")) {
            throw new BadRequestException("Le mail n'est pas valide : " + dto.mail());
        }
    }

    // Lève une exception si le champ est null ou ne contient que des espaces.
    private void verifierObligatoire(String valeur, String nomChamp) {
        if (valeur == null || valeur.isBlank()) {
            throw new BadRequestException("Le champ " + nomChamp + " est obligatoire");
        }
    }
}
