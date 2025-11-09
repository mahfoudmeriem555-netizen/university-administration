package com.example.Etudiant_Service.repository;

import com.example.Etudiant_Service.entity.Etudiant;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EtudiantRepository extends JpaRepository<Etudiant, Integer> {
}
// Repository JPA pour l'entité Etudiant, fournissant un accès standard à la base de données.
// Hérite de JpaRepository pour bénéficier des méthodes CRUD prêtes à l'emploi.
// Sert de couche d'accès aux données pour le service Etudiant.
