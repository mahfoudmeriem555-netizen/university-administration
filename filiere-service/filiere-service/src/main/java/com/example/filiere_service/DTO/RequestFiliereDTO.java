package com.example.filiere_service.DTO;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
// DTO pour recevoir les données d'une filière depuis le client
// Contient uniquement les champs nécessaires à la création
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class RequestFiliereDTO {
    private String code;
    private String libelle;
}

