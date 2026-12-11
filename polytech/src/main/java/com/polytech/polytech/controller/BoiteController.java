package com.polytech.polytech.controller;

import com.polytech.polytech.dto.BoiteDTO;
import com.polytech.polytech.service.BoiteService;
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
 * Controller REST des boîtes, l'objet métier du projet (TP 3).
 * Même principe que UtilisateurController : il reçoit la requête HTTP, appelle BoiteService
 * et renvoie une ResponseEntity contenant un BoiteDTO ou une liste de BoiteDTO.
 *
 * | Verbe  | URL              | Action             | Code succès    |
 * |--------|------------------|--------------------|----------------|
 * | GET    | /api/boites      | liste des boîtes   | 200 OK         |
 * | GET    | /api/boites/{id} | une boîte          | 200 OK         |
 * | POST   | /api/boites      | créer une boîte    | 201 Created    |
 * | PUT    | /api/boites/{id} | modifier une boîte | 200 OK         |
 * | DELETE | /api/boites/{id} | supprimer une boîte| 204 No Content |
 */
@RestController
@RequestMapping("/api/boites")
public class BoiteController {

    private final BoiteService boiteService;

    // Injection par constructeur du service.
    public BoiteController(BoiteService boiteService) {
        this.boiteService = boiteService;
    }

    // GET /api/boites -> 200 + toutes les boîtes.
    @GetMapping
    public ResponseEntity<List<BoiteDTO>> getAll() {
        return ResponseEntity.ok(boiteService.getAll());
    }

    // GET /api/boites/3 -> 200 + la boîte 3, ou 404.
    @GetMapping("/{id}")
    public ResponseEntity<BoiteDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(boiteService.getById(id));
    }

    // POST /api/boites + JSON -> 201 + la boîte créée, ou 400 si la quantité est négative.
    @PostMapping
    public ResponseEntity<BoiteDTO> create(@RequestBody BoiteDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(boiteService.create(dto));
    }

    // PUT /api/boites/3 + JSON -> 200 + la boîte modifiée (404 / 400 si erreur).
    @PutMapping("/{id}")
    public ResponseEntity<BoiteDTO> update(@PathVariable Long id, @RequestBody BoiteDTO dto) {
        return ResponseEntity.ok(boiteService.update(id, dto));
    }

    // DELETE /api/boites/3 -> 204, 404 si elle n'existe pas,
    // ou 409 si elle a encore des réservations (contrainte de clé étrangère).
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        boiteService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
