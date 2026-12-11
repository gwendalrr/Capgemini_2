package com.polytech.polytech.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.polytech.polytech.dto.ReservationDTO;
import com.polytech.polytech.service.ReservationService;

import jakarta.validation.Valid;

// Controller REST des reservations (pour le front : créer / modifier / supprimer des reservations)
// exemple de JSON pour le POST :
// { "utilisateurId": 1, "boiteId": 2, "reservation": 1,
//   "dateDebut": "2026-12-03T10:00:00", "dateFin": "2026-12-05T18:00:00" }
@RestController
@RequestMapping("/api/reservations")
@CrossOrigin(origins = "*")
public class ReservationController {

    private final ReservationService reservationService;

    public ReservationController(ReservationService reservationService) {
        this.reservationService = reservationService;
    }

    @GetMapping
    public ResponseEntity<List<ReservationDTO>> getAll() {
        return ResponseEntity.ok(reservationService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ReservationDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(reservationService.findById(id));
    }

    // 400 si dates incohérentes, 404 si l'utilisateur ou la boite existe pas
    @PostMapping
    public ResponseEntity<ReservationDTO> create(@Valid @RequestBody ReservationDTO reservation) {
        ReservationDTO saved = reservationService.create(reservation);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ReservationDTO> update(@PathVariable Long id,
                                                 @Valid @RequestBody ReservationDTO reservation) {
        return ResponseEntity.ok(reservationService.update(id, reservation));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        reservationService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
