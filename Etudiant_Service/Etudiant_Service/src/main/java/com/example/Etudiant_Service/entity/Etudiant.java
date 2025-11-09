package com.example.Etudiant_Service.entity;


import com.example.Etudiant_Service.DTO.Filiere;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Etudiant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idEtudiant;

    private String nom;
    private String prenom;
    private String cne;

    // L'id de la filière stocké dans la DB
    private Integer idFiliere;

    // Objet Filiere récupéré via Feign → non stocké en base
    @Transient
    private Filiere filiere;
}
// Entité JPA représentant un étudiant dans la base de données.
// Contient les informations personnelles et l'identifiant de la filière associée.
// L'objet Filiere est marqué @Transient car il est récupéré via FeignClient et n'est pas persisté en base.
