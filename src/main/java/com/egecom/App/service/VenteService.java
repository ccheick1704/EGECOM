package com.egecom.App.service;

import com.egecom.App.Dto.VenteDto;
import com.egecom.App.Dto.VenteRequest;
import com.egecom.App.entity.*;
import com.egecom.App.enums.StatutPoteau;
import com.egecom.App.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class VenteService {

    private final VenteRepository venteRepository;
    private final DetailVenteRepository detailVenteRepository;
    private final ClientRepository clientRepository;
    private final PoteauRepository poteauRepository;

    /**
     * Enregistre une vente avec gestion du client (existant ou nouveau) 
     * et des poteaux (vérification stricte de l'âge et du statut).
     */
    @Transactional
    public void enregistrerVente(VenteRequest request) {
        
        // 1. Gestion du Client
        Client client;
        if (request.isEstNouveauClient()) {
            // Création d'un nouveau client à la volée
            client = new Client();
            client.setNom(request.getNomNouveauClient());
            client.setPrenom(request.getPrenomNouveauClient());
            client.setTelephone(request.getTelephoneNouveauClient());
            client.setAdresse(request.getAdresseNouveauClient());
            client = clientRepository.save(client);
        } else {
            // Récupération d'un client existant
            client = clientRepository.findById(request.getIdClient())
                    .orElseThrow(() -> new RuntimeException("Client introuvable"));
        }

        // 2. Création de l'en-tête de la Vente
        Vente vente = new Vente();
        vente.setDateVente(LocalDateTime.now());
        vente.setClient(client);
        vente.setMontantTotal(BigDecimal.ZERO); // Initialisé à 0 pour le calcul
        vente = venteRepository.save(vente);

        BigDecimal total = BigDecimal.ZERO;
        List<DetailVente> details = new ArrayList<>();

        // 3. Traitement des poteaux sélectionnés
        for (Integer idPoteau : request.getIdPoteaux()) {
            Poteau poteau = poteauRepository.findById(idPoteau)
                    .orElseThrow(() -> new RuntimeException("Poteau introuvable avec l'ID : " + idPoteau));

            // Calcul de l'âge en temps réel
            long age = ChronoUnit.DAYS.between(poteau.getDateEntreeStock(), LocalDate.now());

            // Sécurité 1 : Vérifier si le poteau n'est pas déjà vendu ou endommagé
            if (poteau.getStatutStock() == StatutPoteau.VENDU || poteau.getStatutStock() == StatutPoteau.ENDOMMAGE) {
                throw new RuntimeException("Le poteau n°" + poteau.getNumeroSerie() + " est déjà vendu ou endommagé.");
            }

            // Sécurité 2 : Vérifier si le poteau a bien ses 21 jours de maturation
            if (age < 21) {
                throw new RuntimeException("Le poteau n°" + poteau.getNumeroSerie() + " n'a pas encore 21 jours de maturation (Âge actuel : " + age + " jours).");
            }

            // Le poteau est valide, on le marque comme VENDU
            poteau.setStatutStock(StatutPoteau.VENDU);
            poteauRepository.save(poteau);

            // Création de la ligne de détail
            DetailVente detail = new DetailVente();
            detail.setVente(vente);
            detail.setPoteau(poteau);
            detail.setPrixUnitaire(request.getPrixUnitaire());
            detailVenteRepository.save(detail);
            
            details.add(detail);
            
            // Ajout au total (avec BigDecimal)
            total = total.add(request.getPrixUnitaire());
        }

        // 4. Mise à jour du montant total et de la liste des détails
        vente.setMontantTotal(total);
        vente.setDetails(details);
        venteRepository.save(vente);
        
        // 5. Forcer l'écriture en base
        venteRepository.flush();
    }

    /**
     * Récupérer l'historique des ventes pour l'affichage
     */
    @Transactional(readOnly = true)
    public List<VenteDto> getAllVentes() {
        return venteRepository.findAll().stream().map(v -> {
            VenteDto dto = new VenteDto();
            dto.setIdVente(v.getIdVente());
            dto.setDateVente(v.getDateVente());
            dto.setMontantTotal(v.getMontantTotal());
            
            // Gestion du nom du client (prénom optionnel)
            String prenom = v.getClient().getPrenom() != null ? " " + v.getClient().getPrenom() : "";
            dto.setNomClient(v.getClient().getNom() + prenom);
            
            // Nombre de poteaux dans cette vente
            dto.setNombrePoteaux(v.getDetails().size());
            return dto;
        }).collect(Collectors.toList());
    }
    
    @Transactional
    public void supprimerVente(Integer idVente) {
        Vente vente = venteRepository.findById(idVente)
                .orElseThrow(() -> new RuntimeException("Vente introuvable"));

        // 1. On remet tous les poteaux de cette vente en stock
        for (DetailVente detail : vente.getDetails()) {
            Poteau poteau = detail.getPoteau();
            // Le poteau était forcément mature, on le remet en "Prêt à vendre"
            poteau.setStatutStock(StatutPoteau.PRET_A_VENDRE); 
            poteauRepository.save(poteau);
        }

        // 2. On supprime la vente (Les détails seront supprimés en cascade)
        venteRepository.delete(vente);
        venteRepository.flush();
    }

    
    @Transactional(readOnly = true)
    public VenteDto getVenteById(Integer idVente) {
        Vente vente = venteRepository.findById(idVente)
                .orElseThrow(() -> new RuntimeException("Vente introuvable"));
        
        VenteDto dto = new VenteDto();
        dto.setIdVente(vente.getIdVente());
        dto.setDateVente(vente.getDateVente());
        dto.setMontantTotal(vente.getMontantTotal());
        String prenom = vente.getClient().getPrenom() != null ? " " + vente.getClient().getPrenom() : "";
        dto.setNomClient(vente.getClient().getNom() + prenom);
        
        // On prépare la liste des poteaux pour l'affichage
        List<String> details = new ArrayList<>();
        for (DetailVente d : vente.getDetails()) {
            details.add("N° " + d.getPoteau().getNumeroSerie() + "/" + d.getPoteau().getAnneeProduction() + 
                        " - " + d.getPoteau().getProduction().getTypePoteau().getCodeType());
        }
        dto.setDetailsPoteaux(details);
        dto.setNombrePoteaux(details.size());
        
        return dto;
    }
    
  
    /**
     * Récupérer UNIQUEMENT les poteaux prêts à être vendus (Vert)
     * pour les afficher dans le formulaire de vente.
     */
    @Transactional(readOnly = true)
    public List<Poteau> getPoteauxDisponibles() {
        return poteauRepository.findAll().stream().filter(p -> {
            long age = ChronoUnit.DAYS.between(p.getDateEntreeStock(), LocalDate.now());
            
            // On garde le poteau si :
            // - Son statut est explicitement PRET_A_VENDRE
            // - OU si son statut est EN_MATURATION mais qu'il a dépassé 21 jours (calcul à la volée)
            boolean estPret = p.getStatutStock() == StatutPoteau.PRET_A_VENDRE || 
                             (p.getStatutStock() == StatutPoteau.EN_MATURATION && age >= 21);
                             
            return estPret;
        }).collect(Collectors.toList());
    }
}