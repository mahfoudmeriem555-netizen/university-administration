package com.example.Etudiant_Service.DTO;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Filiere {
    private Integer idFiliere;
    private String code;
    private String libelle;
}

// DTO représentant une filière pour l'échange de données entre microservices.
// Contient l'identifiant, le code et le libellé de la filière.
// Utilisé pour récupérer et transférer les informations d'une filière depuis le microservice Filiere.
