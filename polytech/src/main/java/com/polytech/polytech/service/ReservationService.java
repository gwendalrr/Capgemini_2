package com.polytech.polytech.service;

import com.polytech.polytech.dto.ReservationDTO;
import com.polytech.polytech.dto.ReservationMapper;
import com.polytech.polytech.entity.BoiteEntity;
import com.polytech.polytech.entity.ReservationEntity;
import com.polytech.polytech.entity.UtilisateurEntity;
import com.polytech.polytech.exception.BadRequestException;
import com.polytech.polytech.exception.NotFoundException;
import com.polytech.polytech.repository.BoiteRepository;
import com.polytech.polytech.repository.ReservationRepository;
import com.polytech.polytech.repository.UtilisateurRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service des réservations : opérations CRUD + règles métier.
 * Il a besoin de 3 repositories, car une réservation relie un utilisateur et une boîte.
 */
@Service
@Transactional
public class ReservationService {

    private final ReservationRepository reservationRepository;
    private final UtilisateurRepository utilisateurRepository;
    private final BoiteRepository boiteRepository;

    // Injection par constructeur des 3 repositories.
    public ReservationService(
            ReservationRepository reservationRepository,
            UtilisateurRepository utilisateurRepository,
            BoiteRepository boiteRepository
    ) {
        this.reservationRepository = reservationRepository;
        this.utilisateurRepository = utilisateurRepository;
        this.boiteRepository = boiteRepository;
    }

    // READ (liste) : toutes les réservations, converties en DTO.
    public List<ReservationDTO> getAll() {
        return reservationRepository.findAll()
                .stream()
                .map(ReservationMapper::toDTO)
                .toList();
    }

    // READ (unitaire) : une réservation par son id, ou NotFoundException.
    public ReservationDTO getById(Long id) {
        ReservationEntity entity = reservationRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Réservation introuvable avec l'id : " + id));
        return ReservationMapper.toDTO(entity);
    }

    // CREATE : crée une réservation.
    public ReservationDTO create(ReservationDTO dto) {
        // [TP 3] Format : l'utilisateur et la boîte sont obligatoires pour réserver.
        if (dto == null || dto.utilisateurId() == null || dto.boiteId() == null) {
            throw new BadRequestException("utilisateurId et boiteId sont obligatoires");
        }
        // Règle métier : la date de fin ne peut pas être avant la date de début.
        if (dto.dateDebut() != null && dto.dateFin() != null && dto.dateFin().isBefore(dto.dateDebut())) {
            throw new BadRequestException("La date de fin doit être postérieure à la date de début");
        }
        // Cohérence : l'utilisateur et la boîte doivent exister en base.
        UtilisateurEntity utilisateur = utilisateurRepository.findById(dto.utilisateurId())
                .orElseThrow(() -> new NotFoundException("Utilisateur introuvable avec l'id : " + dto.utilisateurId()));
        BoiteEntity boite = boiteRepository.findById(dto.boiteId())
                .orElseThrow(() -> new NotFoundException("Boîte introuvable avec l'id : " + dto.boiteId()));

        // Conversion DTO -> Entity, avec l'utilisateur et la boîte chargés depuis la base.
        ReservationEntity entity = ReservationMapper.toEntity(dto, utilisateur, boite);
        entity.setId(null); // L'id est généré par la base.
        ReservationEntity saved = reservationRepository.save(entity); // INSERT
        return ReservationMapper.toDTO(saved);
    }

    // UPDATE : modifie une réservation existante.
    public ReservationDTO update(Long id, ReservationDTO dto) {
        ReservationEntity existing = reservationRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Réservation introuvable avec l'id : " + id));
        // Même règle sur les dates qu'à la création.
        if (dto.dateDebut() != null && dto.dateFin() != null && dto.dateFin().isBefore(dto.dateDebut())) {
            throw new BadRequestException("La date de fin doit être postérieure à la date de début");
        }
        // Si un nouvel utilisateur est fourni, on vérifie qu'il existe avant de l'associer.
        if (dto.utilisateurId() != null) {
            UtilisateurEntity utilisateur = utilisateurRepository.findById(dto.utilisateurId())
                    .orElseThrow(() -> new NotFoundException("Utilisateur introuvable avec l'id : " + dto.utilisateurId()));
            existing.setUtilisateur(utilisateur);
        }
        // Idem pour la boîte.
        if (dto.boiteId() != null) {
            BoiteEntity boite = boiteRepository.findById(dto.boiteId())
                    .orElseThrow(() -> new NotFoundException("Boîte introuvable avec l'id : " + dto.boiteId()));
            existing.setBoite(boite);
        }
        existing.setReservation(dto.reservation());
        existing.setDateDebut(dto.dateDebut());
        existing.setDateFin(dto.dateFin());
        ReservationEntity updated = reservationRepository.save(existing); // UPDATE
        return ReservationMapper.toDTO(updated);
    }

    // DELETE : supprime une réservation (NotFoundException si l'id n'existe pas).
    public void delete(Long id) {
        if (!reservationRepository.existsById(id)) {
            throw new NotFoundException("Réservation introuvable avec l'id : " + id);
        }
        reservationRepository.deleteById(id);
    }
}
