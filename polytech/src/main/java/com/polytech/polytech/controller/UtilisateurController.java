package com.polytech.polytech.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.polytech.polytech.dto.CreateUtilisateurDTO;
import com.polytech.polytech.dto.ReservationDTO;
import com.polytech.polytech.dto.UtilisateurDTO;
import com.polytech.polytech.service.ReservationService;
import com.polytech.polytech.service.UtilisateurService;

import jakarta.validation.Valid;

// Controller REST des utilisateurs
// GET    /api/utilisateurs                     -> 200 liste
// GET    /api/utilisateurs/{id}                -> 200 ou 404
// GET    /api/utilisateurs/{id}/reservations   -> 200 ou 404
// POST   /api/utilisateurs                     -> 201 ou 400
// PUT    /api/utilisateurs/{id}                -> 200, 400 ou 404
// DELETE /api/utilisateurs/{id}                -> 204 ou 404
// les erreurs sont gérées dans GlobalExceptionHandler
@RestController
@RequestMapping("/api/utilisateurs")
@CrossOrigin(origins = "*") // pour que le front Angular puisse appeler l'API
public class UtilisateurController {

    private final UtilisateurService utilisateurService;
    private final ReservationService reservationService;

    public UtilisateurController(UtilisateurService utilisateurService, ReservationService reservationService) {
        this.utilisateurService = utilisateurService;
        this.reservationService = reservationService;
    }

    @GetMapping
    public ResponseEntity<List<UtilisateurDTO>> getAll() {
        return ResponseEntity.ok(utilisateurService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UtilisateurDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(utilisateurService.findById(id));
    }

    // les reservations d'un utilisateur (comme /students/{id}/marks dans le TD3)
    @GetMapping("/{id}/reservations")
    public ResponseEntity<List<ReservationDTO>> getReservations(@PathVariable Long id) {
        return ResponseEntity.ok(reservationService.findByUtilisateur(id));
    }

    // @Valid : verifie les annotations du DTO (@NotBlank, @Email...) avant d'appeler le service
    @PostMapping
    public ResponseEntity<UtilisateurDTO> create(@Valid @RequestBody CreateUtilisateurDTO utilisateur) {
        UtilisateurDTO saved = utilisateurService.create(utilisateur);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<UtilisateurDTO> update(@PathVariable Long id,
                                                 @Valid @RequestBody UtilisateurDTO utilisateur) {
        return ResponseEntity.ok(utilisateurService.update(id, utilisateur));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        utilisateurService.delete(id);
        return ResponseEntity.noContent().build(); // 204
    }
}
