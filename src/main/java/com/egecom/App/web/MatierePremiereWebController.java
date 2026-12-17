package com.egecom.App.web;

import com.egecom.App.Dto.MatierePremiereDto;
import com.egecom.App.Dto.MatierePremiereRequest;
import com.egecom.App.service.MatierePremiereService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/matieres")
@RequiredArgsConstructor
public class MatierePremiereWebController {

    private final MatierePremiereService matierePremiereService;

    // 1. LISTER LES MATIÈRES PREMIÈRES
    @GetMapping
    public String listeMatieres(Model model) {
        model.addAttribute("matieres", matierePremiereService.getAll());
        return "listematiere";
    }

    // 2. AFFICHER LE FORMULAIRE DE CRÉATION
    @GetMapping("/nouveau")
    public String formulaireCreation(Model model) {
        model.addAttribute("matiereRequest", new MatierePremiereRequest());
        return "formulairematiere";
    }

    // 3. AFFICHER LE FORMULAIRE DE MODIFICATION
    @GetMapping("/modifier/{id}")
    public String formulaireModification(@PathVariable Integer id, Model model) {
        // On récupère les données existantes
        MatierePremiereDto matiere = matierePremiereService.getById(id);
        
        // On les transfère dans le Request pour pré-remplir le formulaire
        MatierePremiereRequest request = new MatierePremiereRequest(
            matiere.getIdMatiere(),
            matiere.getDesignation(),
            matiere.getUnite(),
            matiere.getStockActuel()
        );
        
        model.addAttribute("matiereRequest", request);
        return "formulairematiere";
    }

    // 4. SAUVEGARDER (Création ou Modification)
    @PostMapping("/sauvegarder")
    public String sauvegarder(@ModelAttribute("matiereRequest") MatierePremiereRequest request) {
        matierePremiereService.sauvegarder(request);
        return "redirect:/matieres";
    }

    // 5. SUPPRIMER
    @GetMapping("/supprimer/{id}")
    public String supprimer(@PathVariable Integer id) {
        matierePremiereService.supprimer(id);
        return "redirect:/matieres";
    }
}