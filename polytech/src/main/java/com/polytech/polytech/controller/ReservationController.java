package com.polytech.polytech.controller;

import com.polytech.polytech.dto.ReservationDTO;
import com.polytech.polytech.service.ReservationService;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controller REST des réservations (TP 3).
 * Pas exigé par le sujet (qui demande utilisateurs + objet métier), mais l'application
 * doit permettre de créer, modifier, supprimer et consulter des réservations : le front
 * Angular en aura besoin.
 *
 * | Verbe  | URL                    | Action                   | Code succès    |
 * |--------|------------------------|--------------------------|----------------|
 * | GET    | /api/reservations      | liste des réservations   | 200 OK         |
 * | GET    | /api/reservations/{id} | une réservation          | 200 OK         |
 * | POST   | /api/reservations      | créer une réservation    | 201 Created    |
 * | PUT    | /api/reservations/{id} | modifier une réservation | 200 OK         |
 * | DELETE | /api/reservations/{id} | supprimer une réservation| 204 No Content |
 *
 * Exemple de JSON pour POST :
 * { "utilisateurId": 1, "boiteId": 2, "reservation": 1,
 *   "dateDebut": "2026-12-03T10:00:00", "dateFin": "2026-12-05T18:00:00" }
 */
@RestController
@RequestMapping("/api/reservations")
public class ReservationController {

    private final ReservationService reservationService;

    // Injection par constructeur du service.
    public ReservationController(ReservationService reservationService) {
        this.reservationService = reservationService;
    }

    // GET /api/reservations -> 200 + toutes les réservations.
    @GetMapping
    public ResponseEntity<List<ReservationDTO>> getAll() {
        return ResponseEntity.ok(reservationService.getAll());
    }

    // GET /api/reservations/4 -> 200 + la réservation 4, ou 404.
    @GetMapping("/{id}")
    public ResponseEntity<ReservationDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(reservationService.getById(id));
    }

    // POST /api/reservations + JSON -> 201 + la réservation créée.
    // 400 si les dates sont incohérentes ou les ids manquants, 404 si l'utilisateur ou la boîte n'existe pas.
    @PostMapping
    public ResponseEntity<ReservationDTO> create(@RequestBody ReservationDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(reservationService.create(dto));
    }

    // PUT /api/reservations/4 + JSON -> 200 + la réservation modifiée.
    @PutMapping("/{id}")
    public ResponseEntity<ReservationDTO> update(@PathVariable Long id, @RequestBody ReservationDTO dto) {
        return ResponseEntity.ok(reservationService.update(id, dto));
    }

    // DELETE /api/reservations/4 -> 204, ou 404 si elle n'existe pas.
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        reservationService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
