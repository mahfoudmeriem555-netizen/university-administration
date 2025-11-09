package com.example.Etudiant_Service.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ResponseEtudiantDTO {
    private Integer idEtudiant;
    private String nom;
    private String prenom;
    private String cne;
    private Integer idFiliere;
    private Filiere filiere;
}
// DTO utilisé pour renvoyer les informations complètes d'un étudiant dans les réponses API.
// Contient les données de l'étudiant et inclut l'objet Filiere associé pour la communication inter-microservices.
// Permet de transmettre à la fois l'identifiant de la filière et ses détails, facilitant l'affichage côté client.
