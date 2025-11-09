package com.example.filiere_service.Entites;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;

@Entity  // Indique que cette classe est une entité JPA (table dans la base de données)
@Getter @Setter
@AllArgsConstructor @NoArgsConstructor
@ToString
public class Filiere {

    @Id  // Champ identifiant de l'entité (clé primaire)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idFiliere;

    private String code;
    private String libelle;
}

