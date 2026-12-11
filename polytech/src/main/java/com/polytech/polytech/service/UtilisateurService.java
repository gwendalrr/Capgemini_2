package com.polytech.polytech.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.polytech.polytech.dto.CreateUtilisateurDTO;
import com.polytech.polytech.dto.EntityDTOMapper;
import com.polytech.polytech.dto.LoginDTO;
import com.polytech.polytech.dto.UtilisateurDTO;
import com.polytech.polytech.entity.Utilisateur;
import com.polytech.polytech.exception.BadRequestException;
import com.polytech.polytech.exception.NotFoundException;
import com.polytech.polytech.exception.UnauthorizedException;
import com.polytech.polytech.repository.UtilisateurRepository;

// Service des utilisateurs : CRUD + regles metier (mail et username uniques)
// @Transactional : si une exception est levée pendant une méthode, rien n'est écrit en base
@Service
@Transactional
public class UtilisateurService {

    private final UtilisateurRepository utilisateurRepository;
    private final EntityDTOMapper mapper;

    // injection par constructeur (conseillé dans le CM2)
    @Autowired
    public UtilisateurService(UtilisateurRepository utilisateurRepository, EntityDTOMapper mapper) {
        this.utilisateurRepository = utilisateurRepository;
        this.mapper = mapper;
    }

    // la conversion en DTO est faite ici et pas dans le controller,
    // comme ça on est encore dans la transaction
    public List<UtilisateurDTO> findAll() {
        return utilisateurRepository.findAll().stream().map(mapper::toDto).toList();
    }

    public UtilisateurDTO findById(Long id) {
        return mapper.toDto(getUtilisateur(id));
    }

    public UtilisateurDTO create(CreateUtilisateurDTO dto) {
        // le format (champs vides, mail...) est déjà verifié par @Valid dans le controller
        // ici on verifie que le mail et le username sont pas déjà pris
        utilisateurRepository.findByMail(dto.mail())
                .ifPresent(existing -> {
                    throw new BadRequestException("Ce mail est déjà utilisé : " + dto.mail());
                });
        utilisateurRepository.findByUsername(dto.username())
                .ifPresent(existing -> {
                    throw new BadRequestException("Ce username est déjà utilisé : " + dto.username());
                });

        Utilisateur utilisateur = mapper.fromCreate(dto);
        utilisateur.setId(null); // la base génère l'id (auto increment)
        return mapper.toDto(utilisateurRepository.save(utilisateur));
    }

    public UtilisateurDTO update(Long id, UtilisateurDTO dto) {
        Utilisateur existing = getUtilisateur(id);

        // meme verif qu'a la création mais on ignore l'utilisateur lui meme
        utilisateurRepository.findByMail(dto.mail())
                .filter(autre -> !autre.getId().equals(id))
                .ifPresent(autre -> {
                    throw new BadRequestException("Ce mail est déjà utilisé : " + dto.mail());
                });
        utilisateurRepository.findByUsername(dto.username())
                .filter(autre -> !autre.getId().equals(id))
                .ifPresent(autre -> {
                    throw new BadRequestException("Ce username est déjà utilisé : " + dto.username());
                });

        // on modifie pas le password ici
        existing.setNom(dto.nom());
        existing.setPrenom(dto.prenom());
        existing.setMail(dto.mail());
        existing.setUsername(dto.username());
        return mapper.toDto(utilisateurRepository.save(existing));
    }

    public void delete(Long id) {
        if (!utilisateurRepository.existsById(id)) {
            throw new NotFoundException("Utilisateur introuvable : " + id);
        }
        utilisateurRepository.deleteById(id);
    }

    // connexion (TP3 front) : on cherche l'utilisateur par son username et on compare le mot de passe
    // le mdp est en clair dans la base pour l'instant (pas de hash, c'est un TP)
    // meme message si le username ou le mdp est faux, comme ça on dit pas lequel est bon
    public UtilisateurDTO login(LoginDTO dto) {
        Utilisateur utilisateur = utilisateurRepository.findByUsername(dto.username())
                .filter(u -> u.getPassword().equals(dto.password()))
                .orElseThrow(() -> new UnauthorizedException("Username ou mot de passe incorrect"));
        return mapper.toDto(utilisateur);
    }

    // récupère l'entité ou leve une NotFoundException (-> 404)
    private Utilisateur getUtilisateur(Long id) {
        return utilisateurRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Utilisateur introuvable : " + id));
    }
}
