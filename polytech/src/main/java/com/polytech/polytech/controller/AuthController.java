package com.polytech.polytech.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.polytech.polytech.dto.LoginDTO;
import com.polytech.polytech.dto.UtilisateurDTO;
import com.polytech.polytech.service.UtilisateurService;

import jakarta.validation.Valid;

// Controller pour la connexion (TP3 front)
// POST /api/auth/login -> 200 + l'utilisateur, 401 si mauvais identifiants, 400 si un champ est vide
// exemple de JSON : { "username": "jdupont", "password": "test1234" }
@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    private final UtilisateurService utilisateurService;

    public AuthController(UtilisateurService utilisateurService) {
        this.utilisateurService = utilisateurService;
    }

    @PostMapping("/login")
    public ResponseEntity<UtilisateurDTO> login(@Valid @RequestBody LoginDTO login) {
        return ResponseEntity.ok(utilisateurService.login(login));
    }
}
