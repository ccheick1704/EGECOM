package com.egecom.App.web;

import com.egecom.App.Dto.PosteDto;
import com.egecom.App.Dto.PosteRequest;
import com.egecom.App.enums.TypeSite;
import com.egecom.App.service.PosteService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/postes")
@RequiredArgsConstructor
public class PosteWebController {

    private final PosteService posteService;

    // 1. LISTER
    @GetMapping
    public String listePostes(Model model) {
        model.addAttribute("postes", posteService.getAllPostes());
        return "listeposte";
    }

    // 2. FORMULAIRE (Création)
    @GetMapping("/nouveau")
    public String formulaireCreation(Model model) {
        model.addAttribute("posteRequest", new PosteRequest());
        model.addAttribute("typesSite", TypeSite.values()); // Pour la liste déroulante
        return "formulaireposte";
    }

    // 3. FORMULAIRE (Modification)
    @GetMapping("/modifier/{id}")
    public String formulaireModification(@PathVariable Integer id, Model model) {
        PosteDto poste = posteService.getPosteById(id);
        
        PosteRequest request = new PosteRequest();
        request.setIdPoste(poste.getIdPoste());
        request.setLibelle(poste.getLibelle());
        request.setType(poste.getType());

        model.addAttribute("posteRequest", request);
        model.addAttribute("typesSite", TypeSite.values());
        return "formulaireposte";
    }

    // 4. SAUVEGARDER
    @PostMapping("/sauvegarder")
    public String sauvegarder(@ModelAttribute("posteRequest") PosteRequest request) {
        if (request.getIdPoste() != null) {
            posteService.modifierPoste(request.getIdPoste(), request);
        } else {
            posteService.creerPoste(request);
        }
        return "redirect:/postes";
    }

    // 5. SUPPRIMER
    @GetMapping("/supprimer/{id}")
    public String supprimer(@PathVariable Integer id) {
        posteService.supprimerPoste(id);
        return "redirect:/postes";
    }
}