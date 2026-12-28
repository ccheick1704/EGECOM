package com.egecom.App.service;

import com.egecom.App.Dto.LigneVenteDetailDto;
import com.egecom.App.Dto.LigneVenteRequest;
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
import java.util.Comparator;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class VenteService {

    private final VenteRepository venteRepository;
    private final DetailVenteRepository detailVenteRepository;
    private final ClientRepository clientRepository;
    private final PoteauRepository poteauRepository;
    private final SiteRepository siteRepository;

    // =========================================================
    // 1. ENREGISTRER UNE VENTE
    // =========================================================
    @Transactional
    public void enregistrerVente(VenteRequest request) {

        if (request.getLignes() == null || request.getLignes().isEmpty()) {
            throw new RuntimeException("Vous devez ajouter au moins une ligne de vente.");
        }

        // --- Client (existant ou nouveau) ---
        Client client;
        if (request.isEstNouveauClient()) {
            client = new Client();
            client.setNom(request.getNomNouveauClient());
            client.setPrenom(request.getPrenomNouveauClient());
            client.setTelephone(request.getTelephoneNouveauClient());
            client.setAdresse(request.getAdresseNouveauClient());
            client = clientRepository.save(client);
        } else {
            client = clientRepository.findById(request.getIdClient())
                    .orElseThrow(() -> new RuntimeException("Client introuvable"));
        }

        // --- Site de vente ---
        Site site = siteRepository.findById(request.getIdSite())
                .orElseThrow(() -> new RuntimeException("Site introuvable"));

        // --- En-tête de la vente ---
        Vente vente = new Vente();
        vente.setDateVente(LocalDateTime.now());
        vente.setClient(client);
        vente.setSite(site);
        vente.setMontantTotal(BigDecimal.ZERO);
        vente = venteRepository.save(vente);

        BigDecimal total = BigDecimal.ZERO;
        List<DetailVente> details = new ArrayList<>();
        Set<Integer> poteauxDejaVendus = new HashSet<>();

        // --- Lignes de vente ---
        for (LigneVenteRequest ligne : request.getLignes()) {

            if (ligne.getIdPoteaux() == null || ligne.getIdPoteaux().isEmpty()) {
                continue; // ligne vide ignorée
            }
            if (ligne.getPrixUnitaire() == null
                    || ligne.getPrixUnitaire().compareTo(BigDecimal.ZERO) < 0) {
                throw new RuntimeException("Le prix unitaire est obligatoire et doit être positif.");
            }

            for (Integer idPoteau : ligne.getIdPoteaux()) {

                if (!poteauxDejaVendus.add(idPoteau)) {
                    throw new RuntimeException("Le poteau ID " + idPoteau + " est sélectionné deux fois.");
                }

                Poteau p = poteauRepository.findById(idPoteau)
                        .orElseThrow(() -> new RuntimeException("Poteau introuvable : " + idPoteau));

                // Sécurité : statut
                if (p.getStatutStock() == StatutPoteau.VENDU
                        || p.getStatutStock() == StatutPoteau.ENDOMMAGE) {
                    throw new RuntimeException("Le poteau n°" + p.getNumeroSerie()
                            + " est déjà vendu ou endommagé.");
                }

                // Sécurité : âge >= 21 jours
                long age = ChronoUnit.DAYS.between(p.getDateEntreeStock(), LocalDate.now());
                if (age < 21) {
                    throw new RuntimeException("Le poteau n°" + p.getNumeroSerie()
                            + " n'a pas encore 21 jours (âge : " + age + " jours).");
                }

                // Sécurité : site
                if (p.getSite() == null || !p.getSite().getIdSite().equals(site.getIdSite())) {
                    throw new RuntimeException("Le poteau n°" + p.getNumeroSerie()
                            + " n'appartient pas à cette usine.");
                }

                // Sécurité : type
                if (p.getProduction() == null
                        || p.getProduction().getTypePoteau() == null
                        || !p.getProduction().getTypePoteau().getIdType().equals(ligne.getIdType())) {
                    throw new RuntimeException("Le poteau n°" + p.getNumeroSerie()
                            + " n'est pas du type sélectionné.");
                }

                // Passage en VENDU
                p.setStatutStock(StatutPoteau.VENDU);
                poteauRepository.save(p);

                // Détail
                DetailVente d = new DetailVente();
                d.setVente(vente);
                d.setPoteau(p);
                d.setPrixUnitaire(ligne.getPrixUnitaire());
                detailVenteRepository.save(d);
                details.add(d);
            }

            BigDecimal ligneTotal = ligne.getPrixUnitaire()
                    .multiply(BigDecimal.valueOf(ligne.getIdPoteaux().size()));
            total = total.add(ligneTotal);
        }

        if (details.isEmpty()) {
            throw new RuntimeException("Aucun poteau sélectionné pour la vente.");
        }

        vente.setMontantTotal(total);
        vente.setDetails(details);
        venteRepository.save(vente);
        venteRepository.flush();
    }

    // =========================================================
    // 2. LISTER TOUTES LES VENTES (Vue DG)
    // =========================================================
    @Transactional(readOnly = true)
    public List<VenteDto> getAllVentes() {
        return venteRepository.findAll()
                .stream()
                .sorted(Comparator.comparing(Vente::getDateVente).reversed())
                .map(v -> convertirEnDto(v, false))
                .collect(Collectors.toList());
    }

    // =========================================================
    // 3. LISTER LES VENTES D'UN SITE (Vue Chef d'Usine)
    // =========================================================
    @Transactional(readOnly = true)
    public List<VenteDto> getVentesBySite(Integer idSite) {
        return venteRepository.findBySiteIdSiteOrderByDateVenteDesc(idSite)
                .stream()
                .map(v -> convertirEnDto(v, false))
                .collect(Collectors.toList());
    }

    // =========================================================
    // 4. RÉCUPÉRER UNE VENTE PAR ID (Détails / facture)
    // =========================================================
    @Transactional(readOnly = true)
    public VenteDto getVenteById(Integer idVente) {
        Vente vente = venteRepository.findById(idVente)
                .orElseThrow(() -> new RuntimeException("Vente introuvable"));
        return convertirEnDto(vente, true);
    }

    // =========================================================
    // 5. ANNULER UNE VENTE
    // =========================================================
    @Transactional
    public void supprimerVente(Integer idVente) {
        Vente vente = venteRepository.findById(idVente)
                .orElseThrow(() -> new RuntimeException("Vente introuvable"));

        if (vente.getDetails() != null) {
            for (DetailVente d : vente.getDetails()) {
                Poteau p = d.getPoteau();
                if (p != null && p.getStatutStock() == StatutPoteau.VENDU) {
                    p.setStatutStock(StatutPoteau.PRET_A_VENDRE);
                    poteauRepository.save(p);
                }
            }
        }

        venteRepository.delete(vente);
        venteRepository.flush();
    }

    // =========================================================
    // 6. MAPPER
    // =========================================================
    private VenteDto convertirEnDto(Vente v, boolean avecDetails) {
        VenteDto dto = new VenteDto();
        dto.setIdVente(v.getIdVente());
        dto.setDateVente(v.getDateVente());
        dto.setMontantTotal(v.getMontantTotal());

        String prenom = (v.getClient() != null && v.getClient().getPrenom() != null)
                ? " " + v.getClient().getPrenom() : "";
        dto.setNomClient((v.getClient() != null ? v.getClient().getNom() : "") + prenom);

        if (v.getDetails() != null) {
            dto.setNombrePoteaux(v.getDetails().size());

            if (avecDetails) {

                // Regroupement par (type de poteau + prix unitaire)
                Map<String, LigneVenteDetailDto> map = new LinkedHashMap<>();

                for (DetailVente d : v.getDetails()) {
                    Poteau p = d.getPoteau();
                    String codeType = (p.getProduction() != null
                            && p.getProduction().getTypePoteau() != null)
                            ? p.getProduction().getTypePoteau().getCodeType() : "?";

                    String key = codeType + "|" + d.getPrixUnitaire();
                    LigneVenteDetailDto ligne = map.get(key);

                    if (ligne == null) {
                        ligne = new LigneVenteDetailDto();
                        ligne.setCodeType(codeType);
                        ligne.setPrixUnitaire(d.getPrixUnitaire());
                        ligne.setQuantite(0);
                        ligne.setMontant(BigDecimal.ZERO);
                        ligne.setNumerosSerie(new ArrayList<>());
                        map.put(key, ligne);
                    }

                    ligne.setQuantite(ligne.getQuantite() + 1);
                    ligne.setMontant(ligne.getMontant().add(d.getPrixUnitaire()));
                    ligne.getNumerosSerie().add(p.getNumeroSerie() + "/" + p.getAnneeProduction());
                }

                dto.setLignesDetail(new ArrayList<>(map.values()));

                // Compatibilité : liste simple (une ligne par poteau)
                List<String> flat = new ArrayList<>();
                for (DetailVente d : v.getDetails()) {
                    Poteau p = d.getPoteau();
                    String codeType = (p.getProduction() != null
                            && p.getProduction().getTypePoteau() != null)
                            ? p.getProduction().getTypePoteau().getCodeType() : "?";
                    flat.add("N° " + p.getNumeroSerie() + "/" + p.getAnneeProduction()
                            + " - " + codeType
                            + " - " + d.getPrixUnitaire() + " FCFA");
                }
                dto.setDetailsPoteaux(flat);
            }
        } else {
            dto.setNombrePoteaux(0);
        }

        return dto;
    }
}