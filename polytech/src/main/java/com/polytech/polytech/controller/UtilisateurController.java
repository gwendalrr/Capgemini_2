package com.polytech.polytech.controller;

import com.polytech.polytech.dto.UtilisateurCreationDTO;
import com.polytech.polytech.dto.UtilisateurDTO;
import com.polytech.polytech.service.UtilisateurService;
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
 * Controller REST des utilisateurs (TP 3) : la "porte d'entrée" HTTP vers UtilisateurService.
 *
 * @RestController = @Controller + @ResponseBody : chaque méthode renvoie des données
 * (converties automatiquement en JSON), pas une page HTML.
 * @RequestMapping("/api/utilisateurs") : toutes les routes de cette classe commencent par ce chemin.
 *
 * Le controller ne contient AUCUNE logique métier : il reçoit la requête, appelle le service,
 * et emballe le résultat dans une ResponseEntity (corps + code HTTP).
 * Les erreurs (404, 400...) sont gérées par GlobalExceptionHandler.
 *
 * | Verbe  | URL                     | Action                       | Code succès    |
 * |--------|-------------------------|------------------------------|----------------|
 * | GET    | /api/utilisateurs       | liste de tous les utilisateurs | 200 OK       |
 * | GET    | /api/utilisateurs/{id}  | un utilisateur               | 200 OK         |
 * | POST   | /api/utilisateurs       | créer un utilisateur         | 201 Created    |
 * | PUT    | /api/utilisateurs/{id}  | modifier un utilisateur      | 200 OK         |
 * | DELETE | /api/utilisateurs/{id}  | supprimer un utilisateur     | 204 No Content |
 */
@RestController
@RequestMapping("/api/utilisateurs")
public class UtilisateurController {

    private final UtilisateurService utilisateurService;

    // Injection par constructeur : Spring fournit le service (créé grâce à @Service).
    public UtilisateurController(UtilisateurService utilisateurService) {
        this.utilisateurService = utilisateurService;
    }

    // GET /api/utilisateurs -> 200 + la liste des utilisateurs en JSON.
    @GetMapping
    public ResponseEntity<List<UtilisateurDTO>> getAll() {
        return ResponseEntity.ok(utilisateurService.getAll());
    }

    // GET /api/utilisateurs/5 -> 200 + l'utilisateur 5, ou 404 s'il n'existe pas.
    // @PathVariable : récupère le {id} de l'URL et le convertit en Long.
    @GetMapping("/{id}")
    public ResponseEntity<UtilisateurDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(utilisateurService.getById(id));
    }

    // POST /api/utilisateurs avec un JSON dans le corps -> 201 + l'utilisateur créé (avec son id).
    // @RequestBody : Spring convertit le JSON reçu en UtilisateurCreationDTO.
    @PostMapping
    public ResponseEntity<UtilisateurDTO> create(@RequestBody UtilisateurCreationDTO dto) {
        UtilisateurDTO cree = utilisateurService.create(dto.versUtilisateurDTO(), dto.password());
        return ResponseEntity.status(HttpStatus.CREATED).body(cree);
    }

    // PUT /api/utilisateurs/5 avec un JSON -> 200 + l'utilisateur modifié (404 / 400 si erreur).
    @PutMapping("/{id}")
    public ResponseEntity<UtilisateurDTO> update(@PathVariable Long id, @RequestBody UtilisateurDTO dto) {
        return ResponseEntity.ok(utilisateurService.update(id, dto));
    }

    // DELETE /api/utilisateurs/5 -> 204 (succès, pas de corps), ou 404 s'il n'existe pas.
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        utilisateurService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
