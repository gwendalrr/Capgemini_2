package com.polytech.polytech.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.polytech.polytech.dto.EntityDTOMapper;
import com.polytech.polytech.dto.ReservationDTO;
import com.polytech.polytech.entity.Boite;
import com.polytech.polytech.entity.Reservation;
import com.polytech.polytech.entity.Utilisateur;
import com.polytech.polytech.exception.BadRequestException;
import com.polytech.polytech.exception.NotFoundException;
import com.polytech.polytech.repository.BoiteRepository;
import com.polytech.polytech.repository.ReservationRepository;
import com.polytech.polytech.repository.UtilisateurRepository;

// Service des reservations
// il a besoin de 3 repositories car une reservation relie un utilisateur et une boite
@Service
@Transactional
public class ReservationService {

    private final ReservationRepository reservationRepository;
    private final UtilisateurRepository utilisateurRepository;
    private final BoiteRepository boiteRepository;
    private final EntityDTOMapper mapper;

    @Autowired
    public ReservationService(ReservationRepository reservationRepository,
                              UtilisateurRepository utilisateurRepository,
                              BoiteRepository boiteRepository,
                              EntityDTOMapper mapper) {
        this.reservationRepository = reservationRepository;
        this.utilisateurRepository = utilisateurRepository;
        this.boiteRepository = boiteRepository;
        this.mapper = mapper;
    }

    public List<ReservationDTO> findAll() {
        return reservationRepository.findAll().stream().map(mapper::toDto).toList();
    }

    public ReservationDTO findById(Long id) {
        return mapper.toDto(getReservation(id));
    }

    // reservations d'un utilisateur (404 si l'utilisateur existe pas)
    public List<ReservationDTO> findByUtilisateur(Long utilisateurId) {
        if (!utilisateurRepository.existsById(utilisateurId)) {
            throw new NotFoundException("Utilisateur introuvable : " + utilisateurId);
        }
        return reservationRepository.findByUtilisateurId(utilisateurId).stream().map(mapper::toDto).toList();
    }

    public ReservationDTO create(ReservationDTO dto) {
        verifierDates(dto);
        // l'utilisateur et la boite doivent exister en base
        Utilisateur utilisateur = getUtilisateur(dto.utilisateurId());
        Boite boite = getBoite(dto.boiteId());

        Reservation reservation = mapper.fromCreate(dto, utilisateur, boite);
        reservation.setId(null);
        return mapper.toDto(reservationRepository.save(reservation));
    }

    public ReservationDTO update(Long id, ReservationDTO dto) {
        Reservation existing = getReservation(id);
        verifierDates(dto);

        existing.setUtilisateur(getUtilisateur(dto.utilisateurId()));
        existing.setBoite(getBoite(dto.boiteId()));
        existing.setReservation(dto.reservation());
        existing.setDateDebut(dto.dateDebut());
        existing.setDateFin(dto.dateFin());
        return mapper.toDto(reservationRepository.save(existing));
    }

    public void delete(Long id) {
        if (!reservationRepository.existsById(id)) {
            throw new NotFoundException("Reservation introuvable : " + id);
        }
        reservationRepository.deleteById(id);
    }

    private Reservation getReservation(Long id) {
        return reservationRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Reservation introuvable : " + id));
    }

    private Utilisateur getUtilisateur(Long id) {
        return utilisateurRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Utilisateur introuvable : " + id));
    }

    private Boite getBoite(Long id) {
        return boiteRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Boite introuvable : " + id));
    }

    // regle metier : la date de fin doit etre apres la date de debut
    private void verifierDates(ReservationDTO dto) {
        if (dto.dateFin().isBefore(dto.dateDebut())) {
            throw new BadRequestException("La date de fin doit etre apres la date de debut");
        }
    }
}
