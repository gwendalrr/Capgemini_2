package com.polytech.polytech.dto;

import java.time.LocalDateTime;

// corps JSON renvoyé quand il y a une erreur (404, 400...)
// ex : { "status": 404, "erreur": "Not Found", "message": "Boite introuvable : 99", "date": "..." }
public record ErreurDTO(
        int status,
        String erreur,
        String message,
        LocalDateTime date
) {}
