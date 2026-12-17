package com.egecom.App.web;

import com.egecom.App.Dto.EmployeDto;
import com.egecom.App.Dto.EmployeRequest;
import com.egecom.App.service.EmployeService;
import com.egecom.App.service.PosteService;
import com.egecom.App.service.SiteService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/employes")
@RequiredArgsConstructor
public class EmployeWebController {

    private final EmployeService employeService;
    private final SiteService siteService;
    private final PosteService posteService;

    // 1. AFFICHER LA LISTE
    @GetMapping
    public String listeEmployes(Model model) {
        model.addAttribute("employes", employeService.getAllEmployes());
        return "listeemploye"; // Retourne listeemploye.html
    }

    // 2. AFFICHER LE FORMULAIRE (Création)
    @GetMapping("/nouveau")
    public String formulaireCreation(Model model) {
        model.addAttribute("employeRequest", new EmployeRequest()); 
        model.addAttribute("sites", siteService.getAllSites());
        model.addAttribute("postes", posteService.getAllPostes());
        return "formulaireemploye"; // Retourne formulaireemploye.html
    }

    // 3. AFFICHER LE FORMULAIRE (Modification)
    @GetMapping("/modifier/{id}")
    public String formulaireModification(@PathVariable Integer id, Model model) {
        EmployeDto employe = employeService.getEmployeById(id);
        
        EmployeRequest request = new EmployeRequest();
        request.setIdEmploye(employe.getIdEmploye());
        request.setNom(employe.getNom());
        request.setPrenom(employe.getPrenom());
        request.setTelephone(employe.getTelephone());
        request.setDateEmbauche(employe.getDateEmbauche());
        request.setIdSite(employe.getIdSite()); 
        request.setIdPoste(employe.getIdPoste());

        model.addAttribute("employeRequest", request); 
        model.addAttribute("sites", siteService.getAllSites());
        model.addAttribute("postes", posteService.getAllPostes());
        
        return "formulaireemploye"; // Retourne formulaireemploye.html
    }

    // 4. SAUVEGARDER
    @PostMapping("/sauvegarder")
    public String sauvegarder(@ModelAttribute("employeRequest") EmployeRequest request) {
        if (request.getIdEmploye() != null) {
            employeService.modifierEmploye(request.getIdEmploye(), request);
        } else {
            employeService.creerEmploye(request);
        }
        return "redirect:/employes"; // Retourne à la liste après sauvegarde
    }

    // 5. SUPPRIMER
    @GetMapping("/supprimer/{id}")
    public String supprimer(@PathVariable Integer id) {
        employeService.supprimerEmploye(id);
        return "redirect:/employes";
    }
}