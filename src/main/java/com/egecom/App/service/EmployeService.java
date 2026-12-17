package com.egecom.App.service;

import com.egecom.App.Dto.EmployeDto;
import com.egecom.App.Dto.EmployeRequest;
import com.egecom.App.entity.Employe;
import com.egecom.App.entity.Poste;
import com.egecom.App.entity.Site;
import com.egecom.App.repository.EmployeRepository;
import com.egecom.App.repository.PosteRepository;
import com.egecom.App.repository.SiteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EmployeService {

    private final EmployeRepository employeRepository;
    private final SiteRepository siteRepository;
    private final PosteRepository posteRepository;

    // ==========================================
    // MÉTHODES CRUD EXISTANTES
    // ==========================================

    @Transactional
    public EmployeDto creerEmploye(EmployeRequest request) {
        Site site = siteRepository.findById(request.getIdSite())
                .orElseThrow(() -> new RuntimeException("Erreur : Le site avec l'ID " + request.getIdSite() + " n'existe pas."));

        Poste poste = posteRepository.findById(request.getIdPoste())
                .orElseThrow(() -> new RuntimeException("Erreur : Le poste avec l'ID " + request.getIdPoste() + " n'existe pas."));

        Employe employe = new Employe();
        employe.setNom(request.getNom());
        employe.setPrenom(request.getPrenom());
        employe.setTelephone(request.getTelephone());
        employe.setDateEmbauche(request.getDateEmbauche());
        employe.setSite(site);
        employe.setPoste(poste);

        Employe employeSauvegarde = employeRepository.save(employe);
        employeRepository.flush(); // Force l'écriture en base

        return convertirEnDto(employeSauvegarde);
    }

    @Transactional(readOnly = true)
    public List<EmployeDto> getAllEmployes() {
        return employeRepository.findAll()
                .stream()
                .map(this::convertirEnDto)
                .collect(Collectors.toList());
    }

    // ==========================================
    // NOUVELLES MÉTHODES (Pour le CRUD)
    // ==========================================

    @Transactional(readOnly = true)
    public EmployeDto getEmployeById(Integer id) {
        Employe employe = employeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employé introuvable avec l'ID : " + id));
        return convertirEnDto(employe);
    }

    @Transactional
    public EmployeDto modifierEmploye(Integer id, EmployeRequest request) {
        Employe employe = employeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employé introuvable avec l'ID : " + id));

        Site site = siteRepository.findById(request.getIdSite())
                .orElseThrow(() -> new RuntimeException("Site introuvable"));
        Poste poste = posteRepository.findById(request.getIdPoste())
                .orElseThrow(() -> new RuntimeException("Poste introuvable"));

        // Mise à jour des champs
        employe.setNom(request.getNom());
        employe.setPrenom(request.getPrenom());
        employe.setTelephone(request.getTelephone());
        employe.setDateEmbauche(request.getDateEmbauche());
        employe.setSite(site);
        employe.setPoste(poste);

        Employe employeModifie = employeRepository.save(employe);
        employeRepository.flush(); // Force l'écriture en base

        return convertirEnDto(employeModifie);
    }

    @Transactional
    public void supprimerEmploye(Integer id) {
        employeRepository.deleteById(id);
        employeRepository.flush(); // Force la suppression immédiate
    }

    // ==========================================
    // MÉTHODE UTILITAIRE (Mapper)
    // ==========================================

    private EmployeDto convertirEnDto(Employe employe) {
        EmployeDto dto = new EmployeDto();
        dto.setIdEmploye(employe.getIdEmploye());
        dto.setNom(employe.getNom());
        dto.setPrenom(employe.getPrenom());
        dto.setTelephone(employe.getTelephone());
        dto.setDateEmbauche(employe.getDateEmbauche());
        
        if (employe.getSite() != null) {
            dto.setNomSite(employe.getSite().getNom());
            dto.setIdSite(employe.getSite().getIdSite()); // IMPORTANT pour la modification
        }
        if (employe.getPoste() != null) {
            dto.setLibellePoste(employe.getPoste().getLibelle());
            dto.setIdPoste(employe.getPoste().getIdPoste()); // IMPORTANT pour la modification
        }
        
        return dto;
    }
}