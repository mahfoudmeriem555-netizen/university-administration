package com.example.Etudiant_Service.service;

import com.example.Etudiant_Service.DTO.RequestEtudiantDTO;
import com.example.Etudiant_Service.DTO.ResponseEtudiantDTO;

import java.util.List;

public interface EtudiantService {

    ResponseEtudiantDTO addEtudiant(RequestEtudiantDTO requestEtudiantDTO);

    List<ResponseEtudiantDTO> getAllEtudiants();

    ResponseEtudiantDTO getEtudiantById(Integer id_etudiant);

    void deleteEtudiant(Integer id_etudiant);

    ResponseEtudiantDTO updateEtudiant(Integer id_etudiant, RequestEtudiantDTO requestEtudiantDTO);
}
// Interface définissant les opérations métier disponibles pour la gestion des étudiants.
// Inclut les méthodes CRUD et la récupération des étudiants avec leurs filières associées.
// Sert de contrat que l'implémentation EtudiantServiceImpl doit respecter.
