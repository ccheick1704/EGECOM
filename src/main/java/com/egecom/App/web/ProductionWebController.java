package com.egecom.App.web;

import com.egecom.App.Dto.ProductionDto;
import com.egecom.App.Dto.ProductionRequest;
import com.egecom.App.security.CustomUserDetails;
import com.egecom.App.service.ProductionService;
import com.egecom.App.service.SiteService;
import com.egecom.App.service.TypePoteauService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/productions")
@RequiredArgsConstructor
public class ProductionWebController {

    private final ProductionService productionService;
    private final TypePoteauService typePoteauService;
    private final SiteService siteService;

    // 1. AFFICHER L'HISTORIQUE (filtre par site + recherche par type)
    @GetMapping
    public String listeProductions(
            @RequestParam(value = "siteId", required = false) Integer siteId,
            @AuthenticationPrincipal CustomUserDetails user,
            Model model) {

        if (user != null && user.getIdSite() != null) {
            siteId = user.getIdSite();
        }

        List<ProductionDto> productions;
        if (siteId != null) {
            productions = productionService.getProductionsBySite(siteId);
        } else {
            productions = productionService.getAllProductions();
        }

        model.addAttribute("productions", productions);
        model.addAttribute("sites", siteService.getAllSites());
        model.addAttribute("siteIdActuel", siteId);
        return "listeproduction";
    }

    // 2. AFFICHER LE FORMULAIRE DE CRÉATION (Verrouillé automatiquement)
    @GetMapping("/nouveau")
    public String formulaireCreation(@AuthenticationPrincipal CustomUserDetails user, Model model) {
        ProductionRequest request = new ProductionRequest();

        if (user != null && user.getIdSite() != null) {
            request.setIdSite(user.getIdSite());
            model.addAttribute("nomSiteActuel", user.getNomSite());
            model.addAttribute("isLocked", true);
        } else {
            model.addAttribute("nomSiteActuel", "Sélectionnez une usine (DG)");
            model.addAttribute("isLocked", false);
        }

        model.addAttribute("productionRequest", request);
        model.addAttribute("typesPoteaux", typePoteauService.getAllTypesPoteaux());
        model.addAttribute("sites", siteService.getAllSites());

        return "formulaireproduction";
    }

    // 3. AFFICHER LE FORMULAIRE DE MODIFICATION
    @GetMapping("/modifier/{id}")
    public String formulaireModification(@PathVariable Integer id, Model model) {
        ProductionDto prod = productionService.getProductionById(id);

        ProductionRequest request = new ProductionRequest();
        request.setIdProduction(prod.getIdProduction());
        request.setNumeroSerie(prod.getNumeroSerie());
        request.setDateProduction(prod.getDateFabrication().toLocalDate());
        request.setIdType(prod.getIdType());
        request.setIdSite(prod.getIdSite());

        String nomSite = siteService.getAllSites().stream()
                .filter(s -> s.getIdSite().equals(prod.getIdSite()))
                .map(s -> s.getNom())
                .findFirst().orElse("Site Inconnu");

        model.addAttribute("nomSiteActuel", nomSite);
        model.addAttribute("isLocked", true);

        model.addAttribute("productionRequest", request);
        model.addAttribute("typesPoteaux", typePoteauService.getAllTypesPoteaux());
        model.addAttribute("sites", siteService.getAllSites());

        return "formulaireproduction";
    }

    // 4. SAUVEGARDER (Création ou Modification)
    @PostMapping("/sauvegarder")
    public String sauvegarder(@ModelAttribute("productionRequest") ProductionRequest request, Model model) {
        try {
            if (request.getIdProduction() != null) {
                productionService.modifierProduction(request.getIdProduction(), request);
            } else {
                productionService.creerProduction(request);
            }
            return "redirect:/productions";

        } catch (RuntimeException e) {
            model.addAttribute("errorMessage", e.getMessage());
            model.addAttribute("typesPoteaux", typePoteauService.getAllTypesPoteaux());
            model.addAttribute("sites", siteService.getAllSites());
            model.addAttribute("nomSiteActuel", "Site en cours");
            model.addAttribute("isLocked", true);

            return "formulaireproduction";
        }
    }

    // 5. SUPPRIMER
    @GetMapping("/supprimer/{id}")
    public String supprimer(@PathVariable Integer id) {
        productionService.supprimerProduction(id);
        return "redirect:/productions";
    }
}