package com.egecom.App.service;

import com.egecom.App.Dto.UtilisateurDto;
import com.egecom.App.Dto.UtilisateurRequest;
import com.egecom.App.entity.Role;
import com.egecom.App.entity.Site;
import com.egecom.App.entity.Utilisateur;
import com.egecom.App.repository.RoleRepository;
import com.egecom.App.repository.SiteRepository;
import com.egecom.App.repository.UtilisateurRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UtilisateurService {

    private final UtilisateurRepository utilisateurRepository;
    private final RoleRepository roleRepository;
    private final SiteRepository siteRepository; 

    
    @Transactional
    public UtilisateurDto creerUtilisateur(UtilisateurRequest request) {
        Role role = roleRepository.findById(request.getIdRole())
                .orElseThrow(() -> new RuntimeException("Rôle introuvable"));

        // Gestion du site (optionnel)
        Site site = null;
        if (request.getIdSite() != null) {
            site = siteRepository.findById(request.getIdSite())
                    .orElseThrow(() -> new RuntimeException("Site introuvable"));
        }

        Utilisateur utilisateur = new Utilisateur();
        utilisateur.setNomUtilisateur(request.getNomUtilisateur());
        utilisateur.setMotDePasse(request.getMotDePasse());
        utilisateur.setRole(role);
        utilisateur.setSite(site);

        Utilisateur saved = utilisateurRepository.save(utilisateur);
        utilisateurRepository.flush();
        return convertirEnDto(saved);
    }

   
    @Transactional(readOnly = true)
    public List<UtilisateurDto> getAllUtilisateurs() {
        return utilisateurRepository.findAll().stream()
                .map(this::convertirEnDto)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public UtilisateurDto getUtilisateurById(Integer id) {
        Utilisateur utilisateur = utilisateurRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Utilisateur introuvable"));
        return convertirEnDto(utilisateur);
    }


    @Transactional
    public UtilisateurDto modifierUtilisateur(Integer id, UtilisateurRequest request) {
        Utilisateur utilisateur = utilisateurRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Utilisateur introuvable"));
        
        Role role = roleRepository.findById(request.getIdRole())
                .orElseThrow(() -> new RuntimeException("Rôle introuvable"));

        // Gestion du site (optionnel)
        Site site = null;
        if (request.getIdSite() != null) {
            site = siteRepository.findById(request.getIdSite())
                    .orElseThrow(() -> new RuntimeException("Site introuvable"));
        }

        utilisateur.setNomUtilisateur(request.getNomUtilisateur());
        // On ne met à jour le mot de passe que s'il est saisi
        if (request.getMotDePasse() != null && !request.getMotDePasse().isEmpty()) {
            utilisateur.setMotDePasse(request.getMotDePasse());
        }
        utilisateur.setRole(role);
        utilisateur.setSite(site);

        Utilisateur saved = utilisateurRepository.save(utilisateur);
        utilisateurRepository.flush();
        return convertirEnDto(saved);
    }

 
    public void supprimerUtilisateur(Integer id) {
        utilisateurRepository.deleteById(id);
        utilisateurRepository.flush();
    }

    private UtilisateurDto convertirEnDto(Utilisateur utilisateur) {
        UtilisateurDto dto = new UtilisateurDto();
        dto.setIdUtilisateur(utilisateur.getIdUtilisateur());
        dto.setNomUtilisateur(utilisateur.getNomUtilisateur());
        
        if (utilisateur.getRole() != null) {
            dto.setIdRole(utilisateur.getRole().getIdRole());
            dto.setNomRole(utilisateur.getRole().getNom());
        }
        
   
        if (utilisateur.getSite() != null) {
            dto.setIdSite(utilisateur.getSite().getIdSite());
            dto.setNomSite(utilisateur.getSite().getNom());
        } else {
            dto.setNomSite("Direction (Tous les sites)");
        }
        
        return dto;
    }
}