package com.egecom.App.service;

import com.egecom.App.Dto.PoteauDto;
import com.egecom.App.Dto.RecyclageRequest;
import com.egecom.App.entity.*;
import com.egecom.App.enums.StatutPoteau;
import com.egecom.App.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PoteauService {

    private final PoteauRepository poteauRepository;
    private final TypePoteauRepository typePoteauRepository;
    private final ProductionRepository productionRepository;

    // =========================================================
    // 1. LISTER TOUS LES POTEAUX (Vue DG)
    // =========================================================
    @Transactional(readOnly = true)
    public List<PoteauDto> getAllPoteaux() {
        return poteauRepository.findAll()
                .stream()
                .map(this::convertirEnDto)
                .collect(Collectors.toList());
    }

    // =========================================================
    // 2. LISTER LES POTEAUX D'UN SITE (Vue Chef d'Usine)
    // =========================================================
    @Transactional(readOnly = true)
    public List<PoteauDto> getPoteauxBySite(Integer idSite) {
        return poteauRepository.findBySiteIdSite(idSite)
                .stream()
                .map(this::convertirEnDto)
                .collect(Collectors.toList());
    }

    // =========================================================
    // 3. RÉCUPÉRER UN POTEAU PAR ID
    // =========================================================
    @Transactional(readOnly = true)
    public PoteauDto getPoteauById(Integer id) {
        Poteau poteau = poteauRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Poteau introuvable"));
        return convertirEnDto(poteau);
    }

    // =========================================================
    // 4. SIGNALER UNE CASSE (poteau sain -> ENDOMMAGE)
    // =========================================================
    @Transactional
    public void marquerEndommage(Integer idPoteau) {
        Poteau poteau = poteauRepository.findById(idPoteau)
                .orElseThrow(() -> new RuntimeException("Poteau introuvable"));

        if (poteau.getStatutStock() == StatutPoteau.VENDU) {
            throw new RuntimeException("Impossible de casser un poteau déjà vendu !");
        }
        if (poteau.getStatutStock() == StatutPoteau.ENDOMMAGE) {
            throw new RuntimeException("Ce poteau est déjà marqué comme endommagé.");
        }

        poteau.setStatutStock(StatutPoteau.ENDOMMAGE);
        poteauRepository.save(poteau);
        poteauRepository.flush();
    }

    // =========================================================
    // 5. RECYCLER UN POTEAU ENDOMMAGÉ (créer un nouveau poteau)
    // =========================================================
    @Transactional
    public void recyclerPoteau(RecyclageRequest request) {

        Poteau ancienPoteau = poteauRepository.findById(request.getIdPoteauEndommage())
                .orElseThrow(() -> new RuntimeException("Poteau endommagé introuvable"));

        if (ancienPoteau.getStatutStock() != StatutPoteau.ENDOMMAGE) {
            throw new RuntimeException("Ce poteau n'est pas marqué comme endommagé.");
        }
        if (poteauRepository.existsByPoteauParentIdPoteau(ancienPoteau.getIdPoteau())) {
            throw new RuntimeException("Ce poteau a déjà été recyclé ! Impossible de le faire deux fois.");
        }

        Site site = ancienPoteau.getSite();
        LocalDate dateJour = LocalDate.now();
        int anneeActuelle = dateJour.getYear();

        // Nouvelle règle d'unicité : même numéro interdit le même jour pour la même usine
        if (poteauRepository.existsByNumeroSerieAndDateEntreeStockAndSiteIdSite(
                request.getNouveauNumeroSerie(), dateJour, site.getIdSite())) {
            throw new RuntimeException("Erreur : Le nouveau numéro n°" + request.getNouveauNumeroSerie()
                    + " du " + dateJour + " existe déjà dans l'usine " + site.getNom());
        }

        TypePoteau nouveauType = typePoteauRepository.findById(request.getIdNouveauType())
                .orElseThrow(() -> new RuntimeException("Nouveau type de poteau introuvable"));

        // Création de la ligne de production associée
        Production nouvelleProduction = new Production();
        nouvelleProduction.setNumeroSerie(request.getNouveauNumeroSerie());
        nouvelleProduction.setDateFabrication(LocalDateTime.now());
        nouvelleProduction.setTypePoteau(nouveauType);
        nouvelleProduction.setSite(site);
        productionRepository.save(nouvelleProduction);

        // Création du nouveau poteau
        Poteau nouveauPoteau = new Poteau();
        nouveauPoteau.setProduction(nouvelleProduction);
        nouveauPoteau.setNumeroSerie(request.getNouveauNumeroSerie());
        nouveauPoteau.setAnneeProduction(anneeActuelle);
        nouveauPoteau.setDateEntreeStock(dateJour);
        nouveauPoteau.setStatutStock(StatutPoteau.EN_MATURATION);
        nouveauPoteau.setSite(site);
        nouveauPoteau.setPoteauParent(ancienPoteau);

        poteauRepository.save(nouveauPoteau);
        poteauRepository.flush();
        productionRepository.flush();
    }

    // =========================================================
    // 6. MAPPER Entité -> DTO
    // =========================================================
    private PoteauDto convertirEnDto(Poteau poteau) {
        PoteauDto dto = new PoteauDto();
        dto.setIdPoteau(poteau.getIdPoteau());
        dto.setNumeroSerie(poteau.getNumeroSerie());
        dto.setAnneeProduction(poteau.getAnneeProduction());
        dto.setDateEntreeStock(poteau.getDateEntreeStock());

        if (poteau.getSite() != null) {
            dto.setNomSite(poteau.getSite().getNom());
            dto.setIdSite(poteau.getSite().getIdSite());
        }

        if (poteau.getProduction() != null
                && poteau.getProduction().getTypePoteau() != null) {
            dto.setCodeTypePoteau(poteau.getProduction().getTypePoteau().getCodeType());
            dto.setIdType(poteau.getProduction().getTypePoteau().getIdType());
        }

        // Calcul de l'âge
        long age = ChronoUnit.DAYS.between(poteau.getDateEntreeStock(), LocalDate.now());
        dto.setAgeJours(age);

        // Statut réel (règle des 21 jours)
        StatutPoteau statutReel = poteau.getStatutStock();
        if (statutReel == StatutPoteau.EN_MATURATION && age >= 21) {
            statutReel = StatutPoteau.PRET_A_VENDRE;
        }
        dto.setStatutStock(statutReel.name());

        switch (statutReel) {
            case EN_MATURATION: dto.setCouleurBadge("noir"); break;
            case PRET_A_VENDRE: dto.setCouleurBadge("vert"); break;
            case ENDOMMAGE:     dto.setCouleurBadge("rouge"); break;
            case VENDU:         dto.setCouleurBadge("bleu"); break;
            default:            dto.setCouleurBadge("gris");
        }

        // Recyclage déjà effectué ?
        boolean dejaRecycle = poteauRepository.existsByPoteauParentIdPoteau(poteau.getIdPoteau());
        dto.setEstRecycle(dejaRecycle);

        return dto;
    }
}