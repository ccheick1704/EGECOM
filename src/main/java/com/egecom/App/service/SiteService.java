package com.egecom.App.service;

import com.egecom.App.Dto.SiteDto;
import com.egecom.App.Dto.SiteRequest;
import com.egecom.App.entity.Site;
import com.egecom.App.repository.SiteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SiteService {

    private final SiteRepository siteRepository;

    /**
     * Créer un nouveau site (Usine 1, Usine 2 ou Bureau)
     */
    @Transactional
    public SiteDto creerSite(SiteRequest request) {
        // 1. Création de l'entité à partir du DTO d'entrée
        Site site = new Site();
        site.setNom(request.getNom());
        site.setType(request.getType());

        // 2. Sauvegarde en base de données
        Site siteSauvegarde = siteRepository.save(site);

        // 3. Conversion en DTO de sortie pour la réponse
        return convertirEnDto(siteSauvegarde);
    }

    /**
     * Récupérer la liste de tous les sites
     */
    @Transactional(readOnly = true)
    public List<SiteDto> getAllSites() {
        return siteRepository.findAll()
                .stream()
                .map(this::convertirEnDto) // Transforme chaque Site en SiteDto
                .collect(Collectors.toList());
    }
    
    // Récupérer un site par son ID (pour pré-remplir le formulaire)
    @Transactional(readOnly = true)
    public SiteDto getSiteById(Integer id) {
        Site site = siteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Site introuvable"));
        return convertirEnDto(site);
    }

    // Modifier un site
    @Transactional
    public SiteDto modifierSite(Integer id, SiteRequest request) {
        Site site = siteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Site introuvable"));
        site.setNom(request.getNom());
        site.setType(request.getType());
        return convertirEnDto(siteRepository.save(site));
    }

    // Supprimer un site
    @Transactional
    public void supprimerSite(Integer id) {
        siteRepository.deleteById(id);
    }

    /**
     * Méthode utilitaire (Mapper)
     */
    private SiteDto convertirEnDto(Site site) {
        SiteDto dto = new SiteDto();
        dto.setIdSite(site.getIdSite());
        dto.setNom(site.getNom());
        dto.setType(site.getType());
        return dto;
    }
}