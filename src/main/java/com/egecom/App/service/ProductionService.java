package com.egecom.App.service;

import com.egecom.App.Dto.ProductionDto;
import com.egecom.App.Dto.ProductionRequest;
import com.egecom.App.entity.*;
import com.egecom.App.enums.StatutPoteau;
import com.egecom.App.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductionService {

    private final ProductionRepository productionRepository;
    private final PoteauRepository poteauRepository;
    private final TypePoteauRepository typePoteauRepository;
    private final SiteRepository siteRepository;

    /**
     * 1. CRÉER UNE PRODUCTION
     */
    @Transactional
    public ProductionDto creerProduction(ProductionRequest request) {
        int anneeActuelle = request.getDateProduction().getYear();
        
        // ⚠️ VÉRIFICATION DES DOUBLONS PAR SITE
        if (poteauRepository.existsByNumeroSerieAndDateEntreeStockAndSiteIdSite(
                request.getNumeroSerie(), request.getDateProduction(), request.getIdSite())) {
            throw new RuntimeException("Erreur : Le poteau n°" + request.getNumeroSerie()
                    + " du " + request.getDateProduction()
                    + " existe déjà dans cette usine.");
        }

        TypePoteau typePoteau = typePoteauRepository.findById(request.getIdType())
                .orElseThrow(() -> new RuntimeException("Type de poteau introuvable"));
        Site site = siteRepository.findById(request.getIdSite())
                .orElseThrow(() -> new RuntimeException("Site introuvable"));

        // Création de l'en-tête de Production
        Production production = new Production();
        production.setNumeroSerie(request.getNumeroSerie());
        production.setDateFabrication(request.getDateProduction().atStartOfDay()); 
        production.setTypePoteau(typePoteau);
        production.setSite(site);
        production.setUtilisateur(null); 
        
        Production productionSauvee = productionRepository.save(production);

        // Génération automatique du Poteau (Stock)
        Poteau poteau = new Poteau();
        poteau.setProduction(productionSauvee);
        poteau.setNumeroSerie(request.getNumeroSerie());
        poteau.setAnneeProduction(anneeActuelle);
        poteau.setDateEntreeStock(request.getDateProduction()); 
        poteau.setStatutStock(StatutPoteau.EN_MATURATION);
        poteau.setSite(site); // ⚠️ Affectation du site au poteau

        poteauRepository.save(poteau);
        
        productionRepository.flush();
        poteauRepository.flush();

        return convertirEnDto(productionSauvee, poteau);
    }

    /**
     * 2. LISTER TOUTES LES PRODUCTIONS (Vue DG)
     */
    @Transactional(readOnly = true)
    public List<ProductionDto> getAllProductions() {
        return productionRepository.findAll()
                .stream()
                .map(prod -> {
                    Poteau poteau = poteauRepository.findByProductionIdProduction(prod.getIdProduction()).orElse(null);
                    return convertirEnDto(prod, poteau);
                })
                .collect(Collectors.toList());
    }

    /**
     * 3. LISTER LES PRODUCTIONS D'UN SITE SPÉCIFIQUE (Vue Chef d'Usine)
     */
    
    @Transactional(readOnly = true)
    public List<ProductionDto> searchProductions(String codeType, Integer siteId) {
        List<Production> list;
        if (siteId != null) {
            list = productionRepository
                    .findByTypePoteauCodeTypeContainingIgnoreCaseAndSiteIdSiteOrderByDateFabricationDesc(codeType, siteId);
        } else {
            list = productionRepository
                    .findByTypePoteauCodeTypeContainingIgnoreCaseOrderByDateFabricationDesc(codeType);
        }
        return list.stream()
                .map(prod -> {
                    Poteau poteau = poteauRepository.findByProductionIdProduction(prod.getIdProduction()).orElse(null);
                    return convertirEnDto(prod, poteau);
                })
                .collect(Collectors.toList());
    }
    
    @Transactional(readOnly = true)
    public List<ProductionDto> getProductionsBySite(Integer idSite) {
        return productionRepository.findBySiteIdSiteOrderByDateFabricationDesc(idSite)
                .stream()
                .map(prod -> {
                    Poteau poteau = poteauRepository.findByProductionIdProduction(prod.getIdProduction()).orElse(null);
                    return convertirEnDto(prod, poteau);
                })
                .collect(Collectors.toList());
    }

    /**
     * 4. RÉCUPÉRER UNE PRODUCTION PAR ID (Pour la modification)
     */
    @Transactional(readOnly = true)
    public ProductionDto getProductionById(Integer id) {
        Production production = productionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Production introuvable"));
        Poteau poteau = poteauRepository.findByProductionIdProduction(id).orElse(null);
        return convertirEnDto(production, poteau);
    }

    /**
     * 5. MODIFIER UNE PRODUCTION
     */
    @Transactional
    public ProductionDto modifierProduction(Integer id, ProductionRequest request) {
        Production production = productionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Production introuvable"));
        
        Poteau poteau = poteauRepository.findByProductionIdProduction(id)
                .orElseThrow(() -> new RuntimeException("Poteau associé introuvable dans le stock"));

        int nouvelleAnnee = request.getDateProduction().getYear();
        Site site = siteRepository.findById(request.getIdSite())
                .orElseThrow(() -> new RuntimeException("Site introuvable"));

        // Vérification des doublons (si on a changé le numéro, l'année ou le site)
       
        if (!production.getNumeroSerie().equals(request.getNumeroSerie()) ||
        	    !poteau.getDateEntreeStock().equals(request.getDateProduction()) ||
        	    !poteau.getSite().getIdSite().equals(request.getIdSite())) {

        	    if (poteauRepository.existsByNumeroSerieAndDateEntreeStockAndSiteIdSite(
        	            request.getNumeroSerie(), request.getDateProduction(), request.getIdSite())) {
        	        throw new RuntimeException("Erreur : Le poteau n°" + request.getNumeroSerie()
        	                + " du " + request.getDateProduction()
        	                + " existe déjà dans cette usine.");
        	    }
        	}

        TypePoteau typePoteau = typePoteauRepository.findById(request.getIdType())
                .orElseThrow(() -> new RuntimeException("Type introuvable"));

        // Mise à jour de la Production
        production.setNumeroSerie(request.getNumeroSerie());
        production.setDateFabrication(request.getDateProduction().atStartOfDay());
        production.setTypePoteau(typePoteau);
        production.setSite(site);

        // Mise à jour du Poteau (Stock)
        poteau.setNumeroSerie(request.getNumeroSerie());
        poteau.setAnneeProduction(nouvelleAnnee);
        poteau.setDateEntreeStock(request.getDateProduction());
        poteau.setSite(site);

        productionRepository.save(production);
        poteauRepository.save(poteau);
        
        productionRepository.flush();
        poteauRepository.flush();

        return convertirEnDto(production, poteau);
    }

    /**
     * 6. SUPPRIMER UNE PRODUCTION
     */
    @Transactional
    public void supprimerProduction(Integer id) {
        // On supprime d'abord le poteau pour éviter l'erreur de clé étrangère
        poteauRepository.findByProductionIdProduction(id).ifPresent(poteauRepository::delete);
        productionRepository.deleteById(id);
        
        poteauRepository.flush();
        productionRepository.flush();
    }

    /**
     * 7. MAPPER (Conversion Entité -> DTO)
     */
    private ProductionDto convertirEnDto(Production production, Poteau poteau) {
        ProductionDto dto = new ProductionDto();
        dto.setIdProduction(production.getIdProduction());
        dto.setNumeroSerie(production.getNumeroSerie());
        dto.setDateFabrication(production.getDateFabrication());
        
        if (production.getTypePoteau() != null) {
            dto.setCodeTypePoteau(production.getTypePoteau().getCodeType());
            dto.setIdType(production.getTypePoteau().getIdType());
        }
        
        if (production.getSite() != null) {
            dto.setNomSite(production.getSite().getNom());
            dto.setIdSite(production.getSite().getIdSite());
        }
        
        // ⚠️ Utilisation du nom d'utilisateur (l'entité Employe a été retirée)
        if (production.getUtilisateur() != null) {
            dto.setNomUtilisateur(production.getUtilisateur().getNomUtilisateur());
        } else {
            dto.setNomUtilisateur("Système / Non renseigné");
        }
        
        if (poteau != null) {
            dto.setStatutPoteau(poteau.getStatutStock().name());
        }
        
        return dto;
    }
}