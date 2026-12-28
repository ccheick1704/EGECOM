package com.egecom.App.web;

import com.egecom.App.Dto.PoteauDto;
import com.egecom.App.Dto.SiteDto;
import com.egecom.App.Dto.TransfertRequest;
import com.egecom.App.enums.TypeSite;
import com.egecom.App.security.CustomUserDetails;
import com.egecom.App.service.PoteauService;
import com.egecom.App.service.SiteService;
import com.egecom.App.service.TransfertService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/transferts")
@RequiredArgsConstructor
public class TransfertWebController {

    private final TransfertService transfertService;
    private final PoteauService poteauService;
    private final SiteService siteService;

    // 1. HISTORIQUE
    @GetMapping
    public String listeTransferts(@AuthenticationPrincipal CustomUserDetails user, Model model) {
        Integer siteId = (user != null) ? user.getIdSite() : null;
        model.addAttribute("transferts", transfertService.getTransfertsPourSite(siteId));
        return "listetransfert";
    }

    // 2. FORMULAIRE
    @GetMapping("/nouveau")
    public String formulaireTransfert(@AuthenticationPrincipal CustomUserDetails user, Model model) {
        TransfertRequest request = new TransfertRequest();
        Integer siteId = (user != null) ? user.getIdSite() : null;

        if (siteId != null) {
            request.setIdSiteSource(siteId);
            model.addAttribute("isLocked", true);
            model.addAttribute("nomSiteSource", user.getNomSite());
        } else {
            model.addAttribute("isLocked", false);
        }

        // Sites (DTO, pas entité)
        List<SiteDto> sites = siteService.getAllSites();

        List<SiteDto> entrepots = new ArrayList<>();
        for (SiteDto s : sites) {
            if (s.getType() == TypeSite.ENTREPOT) {
                entrepots.add(s);
            }
        }

        List<PoteauDto> poteaux = (siteId != null)
                ? poteauService.getPoteauxBySite(siteId)
                : poteauService.getAllPoteaux();

        model.addAttribute("transfertRequest", request);
        model.addAttribute("sitesSource", sites);
        model.addAttribute("entrepots", entrepots);
        model.addAttribute("poteaux", poteaux);
        return "formulairetransfert";
    }

    // 3. SAUVEGARDER
    @PostMapping("/sauvegarder")
    public String sauvegarder(@ModelAttribute("transfertRequest") TransfertRequest request,
                              @AuthenticationPrincipal CustomUserDetails user,
                              Model model) {
        try {
            String auteur = (user != null) ? user.getUsername() : "système";
            transfertService.enregistrerTransfert(request, auteur);
            return "redirect:/transferts";
        } catch (RuntimeException e) {
            model.addAttribute("errorMessage", e.getMessage());
            model.addAttribute("transfertRequest", request);

            List<SiteDto> sites = siteService.getAllSites();
            List<SiteDto> entrepots = new ArrayList<>();
            for (SiteDto s : sites) {
                if (s.getType() == TypeSite.ENTREPOT) {
                    entrepots.add(s);
                }
            }

            Integer siteId = (request.getIdSiteSource() != null)
                    ? request.getIdSiteSource()
                    : (user != null ? user.getIdSite() : null);

            List<PoteauDto> poteaux = (siteId != null)
                    ? poteauService.getPoteauxBySite(siteId)
                    : poteauService.getAllPoteaux();

            model.addAttribute("sitesSource", sites);
            model.addAttribute("entrepots", entrepots);
            model.addAttribute("poteaux", poteaux);
            model.addAttribute("isLocked", user != null && user.getIdSite() != null);
            model.addAttribute("nomSiteSource", user != null ? user.getNomSite() : "");
            return "formulairetransfert";
        }
    }

    // 4. DÉTAILS
    @GetMapping("/details/{id}")
    public String detailsTransfert(@PathVariable Integer id, Model model) {
        model.addAttribute("transfert", transfertService.getTransfertById(id));
        return "detailtransfert";
    }

    // 5. ANNULER
    @GetMapping("/supprimer/{id}")
    public String annulerTransfert(@PathVariable Integer id) {
        transfertService.annulerTransfert(id);
        return "redirect:/transferts";
    }
}