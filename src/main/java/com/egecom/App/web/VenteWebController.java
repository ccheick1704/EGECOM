package com.egecom.App.web;

import com.egecom.App.Dto.LigneVenteRequest;
import com.egecom.App.Dto.PoteauDto;
import com.egecom.App.Dto.VenteDto;
import com.egecom.App.Dto.VenteRequest;
import com.egecom.App.security.CustomUserDetails;
import com.egecom.App.service.ClientService;
import com.egecom.App.service.PoteauService;
import com.egecom.App.service.SiteService;
import com.egecom.App.service.TypePoteauService;
import com.egecom.App.service.VenteService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/ventes")
@RequiredArgsConstructor
public class VenteWebController {

    private final VenteService venteService;
    private final ClientService clientService;
    private final SiteService siteService;
    private final TypePoteauService typePoteauService;
    private final PoteauService poteauService;

    // 1. LISTE DES VENTES (filtrée par site si chef d'usine)
    @GetMapping
    public String listeVentes(@AuthenticationPrincipal CustomUserDetails user, Model model) {
        Integer siteId = (user != null) ? user.getIdSite() : null;

        List<VenteDto> ventes = (siteId != null)
                ? venteService.getVentesBySite(siteId)
                : venteService.getAllVentes();

        model.addAttribute("ventes", ventes);
        return "listevente";
    }

    // 2. FORMULAIRE DE CRÉATION
    @GetMapping("/nouveau")
    public String formulaireVente(@AuthenticationPrincipal CustomUserDetails user, Model model) {
        VenteRequest request = new VenteRequest();
        List<LigneVenteRequest> lignes = new ArrayList<>();
        lignes.add(new LigneVenteRequest());
        request.setLignes(lignes);

        Integer siteId = (user != null) ? user.getIdSite() : null;

        if (siteId != null) {
            request.setIdSite(siteId);
            model.addAttribute("nomSiteActuel", user.getNomSite());
            model.addAttribute("isLocked", true);
        } else {
            model.addAttribute("nomSiteActuel", "Sélectionnez une usine (DG)");
            model.addAttribute("isLocked", false);
        }

        // Poteaux disponibles (filtrés par usine si chef d'usine, sinon tous)
        List<PoteauDto> poteaux = (siteId != null)
                ? poteauService.getPoteauxBySite(siteId)
                : poteauService.getAllPoteaux();

        model.addAttribute("venteRequest", request);
        model.addAttribute("clients", clientService.getAllClients());
        model.addAttribute("sites", siteService.getAllSites());
        model.addAttribute("typesPoteaux", typePoteauService.getAllTypesPoteaux());
        model.addAttribute("poteaux", poteaux);
        return "formulairevente";
    }

    // 3. SAUVEGARDER
    @PostMapping("/sauvegarder")
    public String sauvegarder(@ModelAttribute("venteRequest") VenteRequest request, Model model) {
        try {
            venteService.enregistrerVente(request);
            return "redirect:/ventes";
        } catch (RuntimeException e) {
            model.addAttribute("errorMessage", e.getMessage());
            model.addAttribute("venteRequest", request);
            model.addAttribute("clients", clientService.getAllClients());
            model.addAttribute("sites", siteService.getAllSites());
            model.addAttribute("typesPoteaux", typePoteauService.getAllTypesPoteaux());
            model.addAttribute("poteaux",
                    (request.getIdSite() != null
                            ? poteauService.getPoteauxBySite(request.getIdSite())
                            : poteauService.getAllPoteaux()));
            return "formulairevente";
        }
    }

    // 4. DÉTAILS D'UNE VENTE
    @GetMapping("/details/{id}")
    public String detailsVente(@PathVariable Integer id, Model model) {
        model.addAttribute("vente", venteService.getVenteById(id));
        return "detailvente";
    }

    // 5. ANNULER / SUPPRIMER
    @GetMapping("/supprimer/{id}")
    public String supprimer(@PathVariable Integer id) {
        venteService.supprimerVente(id);
        return "redirect:/ventes";
    }
}