package com.egecom.App.service;

import com.egecom.App.Dto.AchatDto;
import com.egecom.App.Dto.AchatRequest;
import com.egecom.App.Dto.DetailAchatRequest;
import com.egecom.App.entity.Achat;
import com.egecom.App.entity.DetailAchat;
import com.egecom.App.entity.Fournisseur;
import com.egecom.App.entity.MatierePremiere;
import com.egecom.App.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AchatService {

    private final AchatRepository achatRepository;
    private final DetailAchatRepository detailAchatRepository;
    private final FournisseurRepository fournisseurRepository;
    private final MatierePremiereRepository matiereRepository;

    // ==========================================
    // 1. ENREGISTRER UN ACHAT (Nouveau ou Existant)
    // ==========================================
    @Transactional
    public void enregistrerAchat(AchatRequest request) {
        
        // ⚠️ Gestion du Fournisseur (Nouveau ou Existant)
        Fournisseur fournisseur;
        if (request.isEstNouveauFournisseur()) {
            fournisseur = new Fournisseur();
            fournisseur.setNom(request.getNomNouveauFournisseur());
            fournisseur.setPrenom(request.getPrenomNouveauFournisseur());
            fournisseur.setContact(request.getContactNouveauFournisseur());
            fournisseur = fournisseurRepository.save(fournisseur);
        } else {
            fournisseur = fournisseurRepository.findById(request.getIdFournisseur())
                    .orElseThrow(() -> new RuntimeException("Fournisseur introuvable"));
        }

        // Création de l'en-tête de l'achat
        Achat achat = new Achat();
        achat.setDateAchat(LocalDateTime.now());
        achat.setFournisseur(fournisseur);
        achat.setMontantTotal(BigDecimal.ZERO);
        achat = achatRepository.save(achat);

        BigDecimal total = BigDecimal.ZERO;
        List<DetailAchat> details = new ArrayList<>();

        for (DetailAchatRequest dReq : request.getDetails()) {
            // On ignore les lignes où la quantité n'est pas saisie ou est à zéro
            if (dReq.getQuantite() == null || dReq.getQuantite().compareTo(BigDecimal.ZERO) <= 0) {
                continue;
            }

            MatierePremiere matiere = matiereRepository.findById(dReq.getIdMatiere())
                    .orElseThrow(() -> new RuntimeException("Matière introuvable"));

            // 1. Mise à jour du stock de la matière première
            matiere.setStockActuel(matiere.getStockActuel().add(dReq.getQuantite()));
            matiereRepository.save(matiere);

            // 2. Création de la ligne de détail
            DetailAchat detail = new DetailAchat();
            detail.setAchat(achat);
            detail.setMatierePremiere(matiere);
            detail.setQuantite(dReq.getQuantite());
            detail.setPrixUnitaire(dReq.getPrixUnitaire());
            detailAchatRepository.save(detail);
            
            details.add(detail);
            
            // 3. Ajout au total
            BigDecimal ligneTotal = dReq.getQuantite().multiply(dReq.getPrixUnitaire());
            total = total.add(ligneTotal);
        }

        if (details.isEmpty()) {
            throw new RuntimeException("Veuillez sélectionner au moins une matière première avec une quantité supérieure à zéro.");
        }

        achat.setMontantTotal(total);
        achat.setDetails(details);
        achatRepository.save(achat);
        achatRepository.flush();
    }

    // ==========================================
    // 2. ANNULER UN ACHAT (Retire les quantités du stock)
    // ==========================================
    @Transactional
    public void supprimerAchat(Integer idAchat) {
        Achat achat = achatRepository.findById(idAchat)
                .orElseThrow(() -> new RuntimeException("Achat introuvable"));

        // 1. Vérification de sécurité
        for (DetailAchat detail : achat.getDetails()) {
            MatierePremiere matiere = detail.getMatierePremiere();
            if (matiere.getStockActuel().compareTo(detail.getQuantite()) < 0) {
                throw new RuntimeException("Impossible d'annuler : Le stock actuel de " + matiere.getDesignation() + " est insuffisant.");
            }
        }

        // 2. Retirer les quantités du stock
        for (DetailAchat detail : achat.getDetails()) {
            MatierePremiere matiere = detail.getMatierePremiere();
            matiere.setStockActuel(matiere.getStockActuel().subtract(detail.getQuantite()));
            matiereRepository.save(matiere);
        }

        // 3. Supprimer l'achat (et ses détails en cascade)
        achatRepository.delete(achat);
        achatRepository.flush();
    }

    // ==========================================
    // 3. LISTER LES ACHATS
    // ==========================================
    @Transactional(readOnly = true)
    public List<AchatDto> getAllAchats() {
        return achatRepository.findAll().stream().map(a -> {
            AchatDto dto = new AchatDto();
            dto.setIdAchat(a.getIdAchat());
            dto.setDateAchat(a.getDateAchat());
            dto.setMontantTotal(a.getMontantTotal());
            String prenom = a.getFournisseur().getPrenom() != null ? " " + a.getFournisseur().getPrenom() : "";
            dto.setNomFournisseur(a.getFournisseur().getNom() + prenom);
            dto.setNombreArticles(a.getDetails().size());
            return dto;
        }).collect(Collectors.toList());
    }
}