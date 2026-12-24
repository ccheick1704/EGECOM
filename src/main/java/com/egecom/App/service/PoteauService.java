package com.egecom.App.service;

import com.egecom.App.Dto.PoteauDto;
import com.egecom.App.Dto.RecyclageRequest;
import com.egecom.App.entity.Poteau;
import com.egecom.App.entity.Production;
import com.egecom.App.entity.Site;
import com.egecom.App.entity.TypePoteau;
import com.egecom.App.enums.StatutPoteau;
import com.egecom.App.repository.PoteauRepository;
import com.egecom.App.repository.ProductionRepository;
import com.egecom.App.repository.TypePoteauRepository;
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

    @Transactional(readOnly = true)
    public List<PoteauDto> getAllPoteaux() {
        return poteauRepository.findAll()
                .stream()
                .map(this::convertirEnDto)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public PoteauDto getPoteauById(Integer id) {
        Poteau poteau = poteauRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Poteau introuvable"));
        return convertirEnDto(poteau);
    }
    @Transactional(readOnly = true)
    public List<PoteauDto> getPoteauxBySite(Integer idSite) {
        return poteauRepository.findBySiteIdSite(idSite)
                .stream()
                .map(this::convertirEnDto)
                .collect(Collectors.toList());
    }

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
    
    @Transactional(readOnly = true)
    public List<PoteauDto> searchPoteaux(String codeType, Integer siteId) {
        List<Poteau> list;
        if (siteId != null) {
            list = poteauRepository
                    .findByProductionTypePoteauCodeTypeContainingIgnoreCaseAndSiteIdSite(codeType, siteId);
        } else {
            list = poteauRepository
                    .findByProductionTypePoteauCodeTypeContainingIgnoreCase(codeType);
        }
        return list.stream().map(this::convertirEnDto).collect(Collectors.toList());
    }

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
       
        // ⚠️ On récupère le site de l'ancien poteau pour le nouveau
        Site site = ancienPoteau.getSite();
        int anneeActuelle = LocalDate.now().getYear();
        
        // ⚠️ Vérification des doublons par rapport au SITE
        if (poteauRepository.existsByNumeroSerieAndAnneeProductionAndSiteIdSite(
                request.getNouveauNumeroSerie(), anneeActuelle, site.getIdSite())) {
            throw new RuntimeException("Erreur : Le nouveau numéro n°" + request.getNouveauNumeroSerie() + 
                " existe déjà pour cette année dans l'usine " + site.getNom());
        }

        TypePoteau nouveauType = typePoteauRepository.findById(request.getIdNouveauType())
                .orElseThrow(() -> new RuntimeException("Nouveau type de poteau introuvable"));

        // Créer la ligne de Production pour le nouveau poteau
        Production nouvelleProduction = new Production();
        nouvelleProduction.setNumeroSerie(request.getNouveauNumeroSerie());
        nouvelleProduction.setDateFabrication(LocalDateTime.now());
        nouvelleProduction.setTypePoteau(nouveauType);
        nouvelleProduction.setSite(site); // ⚠️ On affecte le site
        productionRepository.save(nouvelleProduction);

        // Créer le nouveau Poteau
        Poteau nouveauPoteau = new Poteau();
        nouveauPoteau.setProduction(nouvelleProduction);
        nouveauPoteau.setNumeroSerie(request.getNouveauNumeroSerie());
        nouveauPoteau.setAnneeProduction(anneeActuelle);
        nouveauPoteau.setDateEntreeStock(LocalDate.now());
        nouveauPoteau.setStatutStock(StatutPoteau.EN_MATURATION);
        nouveauPoteau.setSite(site); // ⚠️ On affecte le site
        nouveauPoteau.setPoteauParent(ancienPoteau); 
        
        poteauRepository.save(nouveauPoteau);
        poteauRepository.flush();
        productionRepository.flush();
    }

    private PoteauDto convertirEnDto(Poteau poteau) {
        PoteauDto dto = new PoteauDto();
        dto.setIdPoteau(poteau.getIdPoteau());
        dto.setNumeroSerie(poteau.getNumeroSerie());
        dto.setAnneeProduction(poteau.getAnneeProduction());
        dto.setDateEntreeStock(poteau.getDateEntreeStock());

        // ⚠️ On utilise le site direct du poteau
        if (poteau.getSite() != null) {
            dto.setNomSite(poteau.getSite().getNom());
        }
        
        if (poteau.getProduction() != null && poteau.getProduction().getTypePoteau() != null) {
            dto.setCodeTypePoteau(poteau.getProduction().getTypePoteau().getCodeType());
        }

        long age = ChronoUnit.DAYS.between(poteau.getDateEntreeStock(), LocalDate.now());
        dto.setAgeJours(age);

        StatutPoteau statutReel = poteau.getStatutStock();
        if (statutReel == StatutPoteau.EN_MATURATION && age >= 21) {
            statutReel = StatutPoteau.PRET_A_VENDRE;
        }
        dto.setStatutStock(statutReel.name());

        switch (statutReel) {
            case EN_MATURATION: dto.setCouleurBadge("noir"); break;
            case PRET_A_VENDRE: dto.setCouleurBadge("vert"); break;
            case ENDOMMAGE: dto.setCouleurBadge("rouge"); break;
            case VENDU: dto.setCouleurBadge("bleu"); break;
            default: dto.setCouleurBadge("gris");
        }

        boolean aUnEnfant = poteauRepository.existsByPoteauParentIdPoteau(poteau.getIdPoteau());
        dto.setEstRecycle(aUnEnfant);

        return dto;
    }
}