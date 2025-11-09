package com.example.filiere_service.Service;

import com.example.filiere_service.DTO.RequestFiliereDTO;
import com.example.filiere_service.DTO.ResponseFiliereDTO;
import com.example.filiere_service.Entites.Filiere;
import com.example.filiere_service.Repository.FiliereRepository;
import com.example.filiere_service.mappers.FiliereMapper;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@Transactional
public class FiliereServiceImpl implements FiliereService {

    private final FiliereRepository filiereRepository;
    private final FiliereMapper filiereMapper;

    public FiliereServiceImpl(FiliereRepository filiereRepository, FiliereMapper filiereMapper) {
        this.filiereRepository = filiereRepository;
        this.filiereMapper = filiereMapper;
    }

    @Override
    public ResponseFiliereDTO addFiliere(RequestFiliereDTO requestFiliereDTO) {
        Filiere filiere = filiereMapper.DTO_to_Filiere(requestFiliereDTO);
        Filiere savedFiliere = filiereRepository.save(filiere);
        return filiereMapper.Filiere_To_DTO(savedFiliere);
    }

    @Override
    public List<ResponseFiliereDTO> getAllFilieres() {
        List<Filiere> filieres = filiereRepository.findAll();
        List<ResponseFiliereDTO> responses = new ArrayList<>();
        for (Filiere filiere : filieres) {
            responses.add(filiereMapper.Filiere_To_DTO(filiere));
        }
        return responses;
    }

    @Override
    public ResponseFiliereDTO getFiliereById(Integer id) {
        Filiere filiere = filiereRepository.findById(id).orElseThrow();
        return filiereMapper.Filiere_To_DTO(filiere);
    }

    @Override
    public void deleteFiliere(Integer id) {
        filiereRepository.deleteById(id);
    }

    @Override
    public ResponseFiliereDTO updateFiliere(Integer id, RequestFiliereDTO requestFiliereDTO) {
        Filiere nvFiliere = filiereMapper.DTO_to_Filiere(requestFiliereDTO);
        Filiere filiere = filiereRepository.findById(id).orElseThrow();

        if (nvFiliere.getCode() != null) filiere.setCode(nvFiliere.getCode());
        if (nvFiliere.getLibelle() != null) filiere.setLibelle(nvFiliere.getLibelle());

        Filiere savedFiliere = filiereRepository.save(filiere);
        return filiereMapper.Filiere_To_DTO(savedFiliere);
    }
}

