package com.egecom.App.service;

import com.egecom.App.Dto.TransfertDto;
import com.egecom.App.Dto.TransfertRequest;
import com.egecom.App.entity.Poteau;
import com.egecom.App.entity.Site;
import com.egecom.App.entity.Transfert;
import com.egecom.App.enums.StatutPoteau;
import com.egecom.App.enums.TypeSite;
import com.egecom.App.repository.PoteauRepository;
import com.egecom.App.repository.SiteRepository;
import com.egecom.App.repository.TransfertRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TransfertService {

    private final TransfertRepository transfertRepository;
    private final PoteauRepository poteauRepository;
    private final SiteRepository siteRepository;

    // =========================================================
    // 1. ENREGISTRER UN TRANSFERT
    // =========================================================
    @Transactional
    public void enregistrerTransfert(TransfertRequest request, String auteur) {

        if (request.getIdPoteaux() == null || request.getIdPoteaux().isEmpty()) {
            throw new RuntimeException("Sélectionnez au moins un poteau à transférer.");
        }

        Site source = siteRepository.findById(request.getIdSiteSource())
                .orElseThrow(() -> new RuntimeException("Site source introuvable"));
        Site destination = siteRepository.findById(request.getIdSiteDestination())
                .orElseThrow(() -> new RuntimeException("Site destination introuvable"));

        if (source.getIdSite().equals(destination.getIdSite())) {
            throw new RuntimeException("Le site source et le site destination doivent être différents.");
        }
        if (destination.getType() != TypeSite.ENTREPOT) {
            throw new RuntimeException("La destination doit être un entrepôt (type ENTREPOT).");
        }

        LocalDate today = LocalDate.now();
        List<Poteau> selection = new ArrayList<>();

        for (Integer idPoteau : request.getIdPoteaux()) {

            Poteau p = poteauRepository.findById(idPoteau)
                    .orElseThrow(() -> new RuntimeException("Poteau introuvable : " + idPoteau));

            // 1) Le poteau doit être dans le site source
            if (p.getSite() == null || !p.getSite().getIdSite().equals(source.getIdSite())) {
                throw new RuntimeException("Le poteau n°" + p.getNumeroSerie()
                        + " n'est pas dans le site source.");
            }

            // 2) Le poteau ne doit pas être vendu ou endommagé
            if (p.getStatutStock() == StatutPoteau.VENDU
                    || p.getStatutStock() == StatutPoteau.ENDOMMAGE) {
                throw new RuntimeException("Le poteau n°" + p.getNumeroSerie()
                        + " ne peut pas être transféré (vendu ou endommagé).");
            }

            // 3) ⚠️ Règle : uniquement les poteaux ayant 21 jours et plus
            long age = ChronoUnit.DAYS.between(p.getDateEntreeStock(), today);
            if (age < 21) {
                throw new RuntimeException("Le poteau n°" + p.getNumeroSerie()
                        + " n'a que " + age + " jours (minimum 21 jours requis pour un transfert).");
            }

            // 4) Unicité à destination : (numero_serie, date_entree_stock, id_site)
            if (poteauRepository.existsByNumeroSerieAndDateEntreeStockAndSiteIdSite(
                    p.getNumeroSerie(), p.getDateEntreeStock(), destination.getIdSite())) {
                throw new RuntimeException("Un poteau n°" + p.getNumeroSerie()
                        + " daté du " + p.getDateEntreeStock()
                        + " existe déjà dans cet entrepôt.");
            }

            selection.add(p);
        }

        // Créer le transfert
        Transfert transfert = new Transfert();
        transfert.setDateTransfert(LocalDateTime.now());
        transfert.setSiteSource(source);
        transfert.setSiteDestination(destination);
        transfert.setAuteur(auteur);
        transfert.setObservation(request.getObservation());
        transfert.setPoteaux(selection);
        transfertRepository.save(transfert);

        // Déplacer les poteaux vers l'entrepôt
        for (Poteau p : selection) {
            p.setSite(destination);
            poteauRepository.save(p);
        }

        transfertRepository.flush();
        poteauRepository.flush();
    }

    // =========================================================
    // 2. LISTER TOUS LES TRANSFERTS (Vue DG)
    // =========================================================
    @Transactional(readOnly = true)
    public List<TransfertDto> getAllTransferts() {
        return transfertRepository.findAll()
                .stream()
                .sorted((a, b) -> b.getDateTransfert().compareTo(a.getDateTransfert()))
                .map(t -> convertirEnDto(t, false))
                .collect(Collectors.toList());
    }

    // =========================================================
    // 3. LISTER LES TRANSFERTS D'UN SITE (source ou destination)
    // =========================================================
    @Transactional(readOnly = true)
    public List<TransfertDto> getTransfertsPourSite(Integer idSite) {
        if (idSite == null) return getAllTransferts();

        return transfertRepository
                .findBySiteSourceIdSiteOrSiteDestinationIdSiteOrderByDateTransfertDesc(idSite, idSite)
                .stream()
                .map(t -> convertirEnDto(t, false))
                .collect(Collectors.toList());
    }

    // =========================================================
    // 4. RÉCUPÉRER UN TRANSFERT PAR ID (Détails)
    // =========================================================
    @Transactional(readOnly = true)
    public TransfertDto getTransfertById(Integer id) {
        Transfert t = transfertRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Transfert introuvable"));
        return convertirEnDto(t, true);
    }

    // =========================================================
    // 5. ANNULER UN TRANSFERT (remet les poteaux au site source)
    // =========================================================
    @Transactional
    public void annulerTransfert(Integer id) {
        Transfert t = transfertRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Transfert introuvable"));

        if (t.getPoteaux() != null) {
            for (Poteau p : t.getPoteaux()) {
                p.setSite(t.getSiteSource());
                poteauRepository.save(p);
            }
        }

        transfertRepository.delete(t);
        transfertRepository.flush();
        poteauRepository.flush();
    }

    // =========================================================
    // 6. MAPPER
    // =========================================================
    private TransfertDto convertirEnDto(Transfert t, boolean avecDetails) {
        TransfertDto dto = new TransfertDto();
        dto.setIdTransfert(t.getIdTransfert());
        dto.setDateTransfert(t.getDateTransfert());
        dto.setNomSiteSource(t.getSiteSource() != null ? t.getSiteSource().getNom() : "");
        dto.setNomSiteDestination(t.getSiteDestination() != null ? t.getSiteDestination().getNom() : "");
        dto.setAuteur(t.getAuteur());
        dto.setObservation(t.getObservation());
        dto.setNombrePoteaux(t.getPoteaux() != null ? t.getPoteaux().size() : 0);

        if (avecDetails && t.getPoteaux() != null) {
            List<String> details = new ArrayList<>();
            for (Poteau p : t.getPoteaux()) {
                String codeType = (p.getProduction() != null
                        && p.getProduction().getTypePoteau() != null)
                        ? p.getProduction().getTypePoteau().getCodeType() : "?";
                details.add("N° " + p.getNumeroSerie() + "/" + p.getAnneeProduction()
                        + " - " + codeType
                        + " - " + p.getDateEntreeStock());
            }
            dto.setDetailsPoteaux(details);
        }

        return dto;
    }
}