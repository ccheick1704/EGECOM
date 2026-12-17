package com.egecom.App.web;

import com.egecom.App.Dto.SiteDto;
import com.egecom.App.Dto.SiteRequest;
import com.egecom.App.enums.TypeSite;
import com.egecom.App.service.SiteService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/sites")
@RequiredArgsConstructor
public class SiteWebController {

    private final SiteService siteService;

    // 1. LISTER
    @GetMapping
    public String listeSites(Model model) {
        model.addAttribute("sites", siteService.getAllSites());
        return "listesite";
    }

    // 2. FORMULAIRE (Création)
    @GetMapping("/nouveau")
    public String formulaireCreation(Model model) {
        model.addAttribute("siteRequest", new SiteRequest());
        model.addAttribute("typesSite", TypeSite.values());
        return "formulairesite";
    }

    // 3. FORMULAIRE (Modification)
    @GetMapping("/modifier/{id}")
    public String formulaireModification(@PathVariable Integer id, Model model) {
        SiteDto site = siteService.getSiteById(id);
        SiteRequest request = new SiteRequest();
        request.setIdSite(site.getIdSite());
        request.setNom(site.getNom());
        request.setType(site.getType());

        model.addAttribute("siteRequest", request);
        model.addAttribute("typesSite", TypeSite.values());
        return "formulairesite";
    }

    // 4. SAUVEGARDER (Gère la création ET la modification)
    @PostMapping("/sauvegarder")
    public String sauvegarder(@ModelAttribute("siteRequest") SiteRequest request) {
        if (request.getIdSite() != null) {
            siteService.modifierSite(request.getIdSite(), request); // Modification
        } else {
            siteService.creerSite(request); // Création
        }
        return "redirect:/sites";
    }

    // 5. SUPPRIMER
    @GetMapping("/supprimer/{id}")
    public String supprimer(@PathVariable Integer id) {
        siteService.supprimerSite(id);
        return "redirect:/sites";
    }
}