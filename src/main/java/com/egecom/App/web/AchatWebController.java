package com.egecom.App.web;

import com.egecom.App.Dto.AchatRequest;
import com.egecom.App.Dto.DetailAchatRequest;
import com.egecom.App.service.AchatService;
import com.egecom.App.service.FournisseurService;
import com.egecom.App.service.MatierePremiereService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/achats")
@RequiredArgsConstructor
public class AchatWebController {

    private final AchatService achatService;
    private final FournisseurService fournisseurService;
    private final MatierePremiereService matiereService;

    @GetMapping
    public String listeAchats(Model model) {
        model.addAttribute("achats", achatService.getAllAchats());
        return "listeachat";
    }

    @GetMapping("/nouveau")
    public String formulaireAchat(Model model) {
        AchatRequest request = new AchatRequest();
        
        // On génère une ligne de saisie pour CHAQUE matière première existante
        List<DetailAchatRequest> details = matiereService.getAll().stream()
                .map(m -> new DetailAchatRequest(m.getIdMatiere(), BigDecimal.ZERO, BigDecimal.ZERO))
                .collect(Collectors.toList());
        request.setDetails(details);

        model.addAttribute("achatRequest", request);
        model.addAttribute("fournisseurs", fournisseurService.getAll());
        model.addAttribute("matieres", matiereService.getAll()); // Pour afficher les noms dans le tableau
        return "formulaireachat";
    }
    
    // ROUTE : ANNULER UN ACHAT
    @GetMapping("/supprimer/{id}")
    public String supprimerAchat(@PathVariable Integer id, org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes) {
        try {
            achatService.supprimerAchat(id);
            redirectAttributes.addFlashAttribute("successMessage", "L'achat a été annulé et le stock mis à jour.");
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/achats";
    }

    @PostMapping("/sauvegarder")
    public String sauvegarder(@ModelAttribute("achatRequest") AchatRequest request, Model model) {
        try {
            achatService.enregistrerAchat(request);
            return "redirect:/achats";
        } catch (RuntimeException e) {
            model.addAttribute("errorMessage", e.getMessage());
            model.addAttribute("fournisseurs", fournisseurService.getAll());
            model.addAttribute("matieres", matiereService.getAll());
            return "formulaireachat";
        }
    }
}