package com.example.Etudiant_Service.service;



import  com.example.Etudiant_Service.DTO.Filiere;
import  com.example.Etudiant_Service.DTO.RequestEtudiantDTO;
import  com.example.Etudiant_Service.DTO.ResponseEtudiantDTO;
import com.example.Etudiant_Service.FeignClient.FiliereClient;
import  com.example.Etudiant_Service.entity.Etudiant;
import  com.example.Etudiant_Service.mapper.EtudiantMapper;
import  com.example.Etudiant_Service.repository.EtudiantRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class EtudiantServiceImpl implements EtudiantService {

    private final FiliereClient filiereRestClient;
    private final EtudiantRepository etudiantRepository;
    private final EtudiantMapper etudiantMapper;

    public EtudiantServiceImpl(FiliereClient filiereRestClient,
                               EtudiantRepository etudiantRepository,
                               EtudiantMapper etudiantMapper) {
        this.filiereRestClient = filiereRestClient;
        this.etudiantRepository = etudiantRepository;
        this.etudiantMapper = etudiantMapper;
    }

    // ----------------------------------------------------------
    //  Ajouter un étudiant
    // ----------------------------------------------------------
    @Override
    public ResponseEtudiantDTO addEtudiant(RequestEtudiantDTO requestEtudiantDTO) {

        // Vérifier si la filière existe
        try {
            Filiere filiere = filiereRestClient.getFiliereById(requestEtudiantDTO.getIdFiliere());
            if (filiere == null) {
                throw new RuntimeException("Filière introuvable !");
            }
        } catch (Exception e) {
            throw new RuntimeException("Filière introuvable : id = " + requestEtudiantDTO.getIdFiliere());
        }

        Etudiant etudiant = etudiantMapper.DTO_to_Etudiant(requestEtudiantDTO);
        Etudiant saved = etudiantRepository.save(etudiant);

        // Ajouter la filière complète dans l’objet final
        saved.setFiliere(filiereRestClient.getFiliereById(saved.getIdFiliere()));

        return etudiantMapper.Etudiant_to_DTO(saved);
    }


    // ----------------------------------------------------------
    //  Retourner tous les étudiants
    // ----------------------------------------------------------
    @Override
    public List<ResponseEtudiantDTO> getAllEtudiants() {
        List<Etudiant> etudiants = etudiantRepository.findAll();
        List<ResponseEtudiantDTO> result = new ArrayList<>();

        for (Etudiant e : etudiants) {
            try {
                Filiere filiere = filiereRestClient.getFiliereById(e.getIdFiliere());
                e.setFiliere(filiere);
            } catch (Exception ex) {
                System.err.println("Filière non trouvée pour id = " + e.getIdFiliere());
                e.setFiliere(null);
            }

            result.add(etudiantMapper.Etudiant_to_DTO(e));
        }

        return result;
    }


    // ----------------------------------------------------------
    // ✅ Retourner un étudiant par ID
    // ----------------------------------------------------------
    @Override
    public ResponseEtudiantDTO getEtudiantById(Integer id_etudiant) {
        Etudiant etudiant = etudiantRepository.findById(id_etudiant).orElse(null);
        if (etudiant == null) return null;

        Filiere filiere = filiereRestClient.getFiliereById(etudiant.getIdFiliere());
        etudiant.setFiliere(filiere);

        return etudiantMapper.Etudiant_to_DTO(etudiant);
    }


    // ----------------------------------------------------------
    //  Supprimer un étudiant
    // ----------------------------------------------------------
    @Override
    public void deleteEtudiant(Integer id_etudiant) {
        etudiantRepository.deleteById(id_etudiant);
    }


    // ----------------------------------------------------------
    //  Mettre à jour un étudiant
    // ----------------------------------------------------------
    @Override
    public ResponseEtudiantDTO updateEtudiant(Integer id_etudiant,
                                              RequestEtudiantDTO requestEtudiantDTO) {

        Etudiant etudiant = etudiantRepository.findById(id_etudiant).orElse(null);
        if (etudiant == null) return null;

        Etudiant newData = etudiantMapper.DTO_to_Etudiant(requestEtudiantDTO);

        if (newData.getNom() != null) etudiant.setNom(newData.getNom());
        if (newData.getPrenom() != null) etudiant.setPrenom(newData.getPrenom());
        if (newData.getCne() != null) etudiant.setCne(newData.getCne());
        if (newData.getIdFiliere() != null) etudiant.setIdFiliere(newData.getIdFiliere());

        Etudiant saved = etudiantRepository.save(etudiant);

        return etudiantMapper.Etudiant_to_DTO(saved);
    }
}

// Implémentation du service métier pour gérer les étudiants et leurs filières.
// Gère la création, lecture, mise à jour et suppression d'étudiants, tout en récupérant les informations de filière via FeignClient.
// Sert de lien entre le repository, le mapper et la communication avec le microservice Filiere.
