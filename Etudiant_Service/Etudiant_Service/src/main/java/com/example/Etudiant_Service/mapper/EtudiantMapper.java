package com.example.Etudiant_Service.mapper;

import com.example.Etudiant_Service.DTO.RequestEtudiantDTO;
import com.example.Etudiant_Service.DTO.ResponseEtudiantDTO;
import com.example.Etudiant_Service.entity.Etudiant;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

@Component
public class EtudiantMapper {

    public Etudiant DTO_to_Etudiant(RequestEtudiantDTO requestEtudiantDTO) {
        Etudiant etudiant = new Etudiant();
        BeanUtils.copyProperties(requestEtudiantDTO, etudiant);
        return etudiant;
    }

    public ResponseEtudiantDTO Etudiant_to_DTO(Etudiant etudiant) {
        ResponseEtudiantDTO responseEtudiantDTO = new ResponseEtudiantDTO();
        BeanUtils.copyProperties(etudiant, responseEtudiantDTO);
        return responseEtudiantDTO;
    }
}
// Composant qui convertit entre l'entité Etudiant et les DTOs (RequestEtudiantDTO et ResponseEtudiantDTO).
// Facilite la transformation des données entrantes pour la persistance et des données sortantes pour l'API.
// Utilise BeanUtils pour copier automatiquement les propriétés communes entre objets.

