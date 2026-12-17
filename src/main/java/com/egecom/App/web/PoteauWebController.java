package com.egecom.App.web;

import com.egecom.App.Dto.PoteauDto;
import com.egecom.App.Dto.RecyclageRequest;
import com.egecom.App.security.CustomUserDetails;
import com.egecom.App.service.PoteauService;
import com.egecom.App.service.TypePoteauService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/stocks")
@RequiredArgsConstructor
public class PoteauWebController {

    private final PoteauService poteauService;
    private final TypePoteauService typePoteauService;

    // 1. AFFICHER LA LISTE DU STOCK (Filtrée par Usine si Chef d'Usine)
    @GetMapping
    public String listeStock(@AuthenticationPrincipal CustomUserDetails user, Model model) {
        
        if (user != null && user.getIdSite() != null) {
            // C'est un Chef d'Usine : on affiche uniquement son stock
            model.addAttribute("poteaux", poteauService.getPoteauxBySite(user.getIdSite()));
            model.addAttribute("nomSiteActuel", user.getNomSite());
        } else {
            // C'est le DG : on affiche tout le stock
            model.addAttribute("poteaux", poteauService.getAllPoteaux());
            model.addAttribute("nomSiteActuel", "Toutes les usines (Vue DG)");
        }
        
        return "listestock";
    }

    // 2. ACTION : SIGNALER UNE CASSE
    @GetMapping("/signaler-casse/{id}")
    public String signalerCasse(@PathVariable Integer id) {
        try {
            poteauService.marquerEndommage(id);
        } catch (RuntimeException e) {
            System.err.println("Erreur : " + e.getMessage());
        }
        return "redirect:/stocks";
    }

    // 3. ACTION : AFFICHER LE FORMULAIRE DE RECYCLAGE
    @GetMapping("/recycler/{id}")
    public String formulaireRecyclage(@PathVariable Integer id, Model model) {
        PoteauDto ancienPoteau = poteauService.getPoteauById(id);
        
        RecyclageRequest request = new RecyclageRequest();
        request.setIdPoteauEndommage(id);
        
        model.addAttribute("recyclageRequest", request);
        model.addAttribute("ancienPoteau", ancienPoteau);
        model.addAttribute("typesPoteaux", typePoteauService.getAllTypesPoteaux());
        
        return "formulaireendommagement";
    }

    // 4. ACTION : TRAITER LE RECYCLAGE
    @PostMapping("/recycler")
    public String traiterRecyclage(@ModelAttribute("recyclageRequest") RecyclageRequest request, Model model) {
        try {
            poteauService.recyclerPoteau(request);
            return "redirect:/stocks"; 
        } catch (RuntimeException e) {
            model.addAttribute("errorMessage", e.getMessage());
            model.addAttribute("ancienPoteau", poteauService.getPoteauById(request.getIdPoteauEndommage()));
            model.addAttribute("typesPoteaux", typePoteauService.getAllTypesPoteaux());
            return "formulaireendommagement";
        }
    }
}