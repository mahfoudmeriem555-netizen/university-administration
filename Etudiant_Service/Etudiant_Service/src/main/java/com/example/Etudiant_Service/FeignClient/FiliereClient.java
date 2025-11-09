package com.example.Etudiant_Service.FeignClient;
import com.example.Etudiant_Service.DTO.Filiere;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(
        name = "Filiere-Service",
        url = "http://localhost:9000/v1/filieres"
)
public interface FiliereClient {

    @GetMapping("/{id}")
    Filiere getFiliereById(@PathVariable("id") Integer id);
}
// FeignClient pour communiquer avec le microservice Filiere-Service.
// Fournit une méthode pour récupérer les détails d'une filière via son identifiant.
// Permet au microservice Etudiant de récupérer les informations de filière de manière simple et transparente.
