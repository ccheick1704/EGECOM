package com.egecom.App.web;

import com.egecom.App.Dto.VenteRequest;
import com.egecom.App.service.ClientService;
import com.egecom.App.service.VenteService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/ventes")
@RequiredArgsConstructor
public class VenteWebController {

    private final VenteService venteService;
    private final ClientService clientService;

    @GetMapping
    public String listeVentes(Model model) {
        model.addAttribute("ventes", venteService.getAllVentes());
        return "listevente";
    }

    @GetMapping("/nouveau")
    public String formulaireVente(Model model) {
        model.addAttribute("venteRequest", new VenteRequest());
        model.addAttribute("clients", clientService.getAllClients());
        model.addAttribute("poteauxDisponibles", venteService.getPoteauxDisponibles());
        return "formulairevente";
    }

    @PostMapping("/sauvegarder")
    public String sauvegarder(@ModelAttribute("venteRequest") VenteRequest request, Model model) {
        try {
            venteService.enregistrerVente(request);
            return "redirect:/ventes";
        } catch (RuntimeException e) {
            model.addAttribute("errorMessage", e.getMessage());
            model.addAttribute("clients", clientService.getAllClients());
            model.addAttribute("poteauxDisponibles", venteService.getPoteauxDisponibles());
            return "formulairevente";
        }
    }
    // 1. SUPPRIMER (ANNULER)
    @GetMapping("/supprimer/{id}")
    public String supprimerVente(@PathVariable Integer id) {
        venteService.supprimerVente(id);
        return "redirect:/ventes";
    }

    // 2. VOIR LES DÉTAILS (On réutilise une page HTML)
    @GetMapping("/details/{id}")
    public String detailsVente(@PathVariable Integer id, Model model) {
        model.addAttribute("vente", venteService.getVenteById(id));
        return "detailvente";
    }
}