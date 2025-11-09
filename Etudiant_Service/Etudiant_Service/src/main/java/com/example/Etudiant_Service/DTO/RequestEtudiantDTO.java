package com.example.Etudiant_Service.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RequestEtudiantDTO {
    private String nom;
    private String prenom;
    private String cne;
    private Integer idFiliere;
}
// DTO utilisé pour recevoir les données d'un étudiant lors d'une requête  création ou mise à jour
// Contient le nom, le prénom, le CNE et l'identifiant de la filière associée.
// Permet de séparer les données entrantes de l'entité Etudiant et de simplifier la communication avec le service.
