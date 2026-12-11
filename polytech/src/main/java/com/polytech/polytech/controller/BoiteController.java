package com.polytech.polytech.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.polytech.polytech.dto.BoiteDTO;
import com.polytech.polytech.service.BoiteService;

import jakarta.validation.Valid;

// Controller REST des boites (objet métier)
// GET    /api/boites       -> 200
// GET    /api/boites/{id}  -> 200 ou 404
// POST   /api/boites       -> 201 ou 400
// PUT    /api/boites/{id}  -> 200, 400 ou 404
// DELETE /api/boites/{id}  -> 204, 404 ou 409 si elle a encore des reservations
@RestController
@RequestMapping("/api/boites")
@CrossOrigin(origins = "*")
public class BoiteController {

    private final BoiteService boiteService;

    public BoiteController(BoiteService boiteService) {
        this.boiteService = boiteService;
    }

    @GetMapping
    public ResponseEntity<List<BoiteDTO>> getAll() {
        return ResponseEntity.ok(boiteService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<BoiteDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(boiteService.findById(id));
    }

    @PostMapping
    public ResponseEntity<BoiteDTO> create(@Valid @RequestBody BoiteDTO boite) {
        BoiteDTO saved = boiteService.create(boite);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BoiteDTO> update(@PathVariable Long id, @Valid @RequestBody BoiteDTO boite) {
        return ResponseEntity.ok(boiteService.update(id, boite));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        boiteService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
