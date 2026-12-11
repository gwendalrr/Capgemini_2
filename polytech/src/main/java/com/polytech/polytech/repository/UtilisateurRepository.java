package com.polytech.polytech.repository;

import com.polytech.polytech.entity.UtilisateurEntity;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repository des utilisateurs : c'est lui qui lit et écrit dans la table "utilisateur".
 *
 * En héritant de JpaRepository<UtilisateurEntity, Long> (entité gérée, type de son id),
 * on obtient gratuitement les méthodes CRUD : save, findById, findAll, existsById, deleteById...
 * Spring génère l'implémentation tout seul, on n'écrit aucune requête SQL.
 */
public interface UtilisateurRepository extends JpaRepository<UtilisateurEntity, Long> {

    // Spring Data crée la requête SQL à partir du NOM de la méthode :
    // "existsByMail" => SELECT ... WHERE mail = ? ; renvoie true si au moins une ligne existe.
    // Sert au contrôle d'unicité lors de la création d'un utilisateur.
    boolean existsByMail(String mail);

    boolean existsByUsername(String username);

    // Variante pour la mise à jour : "existe-t-il un AUTRE utilisateur (id différent) avec ce mail ?"
    // => WHERE mail = ? AND id <> ? ; ainsi l'utilisateur peut garder son propre mail.
    boolean existsByMailAndIdNot(String mail, Long id);

    boolean existsByUsernameAndIdNot(String username, Long id);
}
