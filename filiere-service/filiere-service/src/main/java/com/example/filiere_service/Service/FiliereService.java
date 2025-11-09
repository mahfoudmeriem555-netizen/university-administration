package com.example.filiere_service.Service;

import com.example.filiere_service.DTO.RequestFiliereDTO;
import com.example.filiere_service.DTO.ResponseFiliereDTO;

import java.util.List;

public interface FiliereService {

    ResponseFiliereDTO addFiliere(RequestFiliereDTO requestFiliereDTO);

    List<ResponseFiliereDTO> getAllFilieres();

    ResponseFiliereDTO getFiliereById(Integer id);

    void deleteFiliere(Integer id);

    ResponseFiliereDTO updateFiliere(Integer id, RequestFiliereDTO requestFiliereDTO);
}



