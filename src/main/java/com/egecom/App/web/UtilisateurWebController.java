package com.egecom.App.web;

import com.egecom.App.Dto.UtilisateurDto;
import com.egecom.App.Dto.UtilisateurRequest;
import com.egecom.App.service.RoleService;
import com.egecom.App.service.SiteService;
import com.egecom.App.service.UtilisateurService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/utilisateurs")
@RequiredArgsConstructor
public class UtilisateurWebController {

    private final UtilisateurService utilisateurService;
    private final RoleService roleService;
    private final SiteService siteService; // ⚠️ NOUVEAU : Injection du service Site

    // 1. LISTER LES UTILISATEURS
    @GetMapping
    public String listeUtilisateurs(Model model) {
        model.addAttribute("utilisateurs", utilisateurService.getAllUtilisateurs());
        return "listeutilisateur";
    }

    // 2. AFFICHER LE FORMULAIRE DE CRÉATION
    @GetMapping("/nouveau")
    public String formulaireCreation(Model model) {
        model.addAttribute("utilisateurRequest", new UtilisateurRequest());
        model.addAttribute("roles", roleService.getAllRoles());
        model.addAttribute("sites", siteService.getAllSites()); // ⚠️ NOUVEAU : On charge les sites
        return "formulaireutilisateur";
    }

    // 3. AFFICHER LE FORMULAIRE DE MODIFICATION
    @GetMapping("/modifier/{id}")
    public String formulaireModification(@PathVariable Integer id, Model model) {
        UtilisateurDto utilisateur = utilisateurService.getUtilisateurById(id);
        
        UtilisateurRequest request = new UtilisateurRequest();
        request.setIdUtilisateur(utilisateur.getIdUtilisateur());
        request.setNomUtilisateur(utilisateur.getNomUtilisateur());
        // Le mot de passe est laissé vide pour ne pas l'afficher en clair
        request.setIdRole(utilisateur.getIdRole());
        request.setIdSite(utilisateur.getIdSite()); // ⚠️ NOUVEAU : On récupère l'ID du site lié

        model.addAttribute("utilisateurRequest", request);
        model.addAttribute("roles", roleService.getAllRoles());
        model.addAttribute("sites", siteService.getAllSites()); // ⚠️ NOUVEAU : On recharge les sites
        return "formulaireutilisateur";
    }

    // 4. SAUVEGARDER
    @PostMapping("/sauvegarder")
    public String sauvegarder(@ModelAttribute("utilisateurRequest") UtilisateurRequest request, Model model) {
        try {
            if (request.getIdUtilisateur() != null) {
                utilisateurService.modifierUtilisateur(request.getIdUtilisateur(), request);
            } else {
                utilisateurService.creerUtilisateur(request);
            }
            return "redirect:/utilisateurs";
        } catch (RuntimeException e) {
            // En cas d'erreur, on réaffiche le formulaire avec le message
            model.addAttribute("errorMessage", e.getMessage());
            model.addAttribute("roles", roleService.getAllRoles());
            model.addAttribute("sites", siteService.getAllSites()); // ⚠️ NOUVEAU : On recharge les sites
            return "formulaireutilisateur";
        }
    }

    // 5. SUPPRIMER
    @GetMapping("/supprimer/{id}")
    public String supprimer(@PathVariable Integer id) {
        utilisateurService.supprimerUtilisateur(id);
        return "redirect:/utilisateurs";
    }
}