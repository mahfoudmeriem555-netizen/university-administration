package com.example.filiere_service.DTO;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
// DTO pour renvoyer les données d'une filière au client
// Contient également l'idFiliere généré par la base de données
public class ResponseFiliereDTO {
    private Integer idFiliere;
    private String code;
    private String libelle;
}

