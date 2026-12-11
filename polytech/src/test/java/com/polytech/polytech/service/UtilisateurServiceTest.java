package com.polytech.polytech.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

import com.polytech.polytech.dto.CreateUtilisateurDTO;
import com.polytech.polytech.dto.EntityDTOMapper;
import com.polytech.polytech.dto.LoginDTO;
import com.polytech.polytech.dto.UtilisateurDTO;
import com.polytech.polytech.entity.Utilisateur;
import com.polytech.polytech.exception.BadRequestException;
import com.polytech.polytech.exception.NotFoundException;
import com.polytech.polytech.exception.UnauthorizedException;
import com.polytech.polytech.repository.UtilisateurRepository;

// Test unitaire du service avec Mockito (comme dans le CM3)
// le repository est mocké donc pas besoin de la base MariaDB pour lancer ces tests
@ExtendWith(MockitoExtension.class)
class UtilisateurServiceTest {

    @Mock
    private UtilisateurRepository utilisateurRepository;

    // vrai mapper (pas de mock), il fait juste des conversions
    @Spy
    private EntityDTOMapper mapper = new EntityDTOMapper();

    @InjectMocks
    private UtilisateurService utilisateurService;

    @Test
    void create_ValidData_ShouldSaveUser() {
        CreateUtilisateurDTO dto = new CreateUtilisateurDTO("Dupont", "Lea", "lea@mail.fr", "lea", "secret");
        Utilisateur saved = new Utilisateur("Dupont", "Lea", "lea@mail.fr", "lea");
        saved.setId(1L);

        when(utilisateurRepository.findByMail("lea@mail.fr")).thenReturn(Optional.empty());
        when(utilisateurRepository.findByUsername("lea")).thenReturn(Optional.empty());
        when(utilisateurRepository.save(any(Utilisateur.class))).thenReturn(saved);

        UtilisateurDTO result = utilisateurService.create(dto);

        assertEquals(1L, result.id());
        assertEquals("lea@mail.fr", result.mail());
    }

    @Test
    void create_ExistingMail_ShouldThrowException() {
        CreateUtilisateurDTO dto = new CreateUtilisateurDTO("Dupont", "Lea", "lea@mail.fr", "lea", "secret");
        when(utilisateurRepository.findByMail("lea@mail.fr"))
                .thenReturn(Optional.of(new Utilisateur()));

        assertThrows(BadRequestException.class, () -> utilisateurService.create(dto));
        // rien ne doit etre enregistré
        verify(utilisateurRepository, never()).save(any(Utilisateur.class));
    }

    @Test
    void findById_UnknownId_ShouldThrowNotFound() {
        when(utilisateurRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(NotFoundException.class, () -> utilisateurService.findById(99L));
    }

    // ----- connexion (TP3 front) -----

    @Test
    void login_GoodPassword_ShouldReturnUser() {
        Utilisateur u = new Utilisateur("Dupont", "Lea", "lea@mail.fr", "lea");
        u.setId(1L);
        u.setPassword("secret");
        when(utilisateurRepository.findByUsername("lea")).thenReturn(Optional.of(u));

        UtilisateurDTO result = utilisateurService.login(new LoginDTO("lea", "secret"));

        assertEquals("lea@mail.fr", result.mail());
    }

    @Test
    void login_BadPassword_ShouldThrowUnauthorized() {
        Utilisateur u = new Utilisateur("Dupont", "Lea", "lea@mail.fr", "lea");
        u.setPassword("secret");
        when(utilisateurRepository.findByUsername("lea")).thenReturn(Optional.of(u));

        assertThrows(UnauthorizedException.class,
                () -> utilisateurService.login(new LoginDTO("lea", "mauvais")));
    }
}
